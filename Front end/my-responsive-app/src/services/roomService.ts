// services/RoomService.ts
import axios from "axios";
const API_URL = "http://localhost:8080/rooms";


export const getAllRooms = () => axios.get(API_URL);
export const registerRoom = (room: any) => axios.post(API_URL, room);
export const updateRoom = (number: number, room: any) => axios.put(`${API_URL}/${number}`, room);
export const deleteRoom = (number: number) => axios.delete(`${API_URL}/${number}`);
