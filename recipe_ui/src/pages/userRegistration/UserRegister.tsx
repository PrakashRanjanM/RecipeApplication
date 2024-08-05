import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { toast, ToastContainer } from 'react-toastify';
import 'react-toastify/dist/ReactToastify.css';
import { useAppDispatch, useAppSelector } from '../../hooks';
import { registerStart, updateField, registerSuccess, registerFailure } from '../../store/recipes/userSlice';
import './UserRegisterStyle.css';
import { RootState } from '../../store/store';

const UserRegister = () => {
    const dispatch = useAppDispatch();
    const { status, firstName, lastName, email, phoneNumber, password, confirmPassword } = useAppSelector((state: RootState) => state.user);
    const navigate = useNavigate();
    const [errors, setErrors] = useState({
        firstName: '',
        lastName: '',
        email: '',
        phoneNumber: '',
        password: '',
        confirmPassword: '',
    });

    const validateName = (name: string) => {
        if (name.startsWith(" ")) return "Name should not start with a space.";
        if (name.endsWith(" ")) return "Name should not end with a space.";
        if (name.length < 3) return "Name should be at least 3 characters long.";
        return '';
    };

    const validatePhoneNumber = (phone: string) => {
        if (phone.length !== 10) return "Phone Number must be exactly 10 digits long.";
        if (!/^\d+$/.test(phone)) return "Phone Number must contain only digits.";
        return '';
    };

    const validateEmail = (email: string) => {
        const regex = /^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/;
        if (email.includes(' ')) {
            return "Email should not contain spaces.";
        }
        if (!regex.test(email)) {
            return "Invalid email format.";
        }
        if (email.length > 100 || email.length < 6) {
            return "Email should be between 6 and 100 characters long.";
        }
        return '';
    };

    const validatePassword = (password: string) => {
        const hasUpperCase = /[A-Z]/.test(password);
        const hasLowerCase = /[a-z]/.test(password);
        const hasDigits = /\d/.test(password);
        const hasSpecialChar = /[\W_]/.test(password);
        if (password.length < 8 || password.length > 15) return "Password must be 8-15 characters long.";
        if (!hasUpperCase) return "Password must contain at least one uppercase letter.";
        if (!hasLowerCase) return "Password must contain at least one lowercase letter.";
        if (!hasDigits) return "Password must contain at least one digit.";
        if (!hasSpecialChar) return "Password must contain at least one special character.";
        return '';
    };

    const handleChange = (event: React.ChangeEvent<HTMLInputElement>) => {
        const { name, value } = event.target;
        dispatch(updateField({ field: name, value }));

        switch (name) {
            case 'firstName':
            case 'lastName':
                setErrors({ ...errors, [name]: validateName(value) });
                break;
            case 'phoneNumber':
                setErrors({ ...errors, phoneNumber: validatePhoneNumber(value) });
                break;
            case 'email':
                setErrors({ ...errors, email: validateEmail(value) });
                break;
            case 'password':
                setErrors({ ...errors, password: validatePassword(value) });
                break;
            case 'confirmPassword':
                setErrors({ ...errors, confirmPassword: value !== password ? "Password and Confirm Password do not match." : '' });
                break;
            default:
                break;
        }
    };

    const handleSubmit = async (event: React.FormEvent<HTMLFormElement>) => {
        event.preventDefault();

        const validationResults = {
            firstName: validateName(firstName),
            lastName: validateName(lastName),
            email: validateEmail(email),
            phoneNumber: validatePhoneNumber(phoneNumber),
            password: validatePassword(password),
            confirmPassword: confirmPassword !== password ? "Password & Confirm Password do not match." : ''
        };

        setErrors(validationResults);

        const formIsValid = Object.values(validationResults).every(x => x === '');
        if (!formIsValid) {
            alert('Please correct the errors before submitting');
            return;
        }

        dispatch(registerStart());
        try {
            const postData = { firstName, lastName, email, phoneNumber, password,confirmPassword, roles: 'USER' };
            const response = await fetch('http://localhost:8080/users', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(postData)
            });
            if (response.ok) {
                dispatch(registerSuccess());
                toast.success("Registration Successful! Redirecting to login page.",{
                    onClose: () => {
                        navigate('/login');
                    }
                })
                dispatch(updateField({ field: 'firstName', value: '' }));
                dispatch(updateField({ field: 'lastName', value: '' }));
                dispatch(updateField({ field: 'email', value: '' }));
                dispatch(updateField({ field: 'phoneNumber', value: '' }));
                dispatch(updateField({ field: 'password', value: '' }));
                dispatch(updateField({ field: 'confirmPassword', value: '' }));
            } else {
                throw new Error('Failed to register');
            }
        } catch (error) {
            console.error('Registration error:', error);
            dispatch(registerFailure());
            toast.error("Registration failed, try again!");
        }
    };

    return (
        <div className="user-register-page">
            <ToastContainer position="top-center" autoClose={5000} />
            <div className="user-register-card">
                <h3 className="user-register-card-title">Registration Form</h3>
                <form onSubmit={handleSubmit}>
                    <div className="user-register-form-group">
                        <label htmlFor="firstName">First Name<span className='user-register-required'>*</span></label>
                        <input
                        type="text" 
                        id="firstName" 
                        name="firstName" 
                        value={firstName} 
                        onChange={handleChange} 
                        required />
                        {errors.firstName && <div className="error-message">{errors.firstName}</div>}
                    </div>
                    <div className="user-register-form-group">
                        <label htmlFor="lastName">Last Name<span className='user-register-required'>*</span></label>
                        <input 
                        type="text" 
                        id="lastName" 
                        name="lastName" 
                        value={lastName} 
                        onChange={handleChange} 
                        required />
                        {errors.lastName && <div className="error-message">{errors.lastName}</div>}
                    </div>
                    <div className="user-register-form-group">
                        <label htmlFor="email">Email<span className='user-register-required'>*</span></label>
                        <input 
                        type="email" 
                        id="email" 
                        name="email" 
                        value={email} 
                        onChange={handleChange} 
                        required />
                        {errors.email && <div className="error-message">{errors.email}</div>}
                    </div>
                    <div className="user-register-form-group">
                        <label htmlFor="phoneNumber">Phone Number<span className='user-register-required'>*</span></label>
                        <input
                         type="tel" 
                        id="phoneNumber" 
                        name="phoneNumber" 
                        value={phoneNumber} 
                        onChange={handleChange} 
                        required />
                        {errors.phoneNumber && <div className="error-message">{errors.phoneNumber}</div>}
                    </div>
                    <div className="user-register-form-group">
                        <label htmlFor="password">Password<span className='user-register-required'>*</span></label>
                        <input 
                        type="password" 
                        id="password" 
                        name="password" 
                        value={password} 
                        onChange={handleChange} 
                        required />
                        {errors.password && <div className="error-message">{errors.password}</div>}
                    </div>
                    <div className="user-register-form-group">
                        <label htmlFor="confirmPassword">Confirm Password<span className='user-register-required'>*</span></label>
                        <input 
                        type="password" 
                        id="confirmPassword" 
                        name="confirmPassword" 
                        value={confirmPassword} 
                        onChange={handleChange} 
                        required />
                        {errors.confirmPassword && <div className="error-message">{errors.confirmPassword}</div>}
                    </div>
                    <button className='register-button' type="submit" disabled={status === 'loading'}>Register Now</button>
                </form>
            </div>
        </div>
    );
};

export default UserRegister;