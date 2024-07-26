import {Route, createBrowserRouter, RouterProvider} from 'react-router-dom';
import { HomePage } from './pages/HomePage';
import { createRoutesFromElements } from 'react-router-dom';
import { AddRecipe } from './pages/addRecipe/AddRecipe';
import { DashBoard } from './layouts/DashBoard';

const router = createBrowserRouter(
  createRoutesFromElements(
    <Route path="/" element={<DashBoard />}>
       <Route index element={<HomePage />}/>
       <Route path='/add-recipe' element={<AddRecipe />}/>
    </Route>
 )
);

export const App = () => {
  return <RouterProvider router={router} />;
};
