import { createAsyncThunk } from '@reduxjs/toolkit';

export const loginUser = createAsyncThunk(
  'auth/loginUser',
  async (credentials: { userName: string; password: string }, { rejectWithValue }) => {
    try {
      const response = await fetch('http://localhost:8080/users/login', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(credentials)
      });
      const data = await response.json();
      if (!response.ok) {
        throw new Error(data.message || 'Failed to log in');
      }
      return data;
    } catch (error: any) {
      return rejectWithValue(error.message);
    }
  }
);