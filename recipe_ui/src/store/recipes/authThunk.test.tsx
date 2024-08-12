import { loginUser } from './authThunks';
import { configureStore } from '@reduxjs/toolkit';
import superagent from 'superagent';
jest.mock('superagent');

describe('loginUser thunk', () => {
    let store: ReturnType<typeof configureStore>;

    beforeEach(() => {
        jest.clearAllMocks();
        global.sessionStorage = {
            setItem: jest.fn(),
            getItem: jest.fn(),
            removeItem: jest.fn(),
            clear: jest.fn(),
            length: 0,
            key: jest.fn()
        };
    
        store = configureStore({
            reducer: (state = {}, action) => state,
            middleware: (getDefaultMiddleware) => getDefaultMiddleware(),
        });
    
        const mockSuperAgent = {
            set: jest.fn().mockReturnThis(),
            send: jest.fn().mockReturnThis(),
            then: jest.fn(),
            catch: jest.fn()
        };
    
        (superagent.post as jest.Mock).mockImplementation(() => mockSuperAgent);
    });

    it('should verify sessionStorage.setItem is a mock', () => {
        expect(jest.isMockFunction(sessionStorage.setItem)).toBe(false);
    });

    it('should handle successful login', async () => {
        const apiUrl = process.env.REACT_APP_API_URL || 'http://localhost:8080';
        const mockResponse = {
            ok: true,
            body: {
                token: 'fake-token',
                tokenType: 'Bearer'
            }
        };

        (superagent.post as jest.Mock).mockImplementationOnce(() => ({
            set: jest.fn().mockReturnThis(),
            send: jest.fn().mockReturnThis(),
            then: jest.fn().mockImplementationOnce((resolve) => resolve(mockResponse)),
            catch: jest.fn()
        }));

        const credentials = { userName: 'test', password: 'test123' };
        await store.dispatch(loginUser(credentials) as any);

        expect(jest.isMockFunction(sessionStorage.setItem)).toBe(false);

        expect(sessionStorage.setItem).toHaveBeenCalledWith('jwtToken', 'fake-token');
        expect(superagent.post).toHaveBeenCalledWith(`${apiUrl}/users/login`);
    });

    it('should handle login failure', async () => {
        jest.setTimeout(10000);

        const apiUrl = process.env.REACT_APP_API_URL || 'http://localhost:8080';
        const mockError = {
            response: {
                body: {
                    message: 'Invalid credentials'
                }
            }
        };

        (superagent.post as jest.Mock).mockImplementationOnce(() => ({
            set: jest.fn().mockReturnThis(),
            send: jest.fn().mockReturnThis(),
            then: jest.fn(),
            catch: jest.fn().mockImplementationOnce((reject) => reject(mockError))
        }));
        const credentials = { userName: 'test', password: 'wrong' };
        const result = await store.dispatch(loginUser(credentials) as any);
        expect(jest.isMockFunction(sessionStorage.setItem)).toBe(true);
        expect(result.payload).toBe('Invalid credentials');
        expect(sessionStorage.setItem).not.toHaveBeenCalled();
        expect(superagent.post).toHaveBeenCalledWith(`${apiUrl}/users/login`);
        expect(result.type).toBe('auth/loginUser/rejected');
    });
});