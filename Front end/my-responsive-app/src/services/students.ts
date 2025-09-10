import axios from "axios";

const BASE_URL = 'http://localhost:8080/studentDetails';

export const getAllStudents = () => {
  return axios.get(BASE_URL);
};

export const registeredStudent = async (userData: any) => {
  return axios.post(BASE_URL, userData, {
    headers: {
      'Content-Type': 'application/json',
    },
  });
};

export const deleteStudent = async (id: number) => {
  return axios.delete(`${BASE_URL}/${id}`);
};


export const updateStudent = async (id: number, userData: any) => {
  return axios.put(`${BASE_URL}/${id}`, userData, {
    headers: {
      'Content-Type': 'application/json',
    },
  });
};


export const getHostelById = (id: number) => {
  return axios.get(`${BASE_URL}/${id}`);
};
