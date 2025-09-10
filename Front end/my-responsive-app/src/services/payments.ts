import axios from "axios";

const BASE_URL = 'http://localhost:8080/payments';

// Get all hostels
export const getAllPayments = () => {
  return axios.get(BASE_URL);
};

// Register a new hostel
export const registerPayment = async (userData: any) => {
  return axios.post(BASE_URL, userData, {
    headers: {
      'Content-Type': 'application/json',
    },
  });
};

// Delete a hostel by ID
export const deletePayment = async (id: number) => {
  return axios.delete(`${BASE_URL}/${id}`);
};

// Edit a hostel by ID
export const editPayment = async (id: number, userData: any) => {
  return axios.put(`${BASE_URL}/${id}`, userData, {
    headers: {
      'Content-Type': 'application/json',
    },
  });
};


