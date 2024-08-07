import {Route, createBrowserRouter, RouterProvider} from 'react-router-dom';
import { HomePage } from './pages/HomePage';
import { createRoutesFromElements } from 'react-router-dom';
import { AddRecipe } from './pages/addRecipe/Addrecipe';
import { DashBoard } from './layouts/DashBoard';
import UserRegister from './pages/userRegistration/UserRegister';
import {LoginUser} from './pages/loginPage/LoginUser';

const router = createBrowserRouter(
  createRoutesFromElements(
    <Route>
      <Route path="/" element={<DashBoard />}>
        <Route index element={<HomePage />}/>
        <Route path='/add-recipe' element={<AddRecipe />}/>
      </Route>
      <Route path="/user-registration" element={<UserRegister />} />
      <Route path="/login" element={<LoginUser/>} />
    </Route>
  
));

export const App = () => {
  return <RouterProvider router={router} />;
};
