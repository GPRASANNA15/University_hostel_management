// src/services/userService.ts
import axios from 'axios';

const API_URL = 'http://localhost:8080/users';

export const registerUser = async (userData: any) => {
  return await axios.post(API_URL, userData, {
    headers: {
      'Content-Type': 'application/json',
    },
  });
}
const APIURL='http://localhost:8080/users/authenticate';
  export const authenticateUser=async(userData:any)=>{
    return await axios.post(APIURL,userData,{
      headers:{
        'Content-Type':'application/json',
      },
    });
  }

