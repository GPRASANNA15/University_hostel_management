import React, { useEffect, useState } from 'react';
import { useForm } from 'react-hook-form';
type PaymentResponseDTO={
    id: number;
    admissionId: number;
    paymentDate: string;
    amountPaid: number;
    currency: string;
    transactionId: string;
    paymentMode: string;
    feeManagementId: number[];
    feeManagementRuleId: number[];
};
type PaymentFormDTO={
    admissionId: number;
    paymentDate: string;
    amountPaid: number;
    currency: string;
    transactionId: string;
    paymentMode: string;
    feeManagementId: number[];
    feeManagementRuleId: number[];
};

const Payments:React.FC=()=>{
    const[payments,setPayments]=useState<PaymentResponseDTO>([]);
    const[openForm,setOpenForm]=useState(false);
    const[FormMode,setFormMode]=useState('add'||'view'||'edit');
    const[selectedPayments, setSelectedPayments]=useState<PaymentResponseDTO>;


const{
    register,
    handleSubmit,
    reset,
} =useForm<PaymentResponseDTO>();
   useEffect(()=>{
    fetchPayments();
   },[]);
   const fetchPayments=async()=>{
    try{
        await getPayments();
        console.log("fetch successful")
    }
    catch(error){
        console.log("error occured failed",error)
        alert("check console for details")
    }
   }

const handleAdd=()=>
{
    setFormMode('add');
    setSelectedPayments(null);
    reset({
      admissionId:1,
      paymentDate:'',
      paymentMode:'',
      amountPaid:1,
      currency:'',
      transactionId: '',
      feeManagementId:[],
      feeManagementRuleId:[],
    })
  setOpenForm(true);
};

const handleView=(payment:PaymentResponseDTO)=>
{
    setFormMode('view')
    setSelectedPayments(payment)
    reset({
       admissionId:payment.admissionId,
       paymentDate:payment.paymentDate,
       paymentMode:payment.paymentMode,
       amountPaid:payment.amountPaid,
       currency:payment.currency,
       transactionId:payment.transactionId,
       feeManagementId:payment.feeManagementId,
       feeManagementRuleId:payment.feeManagementRuleId, 
    })
    setOpenForm(true)
}
const handleDelete=async(id:PaymentFormDTO)=>{
    try{
        await deletePayment(id);
    }
    catch(error){
        console.log("deleting failed",error)
        alert("delete failed")
    }
    setOpenForm(false)
}
 
const OnSubmit=async(payment:PaymentResponseDTO)=>{
    if(FormMode==='add'){
        await addPayments(payment);
        console.log("payment created")
    }
    else if(FormMode==='edit'&&selectedPayments){
        await editPayments(selectedPayments.id,payment);

    }
}
}