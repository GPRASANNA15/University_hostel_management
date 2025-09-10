// services/FeeManagementService.ts
import axios from "axios";
const API_URL = "http://localhost:8080/feeManagementRule";

export const getAllRules = () => axios.get(API_URL);
export const registerRule = (room: any) => axios.post(API_URL, room);
export const updateRule = (id: number, room: any) => axios.put(`${API_URL}/${id}`, room);
export const deleteRule = (id: number) => axios.delete(`${API_URL}/${id}`);
