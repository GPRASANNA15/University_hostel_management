import { useSelector } from "react-redux"
import { Navigate, Outlet, useLocation } from "react-router-dom"
import { RootState } from "../redux/store"

 export const ProtectedService=()=>{
    const location=useLocation()
     const isLoggedIn=useSelector((state:RootState)=>state.user.id!==-1)
     return(isLoggedIn)?<Outlet/>:<Navigate to={"/signIn"} state={{from:location}} replace/>

}