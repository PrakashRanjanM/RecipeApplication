import { createAsyncThunk } from '@reduxjs/toolkit';
import request from 'superagent';
import { LoginResponse,Credentials } from '../../interface/LoginResponse';

export const loginUser = createAsyncThunk<
  LoginResponse, 
  Credentials,
  {
    rejectValue: string
  }
>(
  'auth/loginUser',
  async (credentials, { rejectWithValue }) => {
    const apiUrl = process.env.REACT_APP_API_URL|| 'http://localhost:8080';
    try {
      const response = await request
        .post(`${apiUrl}/users/login`)
        .send(credentials) 
        .set('Accept', 'application/json')
        .set('Content-Type', 'application/json');
      if (!response.ok) {
        throw new Error(response.body.message || 'Failed to log in');
      }
      
      const token = response.body.token;
      sessionStorage.setItem('jwtToken', token);
      return response.body as LoginResponse; 
    } catch (error: any) {
      const errorMessage = error.response?.body?.message || 'Failed to log in';
      return rejectWithValue(errorMessage);
    }
  }
);