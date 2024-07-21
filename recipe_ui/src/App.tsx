import {Route, createBrowserRouter, RouterProvider} from 'react-router-dom';
import { HomePage } from './Pages/HomePage';
import { createRoutesFromElements } from 'react-router-dom';
import { Mainlayout } from './Layouts/DashBoard';
import { AddRecipe } from './Pages/AddRecipe/AddRecipe';

const router = createBrowserRouter(
  createRoutesFromElements(
    <Route path="/" element={<Mainlayout />}>
       <Route index element={<HomePage />}/>
       <Route path='/add-recipe' element={<AddRecipe />}/>
    </Route>
 )
);

export const App = () => {
  return <RouterProvider router={router} />;
};
