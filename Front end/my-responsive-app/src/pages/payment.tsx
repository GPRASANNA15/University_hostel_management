import { Box, styled } from '@mui/material';
import React, { useEffect, useState } from 'react';
import { useForm } from 'react-hook-form';
import {
    Button,
    Dialog,
    DialogActions,
    DialogContent,
    DialogTitle,
    Grid,
    MenuItem,
    Select,
    Table,
    TableBody,
    TableCell,
    TableContainer,
    TableHead,
    TableRow,
    TextField,
    Typography,
    Paper,
    InputLabel,
    FormControl,
} from '@mui/material';
import { deletePayment, editPayment, getAllPayments, registerPayment } from '../services/payments';
import FeeRuleManagement from './feeManagementRule';
import { RootState } from '../redux/store';
import { useSelector} from 'react-redux';
type PaymentResponseDTO = {
    id: number;
    admissionId: number;
    paymentDate: string;
    amountPaid: number;
    currency: string;
    transactionId: string;
    paymentMode: string;
    feeManagementId: string[];
    feeManagementRuleId: string[];
    status: string;
    studentId:number;
};
type PaymentFormData =
    {
        admissionId: number;
        paymentDate: string;
        amountPaid: number;
        currency: string;
        transactionId: string;
        paymentMode: string;
        feeManagementId: string[]|string;
        feeManagementRuleId: string[]|string;
        studentId:number;
        status: string;
    };

const StyledContainer = styled(Box)(({ theme }) => ({
    padding: theme.spacing(4),
}));

const Payments: React.FC = () => {
    const [payments, setPayments] = useState<PaymentResponseDTO[]>([]);
    const [formOpen, setFormOpen] = useState(false);
    const [formMode, setFormMode] = useState<'add' | 'edit' | 'view'>('add');
    const [selectedPayments, setSelectedPayments] = useState<PaymentResponseDTO | null>(null);
    const {
        register,
        handleSubmit,
        reset,
        formState: { errors },
    } = useForm<PaymentFormData>();

    useEffect(() => {
        fetchPayments();
    }, []);

    const fetchPayments = async () => {
        try {
            const response = await getAllPayments();
            setPayments(response.data);
        } catch (error) {
            console.error('Error fetching hostels', error);
        }
    };
    const handleAdd = () => {
        setFormMode('add')
        setSelectedPayments(null);
        reset(
            {
                admissionId: 1,
                paymentDate: '',
                paymentMode: '',
                amountPaid: 1,
                currency: '',
                transactionId: '',
                feeManagementId: [''],
                feeManagementRuleId:[''],
                studentId:1,
                status: 'PENDING'
            });
        setFormOpen(true);
    };

    const handleView = (payment: PaymentResponseDTO) => {
        setFormMode('view');
        setSelectedPayments(payment);
        reset({
            admissionId: payment.admissionId,
            paymentDate: payment.paymentDate,
            paymentMode: payment.paymentMode,
            amountPaid: payment.amountPaid,
            currency: payment.currency,
            transactionId: payment.transactionId,
            feeManagementId: payment.feeManagementId,
            feeManagementRuleId: payment.feeManagementRuleId,
            studentId:payment.studentId,
            status:payment.status,
        });
        setFormOpen(true);
    };
    const handleEdit = (payment: PaymentResponseDTO) => {
        setFormMode('edit');
        setSelectedPayments(payment);
        reset({
            admissionId: payment.admissionId,
            paymentDate: payment.paymentDate,
            paymentMode: payment.paymentMode,
            amountPaid: payment.amountPaid,
            currency: payment.currency,
            transactionId: payment.transactionId,
            feeManagementId: payment.feeManagementId,
            feeManagementRuleId: payment.feeManagementRuleId,
            studentId:payment.studentId,
            status:payment.status,
        });
        setFormOpen(true);
    };

    const handleDelete = async (id: number) => {
        try {
            await deletePayment(id);
            fetchPayments();
        }
        catch (error) {
            console.error("delete failed", error)
            alert("delete failed");
        }
    };

    const onSubmit = async (data: PaymentFormData) => {
        try {
            const formattedData={...data,feeManagementId: typeof data.feeManagementId==='string'
                ?data.feeManagementId
                .split(',').map((p)=>p.trim())
                :data.feeManagementId,
                feeManagementRuleId:typeof data.feeManagementRuleId==='string'?
                data.feeManagementRuleId.split(',').map((p)=>p.trim())
                :data.feeManagementRuleId,};
            if (formMode === 'add') {
                await registerPayment(formattedData);
            }else if (formMode === 'edit' && selectedPayments) {
                await editPayment(selectedPayments.id, formattedData);
            }
            fetchPayments();
            setFormOpen(false);
        } catch (error) {
            console.error('Submit failed', error);
            alert('Submit failed');
        }
    };
    const role=useSelector((state:RootState)=>state.user.role)
    console.log("the role recieved from redux:",role)
    return (
        <StyledContainer>
            <Typography variant="h4" align="center" gutterBottom>
                Payment List
            </Typography>
            {role==='Student'&&(
            <Button variant="contained" color="primary" onClick={handleAdd} sx={{ mb: 2 }}>
                Add Payment
            </Button>)}
            <TableContainer component={Paper}>
                <Table>
                    <TableHead>
                        <TableRow>
                            <TableCell>ID</TableCell>
                            <TableCell>Admission ID</TableCell>
                            <TableCell>Student ID</TableCell>
                            <TableCell>FeeManagement ID</TableCell>
                            <TableCell>FeeManagementRule ID</TableCell>
                            <TableCell>Status</TableCell>
                            <TableCell>Actions</TableCell>
                        </TableRow>
                    </TableHead>
                    <TableBody>
                        {payments.map((payment) => (
                            <TableRow key={payment.id}>
                                <TableCell>{payment.id}</TableCell>
                                <TableCell>{payment.admissionId}</TableCell>
                                <TableCell>{payment.studentId}</TableCell>
                                <TableCell>{payment.feeManagementId.join(',')}</TableCell>
                                <TableCell>{payment.feeManagementRuleId.join(',')}</TableCell>
                                <TableCell>{payment.status}</TableCell>
                                <TableCell>
                                    <Button color="success" onClick={() => handleView(payment)}>
                                        View
                                    </Button>
                                    {(role==='Admin'||role==='Student')&&(
                                    <Button color="warning" onClick={() => handleEdit(payment)}>
                                        Edit
                                    </Button>)}
                                    {(payment.status !== "TERMINATED" || role!=='Student')&&
                                        <Button color="error" onClick={() => handleDelete(payment.id)}>
                                            Delete
                                        </Button>}
                                </TableCell>
                            </TableRow>
                        ))}
                    </TableBody>
                </Table>
            </TableContainer>
            <Dialog open={formOpen} onClose={() => setFormOpen(false)} fullWidth maxWidth="sm">
                <DialogTitle>
                    {formMode === 'add'
                        ? 'Add Payment'
                        : formMode === 'edit'
                            ? 'Edit Payment'
                            : 'View Payment'
                    }
                </DialogTitle>
                <DialogContent>
                    <Box component="form" onSubmit={handleSubmit(onSubmit)}>
                        <Grid container spacing={2} mt={1}>
                            <Grid item xs={12}>
                                <TextField
                                    label="Admission ID"
                                    type="number"
                                    fullWidth
                                    {...register('admissionId', { required: 'Admission ID is required' })}
                                    disabled={formMode === 'view'||role!=='Student'}
                                    error={!!errors.admissionId}
                                    helperText={errors.admissionId?.message}
                                />
                            </Grid>
                            <Grid item xs={12}>
                                <TextField
                                    label="Student ID"
                                    type="number"
                                    fullWidth
                                    {...register('studentId', { required: 'student ID is required' })}
                                    disabled={formMode === 'view'||role!=='Student'}
                                    error={!!errors.studentId}
                                    helperText={errors.studentId?.message}
                                />
                            </Grid>

                            <Grid item xs={12}>
                                <TextField
                                    label="Payment Date"
                                    type="string"
                                    fullWidth
                                    {...register('paymentDate')}
                                    disabled={formMode === 'view'||role!=='Student'}
                                />
                            </Grid>

                            <Grid item xs={12}>
                                <TextField
                                    label="Payment Mode"
                                    fullWidth
                                    {...register('paymentMode')}
                                    disabled={formMode === 'view'||role!=='Student'}
                                />
                            </Grid>

                            <Grid item xs={12}>
                                <TextField
                                    label="Amount Paid"
                                    type="number"
                                    fullWidth
                                    {...register('amountPaid')}
                                    disabled={formMode === 'view'||role!=='Student'}
                                />
                            </Grid>

                            <Grid item xs={12}>
                                <TextField
                                    label="Currency"
                                    fullWidth
                                    {...register('currency')}
                                    disabled={formMode === 'view'||role!=='Student'}
                                />
                            </Grid>

                            <Grid item xs={12}>
                                <TextField
                                    label="Transaction ID"
                                    fullWidth
                                    {...register('transactionId')}
                                    disabled={formMode === 'view'||role!=='Student'}
                                />
                            </Grid>

                            <Grid item xs={12}>
                                <TextField
                                    label="Fee Management ID"
                                    fullWidth
                                    {...register('feeManagementId')}
                                    disabled={formMode === 'view'||role!=='Student'}
                                />
                            </Grid>

                            <Grid item xs={12}>
                                <TextField
                                    label="Fee Management Rule ID"
                                    fullWidth
                                    {...register('feeManagementRuleId')}
                                    disabled={formMode === 'view'||role!=='Student'}
                                />
                            </Grid>

                            <Grid item xs={12}>
                                <FormControl fullWidth disabled={(formMode === 'view'||role==='Student')}>
                                    <InputLabel>Status</InputLabel>
                                    <Select
                                        fullWidth
                                        label="Status"
                                        defaultValue="PENDING"
                                        {...register('status')}
                                        >
                                        <MenuItem value="PENDING">PENDING</MenuItem>
                                        <MenuItem value="SUCCESSFUL">SUCCESSFUL</MenuItem>
                                        <MenuItem value="FAILED">FAILED</MenuItem>
                                    </Select>
                                </FormControl>
                            </Grid>
                        </Grid>
                        {formMode !== 'view' ? (
                            <DialogActions sx={{ mt: 2 }}>
                                <Button type="submit" variant="contained">
                                    Submit
                                </Button>
                                <Button onClick={() => setFormOpen(false)}>Cancel</Button>
                            </DialogActions>
                        ) : (
                            <DialogActions sx={{ mt: 2 }}>
                                <Button onClick={() => setFormOpen(false)}>Close</Button>
                            </DialogActions>
                        )}
                    </Box>
                </DialogContent>
            </Dialog>
        </StyledContainer>
    );
};

export default Payments;



