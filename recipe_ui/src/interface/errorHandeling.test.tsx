import { getErrorMessage, LoginResponseError } from './LoginResponseError';
describe('getErrorMessage', () => {
  it('should return the correct error message when errorMessage is present', () => {
    const error: LoginResponseError = {
      response: {
        data: {
          errorCode: '404',
          errorMessage: ['User not found', 'Please check your credentials']
        }
      }
    };
    const message = getErrorMessage(error);
    expect(message).toBe('User not found, Please check your credentials');
  });

  it('should return a default error message when errorMessage is absent', () => {
    const error: LoginResponseError = {};
    const message = getErrorMessage(error);
    expect(message).toBe('An unknown error occurred');
  });

  it('should handle cases where only part of the error structure is present', () => {
    const error: LoginResponseError = {
      response: {
        data: {}
      }
    };
    const message = getErrorMessage(error);
    expect(message).toBe('An unknown error occurred');
  });
});