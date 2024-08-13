import authReducer,{AuthState} from './authSlice';
import { loginUser } from './authThunks';

describe('authSlice', () => {
  const initialState: AuthState = {
    tokenData: null,
    error: null,
    isLoading: false
  };

  it('should handle initial state', () => {
    expect(authReducer(undefined, { type: 'unknown' })).toEqual(initialState);
  });

  it('should handle loginUser.pending', () => {
    const action = { type: loginUser.pending.type };
    const state = authReducer(initialState, action);
    expect(state).toEqual({
      tokenData: null,
      error: null,
      isLoading: true
    });
  });

  it('should handle loginUser.fulfilled', () => {
    const action = {
      type: loginUser.fulfilled.type,
      payload: { token: '123', tokenType: 'Bearer' }
    };
    const state = authReducer(initialState, action);
    expect(state).toEqual({
      tokenData: { token: '123', tokenType: 'Bearer' },
      error: null,
      isLoading: false
    });
  });

  it('should handle loginUser.rejected', () => {
    const action = {
      type: loginUser.rejected.type,
      error: { message: 'Invalid credentials' }
    };
    const state = authReducer(initialState, action);
    expect(state).toEqual({
      tokenData: null,
      error: 'Invalid credentials',
      isLoading: false
    });
  });
});