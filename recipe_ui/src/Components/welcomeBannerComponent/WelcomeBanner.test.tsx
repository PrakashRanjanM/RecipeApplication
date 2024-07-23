import { render, screen } from '@testing-library/react';
import '@testing-library/jest-dom';
import { WelcomeBanner } from './WelcomeBanner'; 

describe('WelcomeBanner Component', () => {
  test('renders with default props', () => {
    render(<WelcomeBanner />);
    expect(screen.getByRole('heading', { level: 1 })).toHaveTextContent('World of Recipes');
    expect(screen.getByText('Find the Perfect recipe you want to Taste')).toBeInTheDocument();
  });

  test('renders with custom props', () => {
    const customTitle = 'Custom Title';
    const customSubtitle = 'Custom Subtitle';
    
    render(<WelcomeBanner title={customTitle} subtitle={customSubtitle} />);
    expect(screen.getByRole('heading', { level: 1 })).toHaveTextContent(customTitle);
    expect(screen.getByText(customSubtitle)).toBeInTheDocument();
  });
});