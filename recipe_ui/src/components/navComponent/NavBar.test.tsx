import React from 'react';
import { render, screen } from '@testing-library/react';
import '@testing-library/jest-dom';
import { BrowserRouter as Router } from 'react-router-dom';
import { NavBar } from './Navbar';
import configureStore from 'redux-mock-store';
import { Provider } from 'react-redux';

const mockStore = configureStore([]);

describe('NavBar Component', () => {
  test('renders navigation links for authenticated users', () => {
    const store = mockStore({
      auth: { tokenData: 'some-token' }
    });

    render(
      <Provider store={store}>
        <Router>
          <NavBar />
        </Router>
      </Provider>
    );

    const logoImage = screen.getByAltText('Recipe logo');
    expect(logoImage).toBeInTheDocument();

    const homeLink = screen.getByRole('link', { name: 'Home' });
    expect(homeLink).toBeInTheDocument();
    expect(homeLink.getAttribute('href')).toBe('/');

    const addRecipeLink = screen.getByRole('link', { name: 'Add recipe' });
    expect(addRecipeLink).toBeInTheDocument();
    expect(addRecipeLink.getAttribute('href')).toBe('/add-recipe');

    // These links should not be present when authenticated
    expect(screen.queryByRole('link', { name: 'Login' })).not.toBeInTheDocument();
    expect(screen.queryByRole('link', { name: 'SignUp' })).not.toBeInTheDocument();
  });

  test('renders navigation links for unauthenticated users', () => {
    const store = mockStore({
      auth: { tokenData: null } // Simulating an unauthenticated state
    });

    render(
      <Provider store={store}>
        <Router>
          <NavBar />
        </Router>
      </Provider>
    );

    const loginLink = screen.getByRole('link', { name: 'Login' });
    expect(loginLink).toBeInTheDocument();
    expect(loginLink.getAttribute('href')).toBe('/login');

    const signUpLink = screen.getByRole('link', { name: 'SignUp' });
    expect(signUpLink).toBeInTheDocument();
    expect(signUpLink.getAttribute('href')).toBe('/user-registration');
  });
});