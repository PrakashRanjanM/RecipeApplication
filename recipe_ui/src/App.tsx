import {Route, createBrowserRouter, RouterProvider} from 'react-router-dom';
import { Homepage } from './Pages/Homepage';
import { createRoutesFromElements } from 'react-router-dom';
import { Mainlayout } from './Layouts/Mainlayout';
import { Addrecipe } from './Pages/Addrecipe/Addrecipe';

const router = createBrowserRouter(
  createRoutesFromElements(
    <Route path="/" element={<Mainlayout />}>
       <Route index element={<Homepage />}/>
       <Route path='/add-recipe' element={<Addrecipe />}/>
    </Route>
 )
);

export const App = () => {
  return <RouterProvider router={router} />;
};
