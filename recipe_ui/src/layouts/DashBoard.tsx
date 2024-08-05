import { Outlet } from 'react-router-dom'
import {NavBar}  from '../components/navComponent/Navbar'

export const DashBoard = ()=> {
  return (
    <>
    <NavBar/>
    <Outlet/>
    </>
  )
}
