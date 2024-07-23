import { Outlet } from 'react-router-dom'
import {NavBar}  from '../components/navComponent/NavBar'

export const DashBoard = ()=> {
  return (
    <>
    <NavBar/>
    <Outlet/>
    </>
  )
}
