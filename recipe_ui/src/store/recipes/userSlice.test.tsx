import userReducer, {
    registerStart,
    registerSuccess,
    registerFailure,
    updateField,
    resetUserFields,
    UserState
  } from './userSlice';
  
  describe('userSlice', () => {
    const initialState: UserState = {
      firstName: '',
      lastName: '',
      email: '',
      phoneNumber: '',
      password: '',
      confirmPassword: '',
      roles: 'USER',
      status: 'idle'
    };
  
    it('should handle initial state', () => {
      expect(userReducer(undefined, { type: 'unknown' })).toEqual(initialState);
    });
  
    it('should handle registerStart', () => {
      const actual = userReducer(initialState, registerStart());
      expect(actual.status).toEqual('loading');
    });
  
    it('should handle registerSuccess', () => {
      const actual = userReducer(initialState, registerSuccess());
      expect(actual.status).toEqual('succeeded');
    });
  
    it('should handle registerFailure', () => {
      const actual = userReducer(initialState, registerFailure());
      expect(actual.status).toEqual('failed');
    });
  
    it('should handle updateField', () => {
      const startState = { ...initialState, firstName: 'Old Name' };
      const actual = userReducer(startState, updateField({ field: 'firstName', value: 'New Name' }));
      expect(actual.firstName).toEqual('New Name');
    });

    it('should handle resetUserFields', () => {
        const modifiedState: UserState = {
            firstName: 'John',
            lastName: 'Doe',
            email: 'john@example.com',
            phoneNumber: '1234567890',
            password: 'password123',
            confirmPassword: 'password123',
            roles: 'USER', 
            status: 'idle'  
        };

        const actual = userReducer(modifiedState, resetUserFields());
        expect(actual).toEqual(initialState);
    });
  });