import request from 'superagent';
jest.mock('superagent');
import { fetchRecipes } from './RecipesAPI'; // Adjust the import path as necessary

describe('fetchRecipes', () => {
  const mockGet = request.get as jest.Mock; // Typecasting to jest.Mock to use mocking features

  beforeEach(() => {
    mockGet.mockClear();
  });

  it('should fetch recipes successfully', async () => {
    const mockRecipes = [
      { id: 1, name: 'Chocolate Cake', description: 'Delicious chocolate cake' },
      { id: 2, name: 'Apple Pie', description: 'Classic apple pie' }
    ];
    mockGet.mockResolvedValue({
      body: mockRecipes,
      ok: true
    });

    const recipes = await fetchRecipes();
    expect(recipes).toEqual(mockRecipes);
    expect(mockGet).toHaveBeenCalledWith('http://localhost:8080/recipes');
  });

  it('should handle network errors', async () => {
    const errorMessage = 'Network error';
    mockGet.mockRejectedValue(new Error(errorMessage));

    await expect(fetchRecipes()).rejects.toThrow( "Network error");
  });
});