import { createAsyncThunk, createSlice } from '@reduxjs/toolkit';

type Recipe = {
    id: number;
    name: string;
    description: string;
    preparationTime: number;
};

type RecipeSearchState = {
    search: string;
    results: Recipe[];
    status: 'idle' | 'loading' | 'succeeded' | 'failed';
    noResultsFound: boolean;
};

const initialState: RecipeSearchState = {
    search: "",
    results: [],
    status: 'idle',
    noResultsFound: false,
};

export const searchRecipes = createAsyncThunk('recipes/searchRecipes', async (query: string) => {
    const response = await fetch(`http://localhost:8080/recipes/name?name=${query}`);
    const data = await response.json();
    return data;
});

export const searchSlice = createSlice({
  name: 'search',
  initialState,
  reducers: {},
  extraReducers: (builder) => {
    builder
      .addCase(searchRecipes.pending, (state) => {
          state.status = 'loading';
      })
      .addCase(searchRecipes.fulfilled, (state, action) => {
          state.status = 'succeeded';
          state.results = action.payload;
          
          state.noResultsFound = action.payload.length === 0;
      })
      .addCase(searchRecipes.rejected, (state) => {
          state.status = 'failed';
      });
    }
});

export default searchSlice.reducer;