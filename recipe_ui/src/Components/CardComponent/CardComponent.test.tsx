import { render, screen } from '@testing-library/react';
import '@testing-library/jest-dom';
import { CardComponent } from './CardComponent';

describe('CardComponent', () => {
  const mockRecipe = {
    id: 1,
    name: 'Delicious Pasta',
    description: 'This is the best pasta recipe you will ever try.',
    preparationTime: 30,
    image: 'path_to_image.jpg'
  };

  const mockRecipeLongText = {
    id: 2,
    name: 'Very Long Title Name That Will Be Trimmed',
    description: 'Very long description that goes beyond the standard view, testing that truncation works properly.',
    preparationTime: 45
  };

  test('renders card with provided data', () => {
    render(<CardComponent recipe={mockRecipe} />);
    
    expect(screen.getByText('Delicious Pasta')).toBeInTheDocument();
    expect(screen.getByText('This is the best pasta recipe you will ever try.')).toBeInTheDocument();
    expect(screen.getByText('30 min')).toBeInTheDocument();
    expect(screen.getByAltText('Delicious Pasta')).toHaveAttribute('src', 'path_to_image.jpg');
  });

  test('handles long names and descriptions by truncating', () => {
    render(<CardComponent recipe={mockRecipeLongText} />);
    
    expect(screen.getByText('Very Long Title Name That Will Be Trimmed')).toBeInTheDocument();
    expect(screen.getByText('Very long description that goes beyond the standard view, testin...')).toBeInTheDocument();
    expect(screen.getByText('45 min')).toBeInTheDocument();
  });

  test('uses a placeholder if no image is provided', () => {
    render(<CardComponent recipe={{ ...mockRecipe, image: undefined }} />);
    
    const image = screen.getByAltText('Delicious Pasta');
    expect(image).toBeInTheDocument();
    expect(image).toHaveAttribute('src', 'https://via.placeholder.com/150');
    
  });
});