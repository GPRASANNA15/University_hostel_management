import { createSlice, PayloadAction } from "@reduxjs/toolkit"

interface UserState{
    role:string
    userName:string
    id:number

}
const initialState:UserState={
    role:'',
    userName:'',
    id:-1
}
const userSlice=createSlice({
    name:'user',
    initialState,
    reducers:
    {
        setUserDetails:(state,action:PayloadAction<any>)=>{
            state.userName=action.payload.userName
            state.role=action.payload.role
            state.id=action.payload.id
        },
        logOut:(state)=>{
            state.userName=''
            state.role=''
            state.id=-1
        }
    },

});
export const{setUserDetails,logOut}=userSlice.actions;
export default userSlice.reducer;