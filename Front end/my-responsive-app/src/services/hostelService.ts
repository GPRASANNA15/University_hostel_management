import axios from "axios";

const BASE_URL = 'http://localhost:8080/hostels';

// Get all hostels
export const getAllHostels = () => {
  return axios.get(BASE_URL);
};

// Register a new hostel
export const registeredHostel = async (formData: FormData) => {
  return axios.post(BASE_URL, formData, {
    headers: {
      'Content-Type': 'multipart/form-data',
    },
  });
};

// Delete a hostel by ID
export const deleteHostel = async (id: number) => {
  return axios.delete(`${BASE_URL}/${id}`);
};

// Edit a hostel by ID
export const editHostel = async (id: number, formData: FormData) => {
  return axios.put(`${BASE_URL}/${id}`, formData, {
    headers: {
      'Content-Type': 'multipart/form-data',
    },
  });
};
export const getHostelbyLuxury=()=>{
  return axios.get(`${BASE_URL}/rooms`);
};

// Get a hostel by ID
export const getHostelById = (id: number) => {
  return axios.get(`${BASE_URL}/${id}`);
};
