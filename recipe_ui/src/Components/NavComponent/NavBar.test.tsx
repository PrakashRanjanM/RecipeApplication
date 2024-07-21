import React from 'react';
import { render, screen } from '@testing-library/react';
import '@testing-library/jest-dom';
import { BrowserRouter as Router } from 'react-router-dom';
import { NavBar } from './NavBar'; 

describe('NavBar Component', () => {
  test('renders navigation links and logo image', () => {
    render(
      <Router>
        <NavBar />
      </Router>
    );
    const logoImage = screen.getByAltText('Recipe logo');
    expect(logoImage).toBeInTheDocument();
    expect(logoImage).toHaveAttribute('src', expect.stringContaining('icon1.jpg'));

    expect(screen.getByText('Home')).toBeInTheDocument();
    expect(screen.getByText('Add recipe')).toBeInTheDocument();
    expect(screen.getByText('Login')).toBeInTheDocument();
    expect(screen.getByText('Sigup')).toBeInTheDocument(); 
  });
});