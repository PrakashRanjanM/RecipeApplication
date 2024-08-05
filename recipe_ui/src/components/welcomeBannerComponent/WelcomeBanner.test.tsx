import React from 'react';
import { render, screen } from '@testing-library/react';
import '@testing-library/jest-dom';
import { WelcomeBanner } from './WelcomeBanner'; 

describe('WelcomeBanner Component', () => {
  test('renders with default props', () => {
    render(<WelcomeBanner />);
    expect(screen.getByRole('banner')).toHaveTextContent('World of Recipes');
    expect(screen.getByText('Find the Perfect recipe you want to Taste')).toBeInTheDocument();
  });

  test('renders with custom props', () => {
    const customTitle = 'Custom Title';
    const customSubtitle = 'Custom Subtitle';
    
    render(<WelcomeBanner title={customTitle} subtitle={customSubtitle} />);
    expect(screen.getByRole('banner')).toHaveTextContent(customTitle);
    expect(screen.getByText(customSubtitle)).toBeInTheDocument();
  });

  test('has a correctly structured layout', () => {
    render(<WelcomeBanner />);

    const bannerSection = screen.getByRole('banner');
    expect(bannerSection).toBeInTheDocument();
    expect(bannerSection).toHaveClass('bgWelcome');

    const title = screen.getByText('World of Recipes');
    expect(title).toBeInTheDocument();
    expect(title.tagName).toBe('H1'); 

    const subtitle = screen.getByText('Find the Perfect recipe you want to Taste');
    expect(subtitle).toBeInTheDocument();
    expect(subtitle.tagName).toBe('P'); 

    expect(bannerSection.contains(title)).toBeTruthy();
    expect(bannerSection.contains(subtitle)).toBeTruthy();
  });
});