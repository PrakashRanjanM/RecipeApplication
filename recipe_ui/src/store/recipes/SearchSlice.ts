import { createAsyncThunk, createSlice } from '@reduxjs/toolkit';
import request from 'superagent'; 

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
    const baseUrl = process.env.REACT_APP_API_URL|| 'http://localhost:8080';
    const token = sessionStorage.getItem('jwtToken'); 

    try {
        const response = await request
        .get(`${baseUrl}/recipes/name?name=${query}`)
        .set('Authorization', `Bearer ${token}`)
        .set('Content-Type', 'application/json');
        return response.body;
    }catch (error:unknown) {
        if (error instanceof Error) {
            throw new Error(error.message || 'Default error message');
        } else {
            throw new Error('An unexpected error occurred');
        }
    }
});

export const searchSlice = createSlice({
  name: 'search',
  initialState,
  reducers: {
    clearSearchResults: (state) => {
      state.results = [];
      state.status = 'idle';
      state.noResultsFound = false;
    },
  },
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
export const { clearSearchResults } = searchSlice.actions;
export default searchSlice.reducer;