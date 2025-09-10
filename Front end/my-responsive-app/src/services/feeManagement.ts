// services/FeeManagementService.ts
import axios from "axios";
const API_URL = "http://localhost:8080/fees";

export const getAllFees = () => axios.get(API_URL);
export const registerFee = (room: any) => axios.post(API_URL, room);
export const updateFee = (id: number, room: any) => axios.put(`${API_URL}/${id}`, room);
export const deleteFee = (id: number) => axios.delete(`${API_URL}/${id}`);
