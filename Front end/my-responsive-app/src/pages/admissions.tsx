import { styled, Box, FormControl, InputLabel } from '@mui/material';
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
} from '@mui/material';
import { getAllAdmissions, registeredAdmission, editAdmission, deleteAdmission, getAdmissionsByUserId } from '../services/admissions';


import { useSelector } from 'react-redux';
import { RootState } from '../redux/store';

type AdmissionResponseDTO = {
    id: number;
    name: string;
    fatherName: string;
    motherName: string;
    nativePlace: string;
    parentNumber: number;
    contactNumber: number;
    emailId: string;
    hostelId: number;
    currentAddress: string;
    community: string;
    dateOfBirth: string;
    guardianName: string;
    occupation: string;
    status: string;
    roomNumber: number;
    studId:number;
};

type AdmissionFormData = {
    name: string;
    fatherName: string;
    motherName: string;
    nativePlace: string;
    parentNumber: number;
    contactNumber: number;
    emailId: string;
    hostelId: number;
    currentAddress: string;
    community: string;
    dateOfBirth: string;
    guardianName: string;
    roomNumber: number;
    occupation: string;
    studId:number,
    status: string;
};
const StyledContainer = styled(Box)(({ theme }) => ({
    padding: theme.spacing(4),
}));
const Admissions: React.FC = () => {
    const [admissions, setAdmissions] = useState<AdmissionResponseDTO[]>([]);
    const [formOpen, setFormOpen] = useState(false);
    const [formMode, setFormMode] = useState<'add' | 'edit' | 'view'>('add');
    const [selectedAdmission, setSelectedAdmission] = useState<AdmissionResponseDTO | null>(null);
    const {
        register,
        handleSubmit,
        reset,
        formState: { errors },
    } = useForm<AdmissionFormData>();

    useEffect(() => {
        fetchAdmissions();
    }, []);

    const fetchAdmissions = async () => {
        try {
            const response:any = await((role==='Student')?getAdmissionsByUserId(userId): getAllAdmissions())
            setAdmissions(response.data);
            console.log("the current",response)
        } catch (error) {
            console.error('Error fetching hostels', error);
        }
    };
     
    const handleEdit = (admission: AdmissionResponseDTO) => {
        setFormMode('edit');
        setSelectedAdmission(admission);
        reset({
            name: admission.name,
            fatherName: admission.fatherName,
            motherName: admission.motherName,
            nativePlace: admission.nativePlace,
            parentNumber: admission.parentNumber,
            contactNumber: admission.contactNumber,
            emailId: admission.emailId,
            hostelId: admission.hostelId,
            currentAddress: admission.currentAddress,
            community: admission.community,
            dateOfBirth: admission.dateOfBirth,
            guardianName: admission.guardianName,
            occupation:admission.occupation,
            roomNumber: admission.roomNumber,
            studId:admission.studId,
        });
        setFormOpen(true);
    };

    const handleView = (admission: AdmissionResponseDTO) => {
        setFormMode('view');
        setSelectedAdmission(admission);
        reset({
            name: admission.name,
            fatherName: admission.fatherName,
            motherName: admission.motherName,
            nativePlace: admission.nativePlace,
            parentNumber: admission.parentNumber,
            contactNumber: admission.contactNumber,
            emailId: admission.emailId,
            hostelId: admission.hostelId,
            currentAddress: admission.currentAddress,
            community: admission.community,
            dateOfBirth: admission.dateOfBirth,
            guardianName: admission.guardianName,
            occupation:admission.occupation,
            roomNumber: admission.roomNumber,
            studId:admission.studId,
        });
        setFormOpen(true);
    };
    

    const handleDelete = async (id: number) => {
        try {
            await deleteAdmission(id);
            fetchAdmissions();
        } catch (error) {
            console.error('Delete failed', error);
            alert('Delete failed');
        }
    };
    const handleCancel=async(id:number)=>{
        try{
        const response=await editAdmission(id,{status:'CANCELLED'});
        fetchAdmissions();
        }
        catch(error){
console.error('submit failed',error)
alert("Cannot Cancel your Admission")
        }

    }

    const onSubmit = async (data: AdmissionFormData) => {
        try {
            if (formMode === 'add') {
               await registeredAdmission(data);
            } else if (formMode === 'edit' && selectedAdmission) {
                await editAdmission(selectedAdmission.id, data);
            }
            fetchAdmissions();
            setFormOpen(false);
        } catch (error) {
            console.error('Submit failed', error);
            alert('Submit failed');
        }
    };
    const user=useSelector((state:RootState)=>state.user)
    const{role,id:userId}=user
    console.log("The value from redux:",role)
    console.log("the id from redux:",userId);

 return (
        <StyledContainer>
            <Typography variant="h4" align="center" gutterBottom>
                Admission List
            </Typography>
            <TableContainer component={Paper}>
                <Table>
                    <TableHead>
                        <TableRow>
                            <TableCell>ID</TableCell>
                            <TableCell>Name</TableCell>
                            <TableCell>Status</TableCell>
                            <TableCell>Actions</TableCell>
                        </TableRow>
                    </TableHead>
                    <TableBody>
                        {admissions.map((admission) => (
                            <TableRow key={admission.id}>
                                <TableCell>{admission.id}</TableCell>
                                <TableCell>{admission.name}</TableCell>
                                <TableCell>{admission.status}</TableCell>
                                <TableCell>
                                    <Button color="success" onClick={() => handleView(admission)}>
                                        View
                                    </Button>
                                    {(admission.status==='PENDING')&&(
                                    <Button color="warning" onClick={() => handleEdit(admission)}>
                                        Edit
                                    </Button>)}
                                    {(admission.status === "PENDING" && role==='Admin')&&
                                        <Button color="error"  onClick={() => handleDelete(admission.id)}>
                                            Delete
                                        </Button>
                                    }
                                     {(role==='Student'&&admission.status==='PENDING')&&(
                                    <Button color='error'  onClick={()=>handleCancel(admission.id)}>Cancel</Button>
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
                        ? 'Add Admission'
                        : formMode === 'edit'
                            ? 'Edit Admission'
                            : 'View Admission'}
                </DialogTitle>
                <DialogContent>
                    <Box component="form" onSubmit={handleSubmit(onSubmit)}>
                        <Grid container spacing={2} mt={1}>
                            <Grid item xs={12}>
                                <TextField
                                    label="Name"
                                    fullWidth
                                    {...register('name', { required: 'Name is required' })}
                                    disabled={formMode==='view'||(role!=='Student')}
                                    error={!!errors.name}
                                    helperText={errors.name?.message}
                                />
                            </Grid>

                            <Grid item xs={12}>
                                <TextField
                                    label="Father Name"
                                    fullWidth
                                    {...register('fatherName', { required: 'Father Name is required' })}
                                    disabled={formMode==='view'||(role!=='Student')}
                                    error={!!errors.fatherName}
                                    helperText={errors.fatherName?.message}
                                />
                            </Grid>

                            <Grid item xs={12}>
                                <TextField
                                    label="Mother Name"
                                    fullWidth
                                    {...register('motherName', { required: 'Mother Name is required' })}
                                    disabled={formMode==='view'||(role!=='Student')}
                                    error={!!errors.motherName}
                                    helperText={errors.motherName?.message}
                                />
                            </Grid>

                            <Grid item xs={12}>
                                <TextField
                                    label="Native Place"
                                    fullWidth
                                    {...register('nativePlace', { required: 'Native Place is required' })}
                                    disabled={formMode==='view'||(role==='Admin' || role==='Warden')}
                                    error={!!errors.nativePlace}
                                    helperText={errors.nativePlace?.message}
                                />
                            </Grid>

                            <Grid item xs={12}>
                                <TextField
                                    label="Parent Number"
                                    type="number"
                                    fullWidth
                                    {...register('parentNumber', { required: 'Phone Number is required' })}
                                    disabled={formMode==='view'||(role!=='Student')
                                    }
                                    error={!!errors.parentNumber}
                                    helperText={errors.parentNumber?.message}
                                />
                            </Grid>

                            <Grid item xs={12}>
                                <TextField
                                    label="Contact Number"
                                    type="number"
                                    fullWidth
                                    {...register('contactNumber', { required: 'Contact Number is required' })}
                                    disabled={formMode==='view'||(role!=='Student')}
                                    error={!!errors.contactNumber}
                                    helperText={errors.contactNumber?.message}
                                />
                            </Grid>

                            <Grid item xs={12}>
                                <TextField
                                    label="Email ID"
                                    fullWidth
                                    {...register('emailId', { required: 'Email ID is required' })}
                                    disabled={formMode==='view'||role!=='Student'}
                                    error={!!errors.emailId}
                                    helperText={errors.emailId?.message}
                                />
                            </Grid>

                            <Grid item xs={12}>
                                <TextField
                                    label="Hostel ID"
                                    type="number"
                                    fullWidth
                                    {...register('hostelId', { required: 'Hostel ID is required' })}
                                    disabled={formMode==='view' || role!=='Student'}
                                    error={!!errors.hostelId}
                                    helperText={errors.hostelId?.message}
                                />
                            </Grid>

                            <Grid item xs={12}>
                                <TextField
                                    label="Current Address"
                                    fullWidth
                                    {...register('currentAddress', { required: 'Current Address is required' })}
                                    disabled={formMode==='view'||role!=='Student'}
                                    error={!!errors.currentAddress}
                                    helperText={errors.currentAddress?.message}
                                />
                            </Grid>

                            <Grid item xs={12}>
                                <TextField
                                    label="Community"
                                    fullWidth
                                    {...register('community', { required: 'Community is required' })}
                                    disabled={formMode==='view'||role!=='Student'}
                                    error={!!errors.community}
                                    helperText={errors.community?.message}
                                />
                            </Grid>

                            <Grid item xs={12}>
                                <TextField
                                    label="Date of Birth"
                                    type="string"
                                    fullWidth
                                    {...register('dateOfBirth', { required: 'Date of Birth is required' })}
                                    disabled={formMode==='view'||role!=='Student'}
                                    error={!!errors.dateOfBirth}
                                    helperText={errors.dateOfBirth?.message}

                                />
                            </Grid>

                            <Grid item xs={12}>
                                <TextField
                                    label="Guardian Name"
                                    fullWidth
                                    {...register('guardianName', { required: 'Guardian Name is required' })}
                                    disabled={formMode==='view'||role!=='Student'}
                                    error={!!errors.guardianName}
                                    helperText={errors.guardianName?.message}
                                />
                            </Grid>
                            <Grid item xs={12}>
                                <TextField
                                    label="Occupation"
                                    fullWidth
                                    {...register('occupation', { required: 'occupation is required' })}
                                    disabled={formMode==='view'||role!=='Student'}
                                    error={!!errors.occupation}
                                    helperText={errors.occupation?.message}
                                />
                            </Grid>
                            {formMode==='view' &&(
                            <Grid item xs={12}>
                                <TextField
                                    label="Room number"
                                    fullWidth
                                    {...register('roomNumber' )}
                                    disabled={formMode==='view'||formMode==='edit'}
                                 />
                            </Grid>)}
                            {formMode==='view'&&(
                            <Grid item xs={12}>
                                <TextField
                                    label="Student Id"
                                    fullWidth
                                    {...register('studId' )}
                                    disabled={formMode==='view'||role==='Student'}
                                 />
                            </Grid>     
                            )}
                            <Grid item xs={12}>
                                <FormControl fullWidth >
                                    <InputLabel id="status" sx={{color:'gray'}}>Status</InputLabel>
                                <Select
                                    fullWidth
                                    label="Status"
                                    defaultValue={selectedAdmission?.status || 'PENDING'}
                                    {...register('status', { required: 'Status is required' })}
                                    disabled={formMode=== 'view'||role==='Student'}
                                      
                                >
                                    <MenuItem value="PENDING">PENDING</MenuItem>
                                    <MenuItem value="APPROVED">APPROVED</MenuItem>
                                    <MenuItem value="REJECTED">REJECTED</MenuItem>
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

export default Admissions;
