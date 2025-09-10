import axios from 'axios';
const BASE_URL="http://localhost:8080/admissions";
export const getAllAdmissions = () => {
    return axios.get(BASE_URL);
  };
  
  export const getAdmissionsByUserId=(userId:any)=>{
    return axios.get(`${BASE_URL}/users/${userId}`)
  }
  
  // Register a new hostel
  export const registeredAdmission = async (userData: any) => {
    return axios.post(BASE_URL, userData, {
      headers: {
        'Content-Type': 'application/json',
      },
    });
  };
  
  // Delete a hostel by ID
  export const deleteAdmission = async (id: number) => {
    return axios.delete(`${BASE_URL}/${id}`);
  };
  
  // Edit a hostel by ID
  export const editAdmission = async (id: number, userData: any) => {
    return axios.put(`${BASE_URL}/${id}`, userData, {
      headers: {
        'Content-Type': 'application/json',
      },
    });
  };
  
  
  