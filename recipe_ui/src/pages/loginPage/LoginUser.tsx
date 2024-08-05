import React, { useState, FC } from 'react';
import { loginUser } from '../../store/recipes/authThunks'; 
import { useNavigate } from 'react-router-dom';
import { useAppDispatch, useAppSelector } from '../../hooks';
import { ToastContainer, toast } from 'react-toastify';
import 'react-toastify/dist/ReactToastify.css';
import { ClipLoader } from 'react-spinners';
import './LoginStyle.css';


interface LoginResponseError {
  response?: {
    data?: {
      errorCode?: string;
      errorMessage?: string[];
    }
  }
}

const LoginPage: FC = () => {
    const [username, setUsername] = useState<string>('');
    const [password, setPassword] = useState<string>('');
    const dispatch = useAppDispatch(); 
    const navigate = useNavigate();

    const isLoading = useAppSelector(state => state.auth.isLoading); 
    const handleLoginSubmit = (event: React.FormEvent<HTMLFormElement>) => {
        event.preventDefault();

        dispatch(loginUser({ userName: username, password: password }))
            .unwrap()
            .then(() => {
              setUsername('');
              setPassword('');
              toast.success('Login successful! Redirecting...', {
                position: "top-right",
                autoClose: 5000,
                hideProgressBar: false,
                closeOnClick: true,
                pauseOnHover: true,
                draggable: true,
                progress: undefined,
            });
            setTimeout(() => {
              navigate('/');
          }, 2500); 
           }).catch((error: { message: string, code?: string }) => {
             console.log("Error:", error); 
            const err = error as LoginResponseError;
            const errorCode = err.response?.data?.errorCode;
            let errorMessage = err.response?.data?.errorMessage?.[0] || 'Login failed. Please try again.';
            switch (errorCode) {
              case 'UNAUTHORIZED':
                errorMessage = 'No account found with the given email. Please register.';
                break;
              case 'INVALID_PASSWORD':
                errorMessage = 'Incorrect password. Please try again.';
                break;
              case 'TOO_MANY_ATTEMPTS_TRY_LATER':
                errorMessage = 'Too many failed attempts. Please try again later.';
                break;
              default:
                errorMessage = error.message || 'Login failed. Please try again.';
                break;
            }
              toast.error(`Login failed: ${errorMessage}`, {
                  position: "top-right",
                  autoClose: 5000,
                  hideProgressBar: false,
                  closeOnClick: true,
                  pauseOnHover: true,
                  draggable: true,
                  progress: undefined,
              });
          });
    };

    if (isLoading) {
      return(  <div className="spinner">
        <ClipLoader color="blue" size={150} />
    </div>);
    }

    return(
        <div className="login-page">
            <ToastContainer />
            <div className="login-box">
                <h2 className='heading'>Sign In</h2>
                <form onSubmit={handleLoginSubmit}>
                    <div className="form-group form-group-gap">
                        <label className="text-left">Username:</label>
                        <input
                            type="text"
                            className="form-control"
                            value={username}
                            onChange={(e) => setUsername(e.target.value)}
                            autoComplete="username"
                            placeholder="Enter your email"
                            required
                        />
                    </div>
                    <div className="form-group form-group-gap">
                        <label className="text-left">Password:</label>
                        <input
                            type="password"
                            className="form-control"
                            value={password}
                            onChange={(e) => setPassword(e.target.value)}
                            autoComplete="new-password"
                            required
                        />
                    </div>
                    <button type="submit" className="btn btn-primary mt-4 w-100">Login</button>
                    <div className="mt-3 text-center">
                        <h6>Don't have an account?</h6>
                        <a href="/user-registration" className="custom-link">Register</a>
                    </div>
                </form>
            </div>
        </div>
    );
};

export default LoginPage;