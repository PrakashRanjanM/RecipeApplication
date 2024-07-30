import { createSlice, createAsyncThunk } from '@reduxjs/toolkit';
import { fetchRecipes } from './RecipesAPI';

type Recipe = {
    id: number;
    name: string;
    description: string;
    preparationTime: number;
  };

type RecipesState = {
    recipes: Recipe[];
    status: 'idle' | 'loading' | 'succeeded' | 'failed';
  };

const initialState: RecipesState = {
    recipes: [],
    status: 'idle',
  };

export const getRecipes = createAsyncThunk('recipes/getRecipes', async () => {
  const response = await fetchRecipes(); 
  return response.recipes;
});



export const recipesSlice = createSlice({
    name: 'recipes',
    initialState,
    reducers: {},
    extraReducers: (builder) => {
      builder
        .addCase(getRecipes.pending, (state) => {
          state.status = 'loading';
        })
        .addCase(getRecipes.fulfilled, (state, action) => {
          state.status = 'succeeded';
          state.recipes = action.payload as Recipe[]; 
        })
        .addCase(getRecipes.rejected, (state) => {
          state.status = 'failed';
        });
    },
  });
export default recipesSlice.reducer;