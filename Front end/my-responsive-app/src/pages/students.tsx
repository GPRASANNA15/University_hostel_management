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
} from '@mui/material';
import { styled } from '@mui/system';
import { getAllStudents, deleteStudent, registeredStudent, updateStudent } from '../services/students';

type StudentResponseDTO = {
    id: number;
    name: string;
    fatherName: string;
    motherName: string;
    nativePlace: string;
    phoneNumber: number;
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
};

type StudentFormData = {
    name: string;
    fatherName: string;
    motherName: string;
    nativePlace: string;
    phoneNumber: number;
    contactNumber: number;
    emailId: string;
    hostelId: number;
    currentAddress: string;
    community: string;
    dateOfBirth: string;
    guardianName: string;
    occupation: string;
    status: string;
};

const StyledContainer = styled(Box)(({ theme }) => ({
    padding: theme.spacing(4),
}));
const Student: React.FC = () => {
    const [students, setStudents] = useState<StudentResponseDTO[]>([]);
    const [formOpen, setFormOpen] = useState(false);
    const [formMode, setFormMode] = useState<'add' | 'edit' | 'view'>('add');
    const [selectedStudent, setSelectedStudent] = useState<StudentResponseDTO | null>(null);

    const {
        register,
        handleSubmit,
        reset,
        formState: { errors },
    } = useForm<StudentFormData>();

    useEffect(() => {
        fetchStudents();
    }, []);

    const fetchStudents = async () => {
        try {
            const response = await getAllStudents();
            setStudents(response.data);
        } catch (error) {
            console.error('Error fetching students details', error);
        }
    };
    const handleAdd = () => {
        setFormMode('add')
        setSelectedStudent(null);
        reset(
            {
                name: '',
                fatherName: '',
                motherName: '',
                nativePlace: '',
                phoneNumber: 1,
                contactNumber: 1,
                emailId: '',
                hostelId: 1,
                currentAddress: '',
                community: '',
                dateOfBirth: '',
                guardianName: '',
                occupation: '',
                status: '',
            });
        setFormOpen(true);
    };

    const handleView = (stud: StudentResponseDTO) => {
        setFormMode('view');
        setSelectedStudent(stud);
        reset({
            name: stud.name,
            fatherName: stud.fatherName,
            motherName: stud.motherName,
            nativePlace: stud.nativePlace,
            phoneNumber: 1,
            contactNumber: 1,
            emailId: stud.emailId,
            hostelId: 1,
            currentAddress: stud.currentAddress,
            community: stud.community,
            dateOfBirth: stud.dateOfBirth,
            guardianName: stud.guardianName,
            occupation: stud.occupation,
            status: stud.status,
        });
        setFormOpen(true);
    };
    const handleEdit = (stud: StudentResponseDTO) => {
        setFormMode('edit');
        setSelectedStudent(stud);
        reset({
            name: stud.name,
            fatherName: stud.fatherName,
            motherName: stud.motherName,
            nativePlace: stud.nativePlace,
            phoneNumber: 1,
            contactNumber: 1,
            emailId: stud.emailId,
            hostelId: 1,
            currentAddress: stud.currentAddress,
            community: stud.community,
            dateOfBirth: stud.dateOfBirth,
            guardianName: stud.guardianName,
            occupation: stud.occupation,
            status: stud.status,
        });
        setFormOpen(true);
    };
    const handleDelete = async (id: number) => {
        try {
            await deleteStudent(id);
            fetchStudents();
        } catch (error) {
            console.error('Delete failed', error);
            alert('Delete failed');
        }
    };
    const onSubmit = async (data: StudentFormData) => {
        try {
            if (formMode === 'add') {
                await registeredStudent(data);
            } else if (formMode === 'edit' && selectedStudent) {
                await updateStudent(selectedStudent.id, data);
            }
            fetchStudents();
            setFormOpen(false);
        } catch (error) {
            console.error('Submit failed', error);
            alert('Submit failed');
        }
    };
    return (
        <StyledContainer>
            <Typography variant="h4" align="center" gutterBottom>
                Students  List
            </Typography>
            <Button variant="contained" color="primary" onClick={handleAdd} sx={{ mb: 2 }}>
                Add Student
            </Button>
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
                        {students.map((stddata) => (
                            <TableRow key={stddata.id}>
                                <TableCell>{stddata.id}</TableCell>
                                <TableCell>{stddata.name}</TableCell>
                                <TableCell>{stddata.status}</TableCell>
                                <TableCell>
                                    <Button color="success" onClick={() => handleView(stddata)}>
                                        View
                                    </Button>
                                    <Button color="warning" onClick={() => handleEdit(stddata)}>
                                        Edit
                                    </Button>
                                    {stddata.status !== "TERMINATED" &&
                                        <Button color="error" onClick={() => handleDelete(stddata.id)}>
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
            ? 'Add Hostel'
            : formMode === 'edit'
            ? 'Edit Hostel'
            : 'View Hostel'}
        </DialogTitle>
        <DialogContent>
          <Box component="form" onSubmit={handleSubmit(onSubmit)}>
            <Grid container spacing={2} mt={1}>
            <Grid item xs={12}>
  <TextField
    label="Name"
    fullWidth
    {...register('name', { required: 'Name is required' })}
    disabled={formMode === 'view'}
    error={!!errors.name}
    helperText={errors.name?.message}
  />
</Grid>

<Grid item xs={12}>
  <TextField
    label="Father's Name"
    fullWidth
    {...register('fatherName', { required: "Father's Name is required" })}
    disabled={formMode === 'view'}
    error={!!errors.fatherName}
    helperText={errors.fatherName?.message}
  />
</Grid>

<Grid item xs={12}>
  <TextField
    label="Mother's Name"
    fullWidth
    {...register('motherName', { required: "Mother's Name is required" })}
    disabled={formMode === 'view'}
    error={!!errors.motherName}
    helperText={errors.motherName?.message}
  />
</Grid>

<Grid item xs={12}>
  <TextField
    label="Native Place"
    fullWidth
    {...register('nativePlace', { required: 'Native Place is required' })}
    disabled={formMode === 'view'}
    error={!!errors.nativePlace}
    helperText={errors.nativePlace?.message}
  />
</Grid>

<Grid item xs={12}>
  <TextField
    label="Phone Number"
    type="number"
    fullWidth
    {...register('phoneNumber', { required: 'Phone Number is required' })}
    disabled={formMode === 'view'}
    error={!!errors.phoneNumber}
    helperText={errors.phoneNumber?.message}
  />
</Grid>

<Grid item xs={12}>
  <TextField
    label="Contact Number"
    type="number"
    fullWidth
    {...register('contactNumber', { required: 'Contact Number is required' })}
    disabled={formMode === 'view'}
    error={!!errors.contactNumber}
    helperText={errors.contactNumber?.message}
  />
</Grid>

<Grid item xs={12}>
  <TextField
    label="Email ID"
    type="email"
    fullWidth
    {...register('emailId', { required: 'Email ID is required' })}
    disabled={formMode === 'view'}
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
    disabled={formMode === 'view'}
    error={!!errors.hostelId}
    helperText={errors.hostelId?.message}
  />
</Grid>

<Grid item xs={12}>
  <TextField
    label="Current Address"
    fullWidth
    multiline
    minRows={2}
    {...register('currentAddress', { required: 'Current Address is required' })}
    disabled={formMode === 'view'}
    error={!!errors.currentAddress}
    helperText={errors.currentAddress?.message}
  />
</Grid>

<Grid item xs={12}>
  <TextField
    label="Community"
    fullWidth
    {...register('community', { required: 'Community is required' })}
    disabled={formMode === 'view'}
    error={!!errors.community}
    helperText={errors.community?.message}
  />
</Grid>

<Grid item xs={12}>
  <TextField
    label="Date of Birth"
    type="date"
    fullWidth
    InputLabelProps={{ shrink: true }}
    {...register('dateOfBirth', { required: 'Date of Birth is required' })}
    disabled={formMode === 'view'}
    error={!!errors.dateOfBirth}
    helperText={errors.dateOfBirth?.message}
  />
</Grid>

<Grid item xs={12}>
  <TextField
    label="Guardian Name"
    fullWidth
    {...register('guardianName', { required: 'Guardian Name is required' })}
    disabled={formMode === 'view'}
    error={!!errors.guardianName}
    helperText={errors.guardianName?.message}
  />
</Grid>

<Grid item xs={12}>
  <TextField
    label="Occupation"
    fullWidth
    {...register('occupation', { required: 'Occupation is required' })}
    disabled={formMode === 'view'}
    error={!!errors.occupation}
    helperText={errors.occupation?.message}
  />
</Grid>

<Grid item xs={12}>
  <TextField
    label="Status"
    fullWidth
    {...register('status', { required: 'Status is required' })}
    disabled={formMode === 'view'}
    error={!!errors.status}
    helperText={errors.status?.message}
  />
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

export default Student;
