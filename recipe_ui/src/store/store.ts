import { configureStore,ThunkAction,Action, EnhancedStore } from '@reduxjs/toolkit';
import recipesReducer from './recipes/recipesSlice';
import searchReducer from './recipes/SearchSlice';
import userReducer from './recipes/userSlice';
import authReducer from './recipes/authSlice';

export const store = configureStore({
  reducer: {
    recipes: recipesReducer,
    search: searchReducer,
    user: userReducer,
    auth: authReducer,
  },
});


export type RootState = ReturnType<typeof store.getState>;
export type AppDispatch = typeof store.dispatch;

export type AppThunk<ReturnType = void> = ThunkAction<
  ReturnType,
  RootState,
  unknown,
  Action<string>
>;