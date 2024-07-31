import { configureStore } from '@reduxjs/toolkit';
import recipesReducer from './recipes/recipesSlice';
import searchReducer from './recipes/SearchSlice';

export const store = configureStore({
  reducer: {
    recipes: recipesReducer,
    search: searchReducer,
  },
});

export type RootState = ReturnType<typeof store.getState>;
export type AppDispatch = typeof store.dispatch;