// auth.test.tsx
import { loginUser, Credentials } from './LoginResponse';

describe('loginUser', () => {
  it('should return a token when credentials are valid', async () => {
    const credentials: Credentials = {
      userName: 'admin',
      password: 'admin123'
    };
    const response = await loginUser(credentials);
    expect(response.token).toBe('mocked-token');
    expect(response.tokenType).toBe('Bearer');
  });

  it('should throw an error when credentials are invalid', async () => {
    const credentials: Credentials = {
      userName: 'user',
      password: 'wrongpassword'
    };
    await expect(loginUser(credentials)).rejects.toThrow('Invalid credentials');
  });
});