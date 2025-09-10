import React, { useEffect, useState } from 'react';
import { useForm } from 'react-hook-form';
import {
    Box,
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
    FormControl,
    InputLabel,
} from '@mui/material';
import { styled } from '@mui/system';
import { getAllFees, deleteFee, registerFee, updateFee, } from '../services/feeManagement';
import { useSelector } from 'react-redux';
import { RootState } from '../redux/store';
type FeeManagementResponseDTO = {
    id: number;
   feeName: string;
    yearOfStudy: string;
    feeCategory: string;
    amount: number;
    currency: string;
    status: string;

};
type FeeManagementFormData = {
    studentId: number;
    feeName: string;
    yearOfStudy: string;
    feeCategory: string;
    amount: number;
    currency: string;
    status: string;
};
const StyledContainer = styled(Box)(({ theme }) => ({
    padding: theme.spacing(4),
}));
const FeeManagement: React.FC = () => {
    const [Fees, setFees] = useState<FeeManagementResponseDTO[]>([]);
    const [formOpen, setFormOpen] = useState(false);
    const [formMode, setFormMode] = useState<'add' | 'edit' | 'view'>('add');
    const [selectedFeeManagement, setSelectedFeeManagement] = useState<FeeManagementResponseDTO | null>(null);

    const {
        register,
        handleSubmit,
        reset,
        formState: { errors },
    } = useForm<FeeManagementFormData>();
    useEffect(() => {
        fetchFees();
    }, []);
    const fetchFees = async () => {
        try {
            const response = await getAllFees();
            setFees(response.data);
        } catch (error) {
            console.error('Error fetching fee id', error);
        }
    };


    const handleAdd = () => {
        setFormMode('add');
        setSelectedFeeManagement(null);
        reset({
            feeName:'',
            yearOfStudy: '',
            feeCategory: '',
            amount: 1,
            currency: '',
            status: 'PENDING',
        });
        setFormOpen(true);
    };
    const handleView = (feeId: FeeManagementResponseDTO) => {
        setFormMode('view');
        setSelectedFeeManagement(feeId);
        reset({
            feeName:feeId.feeName,
            yearOfStudy: feeId.yearOfStudy,
            feeCategory: feeId.feeCategory,
            amount: feeId.amount,
            currency: feeId.currency,
            status: feeId.status,
        });
        setFormOpen(true);
    };
    const handleEdit = (feeId: FeeManagementResponseDTO) => {
        setFormMode('edit');
        setSelectedFeeManagement(feeId);
        reset({
           feeName:feeId.feeName,
            yearOfStudy: feeId.yearOfStudy,
            feeCategory: feeId.feeCategory,
            amount: feeId.amount,
            currency: feeId.currency,
            status: feeId.status,
        });
        setFormOpen(true);
    };
    const handleDelete = async (id: number) => {
        try {
            await deleteFee(id);
            fetchFees();
        } catch (error) {
            console.error('Delete failed', error);
            alert('Delete failed');
        }
    };
    const onSubmit = async (data: FeeManagementFormData) => {
        try {
            
            if (formMode === 'add') {
                await registerFee(data);
            } else if (formMode === 'edit' && selectedFeeManagement) {
                await updateFee(selectedFeeManagement.id, data);
            }
            fetchFees();
            setFormOpen(false);
        } catch (error) {
            console.error('Submit failed', error);
            alert('Submit failed');
        }
    };
const role=useSelector((state:RootState)=>state.user.role)
console.log("the role from redux:",role)
    return (
        <StyledContainer>
            <Typography variant="h4" align="center" gutterBottom>
                Fee Id List
            </Typography>
            {role=='Admin'&&(
            <Button variant="contained" color="primary" onClick={handleAdd} sx={{ mb: 2 }}>
                Add Fee
            </Button>)}
            <TableContainer component={Paper}>
                <Table>
                    <TableHead>
                        <TableRow>
                            <TableCell>ID</TableCell>
                            <TableCell>Fee Name</TableCell>
                            <TableCell>Status</TableCell>
                            <TableCell>Actions</TableCell>
                        </TableRow>
                    </TableHead>
                    <TableBody>
                        {Fees.filter(fee=>role==='Student'||role==='Warden'?fee.status==='ACTIVE':true).map((fee) => (
                            <TableRow key={fee.id}>
                                <TableCell>{fee.id}</TableCell>
                                <TableCell>{fee.feeName}</TableCell>
                                <TableCell>{fee.status}</TableCell>
                                <TableCell>
                                    <Button color="success" onClick={() => handleView(fee)}>
                                        View
                                    </Button>
                                    {role=='Admin'&&(
                                    <Button color="warning" onClick={() => handleEdit(fee)}>
                                        Edit
                                    </Button>)}
                                    {fee.status !== "TERMINATED" && role==='Admin'&&(
                                        <Button color="error" onClick={() => handleDelete(fee.id)}>
                                            Delete
                                        </Button>
                                    )}
                                </TableCell>
                            </TableRow>
                        ))}
                    </TableBody>
                </Table>
            </TableContainer>

            <Dialog open={formOpen} onClose={() => setFormOpen(false)} fullWidth maxWidth="sm">
                <DialogTitle>
                    {formMode === 'add'
                        ? 'Add FeeId'
                        : formMode === 'edit'
                            ? 'Edit FeeId'
                            : 'View FeeId'}
                </DialogTitle>
                <DialogContent>
                    <Box component="form" onSubmit={handleSubmit(onSubmit)}>
                        <Grid container spacing={2} mt={1}>
                            <Grid item xs={12}>
                                <TextField
                                    label="Fee Name"
                                    fullWidth
                                    {...register('feeName', { required: 'Student ID is required' })}
                                    disabled={formMode === 'view'}
                                    error={!!errors.feeName}
                                    helperText={errors.feeName?.message}
                                />
                            </Grid>

                            <Grid item xs={12}>
                                <TextField
                                    label="Year of Study"
                                    fullWidth
                                    {...register('yearOfStudy', { required: 'Year of Study is required' })}
                                    disabled={formMode === 'view'}
                                    error={!!errors.yearOfStudy}
                                    helperText={errors.yearOfStudy?.message}
                                />
                            </Grid>

                            <Grid item xs={12}>
                                <TextField
                                    label="Fee Category"
                                    fullWidth
                                    {...register('feeCategory', { required: 'Fee Category is required' })}
                                    disabled={formMode === 'view'}
                                    error={!!errors.feeCategory}
                                    helperText={errors.feeCategory?.message}
                                />
                            </Grid>

                            <Grid item xs={12}>
                                <TextField
                                    label="Amount"
                                    type="number"
                                    fullWidth
                                    {...register('amount', { required: 'Amount is required' })}
                                    disabled={formMode === 'view'}
                                    error={!!errors.amount}
                                    helperText={errors.amount?.message}
                                />
                            </Grid>

                            <Grid item xs={12}>
                                <TextField
                                    label="Currency"
                                    fullWidth
                                    {...register('currency', { required: 'Currency is required' })}
                                    disabled={formMode === 'view'}
                                    error={!!errors.currency}
                                    helperText={errors.currency?.message}
                                />
                            </Grid>

                            <Grid item xs={12}>
                                <FormControl fullWidth>
                                <InputLabel id="status" sx={{color:'gray'}}>Status</InputLabel>
                                <Select
                                    fullWidth
                                    label="Status"
                                    defaultValue={selectedFeeManagement?.status|| 'PENDING'}
                                    {...register('status', { required: 'Status is required' })}
                                    disabled={formMode === 'view'}
                                    >
                                      <MenuItem value="PENDING">PENDING</MenuItem>
                                      <MenuItem value="ACTIVE">ACTIVE</MenuItem>
                                      <MenuItem value="TERMINATED">TERMINATED</MenuItem>  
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

               export default FeeManagement;           
