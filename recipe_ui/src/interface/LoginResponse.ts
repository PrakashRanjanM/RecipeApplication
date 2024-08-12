export interface Credentials {
    userName: string;
    password: string;
  }
  export interface LoginResponse {
    token: string;
    tokenType: string;
  }


export async function loginUser(credentials: Credentials): Promise<LoginResponse> {
    if (credentials.userName === "admin" && credentials.password === "admin123") {
      return Promise.resolve({
        token: "mocked-token",
        tokenType: "Bearer"
      });
    } else {
      throw new Error("Invalid credentials");
    }
  }