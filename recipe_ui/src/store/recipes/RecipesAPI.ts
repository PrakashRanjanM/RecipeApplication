export const fetchRecipes = async () => {
    const response = await fetch('http://localhost:8080/recipes');
    if (!response.ok) {
      throw new Error('Failed to fetch recipes');
    }
    return response.json();
  };