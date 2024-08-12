import request from 'superagent'; 
export const fetchRecipes = async (): Promise<any> => {
    const baseUrl = process.env.REACT_APP_API_URL|| 'http://localhost:8080';
    try {
        const response = await request.get(`${baseUrl}/recipes`);
        return response.body;
    } catch (error) {
        if (error instanceof Error) {
            throw new Error(error.message || 'Failed to fetch recipes');
        } else {
            throw new Error('An unexpected error occurred');
        }
    }
};