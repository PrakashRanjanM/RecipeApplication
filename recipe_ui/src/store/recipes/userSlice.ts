import { createSlice,PayloadAction } from "@reduxjs/toolkit";

export interface UserState {
    firstName: string;
    lastName: string;
    email: string;
    phoneNumber: string;
    password: string;
    confirmPassword: string;
    roles: string;
    status: 'idle' | 'loading' | 'succeeded' | 'failed';
}

const initialState:UserState ={
    firstName: '',
    lastName: '',
    email: '',
    phoneNumber: '',
    password: '',
    confirmPassword: '',
    roles: 'USER',
    status: 'idle'
}

export const userSlice = createSlice({
    name: 'user',
    initialState,
    reducers: {
      registerStart: (state) => {
        state.status = 'loading';
      },
      registerSuccess: (state) => {
        state.status = 'succeeded';
      },
      registerFailure: (state) => {
        state.status = 'failed';
      },
      resetUserFields(state) {
        state.firstName = '';
        state.lastName = '';
        state.email = '';
        state.phoneNumber = '';
        state.password = '';
        state.confirmPassword = '';
      },
      updateField: (state, action: PayloadAction<{ field: string; value: string }>) => {
        const { field, value } = action.payload;
        (state as any)[field] = value;
      },
    },
  });
  
export const { registerStart, registerSuccess, registerFailure, updateField,resetUserFields} = userSlice.actions;
  
export default userSlice.reducer;