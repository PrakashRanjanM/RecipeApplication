import React from 'react';
import { render, screen } from '@testing-library/react';
import '@testing-library/jest-dom';
import { BrowserRouter as Router } from 'react-router-dom';
import { NavBar } from './Navbar';

describe('NavBar Component', () => {
  test('renders navigation links correctly', () => {
    render(
      <Router>
        <NavBar />
      </Router>
    );

    const logoImage = screen.getByAltText('Recipe logo');
    expect(logoImage).toBeInTheDocument();

    const homeLink = screen.getByRole('link', { name: 'Home' });
    expect(homeLink).toBeInTheDocument();
    expect(homeLink.getAttribute('href')).toBe('/');
    const addRecipeLink = screen.getByRole('link', { name: 'Add recipe' });
    expect(addRecipeLink).toBeInTheDocument();
    expect(addRecipeLink.getAttribute('href')).toBe('/add-recipe');

    const loginLink = screen.getByRole('link', { name: 'Login' });
    expect(loginLink).toBeInTheDocument();
    expect(loginLink.getAttribute('href')).toBe('/'); 

    const signUpLink = screen.getByRole('link', { name: 'SignUp' });
    expect(signUpLink).toBeInTheDocument();
    expect(signUpLink.getAttribute('href')).toBe('/'); 
  });
});