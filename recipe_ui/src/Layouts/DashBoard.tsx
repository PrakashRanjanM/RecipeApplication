import { Outlet } from 'react-router-dom'
import {NavBar}  from '../Components/NavComponent/NavBar'

export const Mainlayout = ()=> {
  return (
    <>
    <NavBar/>
    <Outlet/>
    </>
  )
}
