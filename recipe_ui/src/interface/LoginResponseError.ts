export interface LoginResponseError {
    response?: {
      data?: {
        errorCode?: string;
        errorMessage?: string[];
      }
    }
  }

  export function getErrorMessage(error: LoginResponseError): string {
    if (error.response && error.response.data && error.response.data.errorMessage) {
      return error.response.data.errorMessage.join(', ');
    }
    return "An unknown error occurred";
  }
  