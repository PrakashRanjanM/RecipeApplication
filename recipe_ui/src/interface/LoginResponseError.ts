export interface LoginResponseError {
    response?: {
      data?: {
        errorCode?: string;
        errorMessage?: string[];
      }
    }
  }
  