import React, { useEffect, useState } from 'react';
import {
  getAllHostels,
  deleteHostel,
  editHostel,
  registeredHostel,
  getHostelbyLuxury,
} from '../services/hostelService.ts';
import {
  Box,
  Grid,
  Typography,
  Card,
  CardMedia,
  CardContent,
  CardActions,
  Button,
  Dialog,
  DialogActions,
  DialogContent,
  DialogTitle,
  TextField,
  FormControl,
  InputLabel,
  Select,
  MenuItem,
} from '@mui/material';
import { useSelector } from 'react-redux';
import { useForm, Controller } from 'react-hook-form';

type HostelResponseDTO = {
  id: number;
  name: string;
  capacity: number;
  pictures: string[];
  hostelTimings: string;
  status: string;

};

type HostelFormData = {
  name: string;
  capacity: number;
  pictures: FileList | null;
  hostelTimings: string;
  status: string;
 
};

const HostelsCRUD: React.FC = () => {
  const [hostels, setHostels] = useState<HostelResponseDTO[]>([]);
  const [formOpen, setFormOpen] = useState(false);
  const [formMode, setFormMode] = useState<'add' | 'edit' | 'view'>('add');
  const [selectedHostel, setSelectedHostel] = useState<HostelResponseDTO | null>(null);
  const role = useSelector((state: any) => state.user.role);

  const {
    register,
    handleSubmit,
    reset,
    control,
    formState: { errors },
  } = useForm<HostelFormData>();

  useEffect(() => {
    fetchHostels();
  }, []);

  useEffect(() => {
    if (formOpen) {
      if (selectedHostel) {
        reset({ ...selectedHostel, pictures: null });
      } else {
        reset({
          name: '',
          capacity: 1,
          pictures: null,
          hostelTimings: '',
          status: 'PENDING',
         
        });
      }
    }
  }, [selectedHostel, formOpen, reset]);

  const fetchHostels = async () => {
    try {
      const response = await getAllHostels();
      setHostels(response.data);
    } catch (error) {
      console.error('Error fetching hostels', error);
    }
  };

  const getImageUrl = (pic: string) => `http://localhost:8080/${pic}`;

  const handleAdd = () => {
    setFormMode('add');
    setSelectedHostel(null);
    setFormOpen(true);
  };

  const handleView = (hostel: HostelResponseDTO) => {
    setFormMode('view');
    setSelectedHostel(hostel);
    setFormOpen(true);
  };

  const handleEdit = (hostel: HostelResponseDTO) => {
    setFormMode('edit');
    setSelectedHostel(hostel);
    setFormOpen(true);
  };

  const handleDelete = async (id: number) => {
    try {
      await deleteHostel(id);
      fetchHostels();
    } catch (error) {
      console.error('Delete failed', error);
    }
  };

  const handleLuxury=async()=>{
    await getHostelbyLuxury();
  }


  const onSubmit = async (data: HostelFormData) => {
    const formData = new FormData();

    formData.append('name', data.name);
    formData.append('capacity', data.capacity.toString());
    formData.append('hostelTimings', data.hostelTimings);
    formData.append('status', data.status);
   

    if (data.pictures) {
      Array.from(data.pictures).forEach((file) => formData.append('pictures', file));
    }

    try {
      if (formMode === 'add') {
        await registeredHostel(formData);
      } else if (formMode === 'edit' && selectedHostel) {
        await editHostel(selectedHostel.id, formData);
      }
      fetchHostels();
      setFormOpen(false);
    } catch (error) {
      console.error('Submit failed', error);
    }
  };

  return (
    <Box sx={{ padding: 4 }}>
      <Typography variant="h4" align="center" gutterBottom>
        Hostel List
      </Typography>

      {role === 'Admin' && (
        <Box display="flex" justifyContent="flex-end" mb={3}>
          <Button variant="contained" onClick={handleAdd}>
            Add Hostel
          </Button>
        </Box>
      )}

      <Grid container spacing={2} justifyContent="center">
        {hostels
          .filter((hostel) => (role === 'Student' ? hostel.status === 'APPROVED' : true))
          .map((hostel) => (
            <Grid item xs={12} sm={6} md={4} key={hostel.id}>
              <Card>
                {hostel.pictures.length > 0 ? (
                  <CardMedia
                    component="img"
                    height="200"
                    image={getImageUrl(hostel.pictures[0])}
                    alt={`Hostel ${hostel.name}`}
                  />
                ) : (
                  <CardMedia
                    component="img"
                    height="200"
                    image="/images/default-hostel.png"
                    alt={`Hostel ${hostel.name}`}
                  />
                )}
                <CardContent>
                  <Typography variant="h5" sx={{ fontWeight: 'bold' }}>
                    {hostel.name}
                  </Typography>
                  <Typography variant="body2">Capacity: {hostel.capacity}</Typography>
                  <Typography variant="body2" color="textSecondary">
                    Timings: {hostel.hostelTimings}
                  </Typography>
                  {role === 'Admin' && (
                    <Typography variant="body2" color="textSecondary">
                      Status: {hostel.status}
                    </Typography>
                  )}
                </CardContent>
                <CardActions>
                  <Button size="small" variant='outlined' onClick={() => handleView(hostel)}>
                    View
                  </Button>
                  {role === 'Admin' && (
                    <>
                      <Button size="small" color="warning" variant='outlined' onClick={() => handleEdit(hostel)}>
                        Edit
                      </Button>
                      {hostel.status !== 'TERMINATED' && (
                        <Button size="small" color="error"  variant='outlined' onClick={() => handleDelete(hostel.id)}>
                          Delete
                        </Button>
                      )}
                      <Button size ="small" color="success" variant='contained' onClick={()=>handleLuxury()}>Luxury</Button>
                    </>
                  )}
                </CardActions>
              </Card>
            </Grid>
          ))}
      </Grid>

      {/* Add/Edit/View Dialog */}
      <Dialog open={formOpen} onClose={() => setFormOpen(false)} fullWidth maxWidth="sm">
        <DialogTitle>{formMode === 'add' ? 'Add Hostel' : formMode === 'edit' ? 'Edit Hostel' : 'View Hostel'}</DialogTitle>
        <DialogContent dividers>
          <Box component="form" id="hostel-form" noValidate sx={{ mt: 1 }}>
            <Grid container spacing={2}>
              <Grid item xs={12}>
                <TextField
                  label="Hostel Name"
                  fullWidth
                  margin="normal"
                  {...register('name', { required: 'Name is required' })}
                  disabled={formMode === 'view'}
                  error={!!errors.name}
                  helperText={errors.name?.message}
                />
              </Grid>
              <Grid item xs={12}>
                <TextField
                  label="Capacity"
                  type="number"
                  fullWidth
                  margin="normal"
                  {...register('capacity', { required: 'Capacity is required', min: 1 })}
                  disabled={formMode === 'view'}
                  error={!!errors.capacity}
                  helperText={errors.capacity?.message}
                />
              </Grid>
              <Grid item xs={12}>
                <TextField
                  label="Hostel Timings"
                  fullWidth
                  margin="normal"
                  {...register('hostelTimings')}
                  disabled={formMode === 'view'}
                />
              </Grid>
              
              <Grid item xs={12}>
                <FormControl fullWidth margin="normal">
                  <InputLabel>Status</InputLabel>
                  <Controller
                    name="status"
                    control={control}
                    defaultValue="PENDING"
                    render={({ field }) => (
                      <Select {...field} label="Status" disabled={formMode === 'view'}>
                        <MenuItem value="PENDING">PENDING</MenuItem>
                        <MenuItem value="APPROVED">APPROVED</MenuItem>
                        <MenuItem value="TERMINATED">TERMINATED</MenuItem>
                      </Select>
                    )}
                  />
                </FormControl>
              </Grid>
              <Grid item xs={12}>
                <Typography variant="subtitle1" sx={{ mt: 1, mb: 0.5 }}>
                  Pictures
                </Typography>
                <input
                  type="file"
                  multiple
                  {...register('pictures')}
                  disabled={formMode === 'view'}
                  accept="image/*"
                />
              </Grid>
            </Grid>
          </Box>
        </DialogContent>

        <DialogActions>
          <Button onClick={() => setFormOpen(false)} color="primary">
            Cancel
          </Button>
          {formMode !== 'view' && (
            <Button onClick={handleSubmit(onSubmit)} color="primary" variant="contained">
              {formMode === 'add' ? 'Add' : 'Save'}
            </Button>
          )}
        </DialogActions>
      </Dialog>
    </Box>
  );
};

export default HostelsCRUD;
