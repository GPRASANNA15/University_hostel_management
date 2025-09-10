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
import { getAllRules, deleteRule, registerRule, updateRule } from '../services/feeManagementRule';
import { useSelector } from 'react-redux';
import { RootState } from '../redux/store';
type FeeRuleResponseDTO = {
    id: number;
    feeManagementId: number;
    rule: string;
    description: string;
    amount: number;
    validFrom: string;
    validTo: string;
    status: string;
};

type FeeRuleFormData = {
    feeManagementId: number;
    rule: string;
    description: string;
    amount:number;
    validFrom: string;
    validTo: string;
    status: string;
};
const StyledContainer = styled(Box)(({ theme }) => ({
    padding: theme.spacing(4),
}));

const FeeRuleManagement: React.FC = () => {
    const [FeeRules, setFeeRules] = useState<FeeRuleResponseDTO[]>([]);
    const [formOpen, setFormOpen] = useState(false);
    const [formMode, setFormMode] = useState<'add' | 'edit' | 'view'>('add');
    const [selectedFeeRuleManagement, setSelectedFeeRuleManagement] = useState<FeeRuleResponseDTO | null>(null);

    const {
        register,
        handleSubmit,
        reset,
        formState: { errors },
    } = useForm<FeeRuleFormData>();
    useEffect(() => {
        fetchRules();
    }, []);
    const fetchRules = async () => {
        try {
            const response = await getAllRules();
            setFeeRules(response.data);
        } catch (error) {
            console.error('Error fetching fee rules', error);
        }
    };
    const handleAdd = () => {
        setFormMode('add');
        setSelectedFeeRuleManagement(null);
        reset({
            feeManagementId:1,
            rule: '',
            description: '',
            amount:1,
            validFrom:'',
            validTo:'',
            status: 'PENDING',

        });
        setFormOpen(true);
    };
    const handleView = (rule: FeeRuleResponseDTO) => {
        setFormMode('view');
        setSelectedFeeRuleManagement(rule);
        reset({
            feeManagementId:rule.feeManagementId,
            rule: rule.rule,
            description: rule.description,
            amount:rule.amount,
            validFrom:rule.validFrom,
            validTo:rule.validTo,
            status: rule.status,
        });
        setFormOpen(true);
    };
    const handleEdit = (rule: FeeRuleResponseDTO) => {
        setFormMode('edit');
        setSelectedFeeRuleManagement(rule);
        reset({
            feeManagementId: rule.feeManagementId,
            rule: rule.rule,
            description: rule.description,
            amount:rule.amount,
            validFrom:rule.validFrom,
            validTo:rule.validTo,
            status: rule.status,

        });
        setFormOpen(true);
    };
    const handleDelete = async (id: number) => {
        try {
            await deleteRule(id);
            fetchRules();
        } catch (error) {
            console.error('Delete failed', error);
            alert('Delete failed');
        }
    };
    const onSubmit = async (data: FeeRuleFormData) => {
        try {
            
            if (formMode === 'add') {
                await registerRule(data);
            } else if (formMode === 'edit' && selectedFeeRuleManagement) {
                await updateRule(selectedFeeRuleManagement.id, data);
            }
            fetchRules();
            setFormOpen(false);
        } catch (error) {
            console.error('Submit failed', error);
            alert('Submit failed');
        }
    };
    const role=useSelector((state:RootState)=>state.user.role)
    console.log("the value from redux:",role)
    return (
        <StyledContainer>
            <Typography variant="h4" align="center" gutterBottom>
                Fee Rule List
            </Typography>
            {role=='Admin'&&(
            <Button variant="contained" color="primary" onClick={handleAdd} sx={{ mb: 2 }}>
                Add rule
            </Button>)}
            <TableContainer component={Paper}>
                <Table>
                    <TableHead>
                        <TableRow>
                            <TableCell>ID</TableCell>
                            <TableCell>Rule </TableCell>
                            <TableCell>Status</TableCell>
                            <TableCell>Actions</TableCell>
                        </TableRow>
                    </TableHead>
                    <TableBody>
                        {FeeRules.filter(rule=>role==='Student'||role==='Warden'?rule.status==='ACTIVE':true).map((rule) => (
                            <TableRow key={rule.id}>
                                <TableCell>{rule.id}</TableCell>
                                <TableCell>{rule.rule}</TableCell>
                                <TableCell>{rule.status}</TableCell>
                                <TableCell>
                                    <Button color="success" onClick={() => handleView(rule)}>
                                        View
                                    </Button>
                                    {role=='Admin'&&(
                                    <Button color="warning" onClick={() => handleEdit(rule)}>
                                        Edit
                                    </Button>)}
                                    {rule.status !== "DELETED" && role=='Admin'&&
                                        <Button color="error" onClick={() => handleDelete(rule.id)}>
                                            Delete
                                        </Button>
                                    }
                                </TableCell>
                            </TableRow>
                        ))}
                    </TableBody>
                </Table>
            </TableContainer>


            <Dialog open={formOpen} onClose={() => setFormOpen(false)} fullWidth maxWidth="sm">
                <DialogTitle>
                    {formMode === 'add'
                        ? 'Add Rule'
                        : formMode === 'edit'
                            ? 'Edit Rule'
                            : 'View Rule'}
                </DialogTitle>
                <DialogContent>
                    <Box component="form" onSubmit={handleSubmit(onSubmit)}>
                        <Grid container spacing={2} mt={1}>
                            <Grid item xs={12}>
                                <TextField
                                    label="Amount"
                                    type="text"
                                    fullWidth
                                    {...register('amount', { required: 'amount is required' })}
                                    disabled={formMode === 'view'}
                                    error={!!errors.amount}
                                    helperText={errors.amount?.message}
                                />
                            </Grid>

                            <Grid item xs={12}>
                                <TextField
                                    label="ValidFrom"
                                    type="text"
                                    fullWidth
                                    {...register('validFrom', { required: 'valid from is required' })}
                                    disabled={formMode === 'view'}
                                    error={!!errors.validFrom}
                                    helperText={errors.validFrom?.message}
                                />
                            </Grid>

                            <Grid item xs={12}>
                                <TextField
                                    label="Fee Management ID"
                                    type="text"
                                    fullWidth
                                    {...register('feeManagementId', { required: 'Fee Management ID is required'})}
                                    disabled={formMode === 'view'}
                                    error={!!errors.feeManagementId}
                                    helperText={errors.feeManagementId?.message}
                                />
                            </Grid>
                            <Grid item xs={12}>
                                <TextField
                                    label="ValidTO"
                                    type="text"
                                    fullWidth
                                    {...register('validTo', { required: 'Valid Till date is required'})}
                                    disabled={formMode === 'view'}
                                    error={!!errors.validTo}
                                    helperText={errors.validTo?.message}
                                />
                            </Grid>
                            <Grid item xs={12}>
                                <TextField
                                    label="Rule"
                                    type="text"
                                    fullWidth
                                    {...register('rule', { required: 'Rule is required' })}
                                    disabled={formMode === 'view'}
                                    error={!!errors.rule}
                                    helperText={errors.rule?.message}
                                />
                            </Grid>

                            <Grid item xs={12}>
                                <TextField
                                    label="Description"
                                    type="text"
                                    fullWidth
                                    {...register('description', { required: 'Description is required' })}
                                    disabled={formMode === 'view'}
                                    error={!!errors.description}
                                    helperText={errors.description?.message}
                                />
                            </Grid>

                            <Grid item xs={12}>
                                <FormControl fullWidth >
                                    <InputLabel id="status" sx={{color:'gray'}}>Status</InputLabel>
                                <Select
                                    label="Status"
                                    type="text"
                                    fullWidth
                                    {...register('status', { required: 'Status is required' })}
                                    defaultValue={selectedFeeRuleManagement?.status||'PENDING'}
                                    disabled={formMode === 'view'}
                                    >
                                        <MenuItem value="PENDING">PENDING</MenuItem>
                                        <MenuItem value="ACTIVE">ACTIVE</MenuItem>
                                        <MenuItem value="INACTIVE">INACTIVE</MenuItem>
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

export default FeeRuleManagement;


