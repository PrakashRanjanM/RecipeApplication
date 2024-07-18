import { Outlet } from 'react-router-dom'
import {Navbar}  from '../Components/NavComponent/Navbar'

export const Mainlayout = ()=> {
  return (
    <>
    <Navbar/>
    <Outlet/>
    </>
  )
}
