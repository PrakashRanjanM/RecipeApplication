import { createSlice} from '@reduxjs/toolkit';
import { loginUser } from './authThunks';

export interface AuthState {
  tokenData: { token: string; tokenType: string } | null;
  error: string | null;
  isLoading: boolean;
}

const initialState: AuthState = {
  tokenData: null,
  error: null,
  isLoading: false
};

const authSlice = createSlice({
  name: 'auth',
  initialState,
  reducers: {},
  extraReducers: (builder) => {
    builder
      .addCase(loginUser.pending, (state) => {
        state.isLoading = true;
      })
      .addCase(loginUser.fulfilled, (state, action) => {
        state.tokenData = action.payload;
        state.error = null;
        state.isLoading = false;
      })
      .addCase(loginUser.rejected, (state, action) => {
        state.error = action.error.message || 'Login failed';
        state.isLoading = false;
      });
  }
});

export default authSlice.reducer;