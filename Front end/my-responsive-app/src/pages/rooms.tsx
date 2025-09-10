import React, { useEffect, useState } from 'react';
import {
  getAllRooms,
  registerRoom,
  updateRoom,
  deleteRoom,
} from '../services/roomService.ts';
import { useSelector } from 'react-redux';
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
  useMediaQuery,
  useTheme,
} from '@mui/material';
import { useForm } from 'react-hook-form';
import { RootState } from '../redux/store.ts';

type Room = {
  number: number;
  type: string;
  totalOccupancy: number;
  status: string;
  currentOccupancy: number;
  hostelId: number;
  pictures: string[] | string;
  luxuryItem:string;
};

type RoomForm = {
  type: string;
  totalOccupancy: number;
  currentOccupancy: number;
  status: string;
  hostelId: number;
  pictures: string[] | string;
  luxuryItem:string;
};

const Rooms: React.FC = () => {
  const [rooms, setRooms] = useState<Room[]>([]);
  const [open, setOpen] = useState(false);
  const [mode, setMode] = useState<'add' | 'edit' | 'view'>('add');
  const [selectedRoom, setSelectedRoom] = useState<Room | null>(null);
  const theme = useTheme();
  const isMobile = useMediaQuery(theme.breakpoints.down('sm'));
  const role = useSelector((state: RootState) => state.user.role);

  const {
    register,
    handleSubmit,
    reset,
    formState: { errors },
  } = useForm<RoomForm>();

  useEffect(() => {
    fetchRooms();
  }, []);

  const fetchRooms = async () => {
    try {
      if (role !== 'Student') {
        const response = await getAllRooms();
        setRooms(response.data);
      }
    } catch (error) {
      console.error('Error fetching rooms:', error);
    }
  };

  const openForm = (mode: 'add' | 'edit' | 'view', room?: Room) => {
    setMode(mode);
    setSelectedRoom(room || null);
    if (room) {
      reset({
        hostelId: room.hostelId,
        type: room.type,
        totalOccupancy: room.totalOccupancy,
        currentOccupancy: room.currentOccupancy,
        status: room.status,
        pictures: room.pictures,
        luxuryItem:room.luxuryItem,
      });
    } else {
      reset({
        hostelId: 1,
        type: '',
        totalOccupancy: 1,
        currentOccupancy: 1,
        pictures: [','],
        status: 'PENDING',
        luxuryItem:''
      });
    }
    setOpen(true);
  };

  const handleDelete = async (number: number) => {
    if (window.confirm('Are you sure you want to delete this room?')) {
      try {
        await deleteRoom(number);
        fetchRooms();
      } catch (error) {
        console.error('Error deleting room:', error);
      }
    }
  };

  const onSubmit = async (data: RoomForm) => {
    const formattedData = {
      ...data,
      pictures:
        typeof data.pictures === 'string'
          ? data.pictures.split(',').map((p) => p.trim())
          : data.pictures,
    };
    try {
      if (mode === 'add') {
        await registerRoom(formattedData);
      } else if (mode === 'edit' && selectedRoom) {
        await updateRoom(selectedRoom.number, formattedData);
      }
      fetchRooms();
      setOpen(false);
    } catch (error) {
      console.error('Error saving room:', error);
    }
  };

  return (
    <Box p={isMobile ? 2 : 4}>
      <Typography variant={isMobile ? 'h5' : 'h4'} align="center" gutterBottom>
        Room Management
      </Typography>

      {(role === 'Warden' || role === 'Admin') && (
        <Box display="flex" justifyContent="flex-end" mb={2}>
          <Button variant="contained" color="primary" onClick={() => openForm('add')}>
            Add Room
          </Button>
        </Box>
      )}

      {role !== 'Student' && (
        <TableContainer
          component={Paper}
          sx={{
            overflowX: 'auto',
            backgroundColor: theme.palette.background.paper,
          }}
        >
          <Table>
            <TableHead>
              <TableRow
                sx={{
                  backgroundColor: theme.palette.background.default,
                  borderBottom: `1px solid ${theme.palette.divider}`,
                }}
              >
                <TableCell>Room Number</TableCell>
                <TableCell>Type</TableCell>
                <TableCell>Hostel ID</TableCell>
                <TableCell>Total</TableCell>
                <TableCell>Occupied</TableCell>
                <TableCell>Status</TableCell>
                <TableCell>Actions</TableCell>
              </TableRow>
            </TableHead>
            <TableBody>
              {rooms.map((room) => (
                <TableRow key={room.number}>
                  <TableCell>{room.number}</TableCell>
                  <TableCell>{room.type}</TableCell>
                  <TableCell>{room.hostelId}</TableCell>
                  <TableCell>{room.totalOccupancy}</TableCell>
                  <TableCell>{room.currentOccupancy}</TableCell>
                  <TableCell>
                    <Typography
                      variant="body2"
                      sx={{
                        color:
                          room.status === 'AVAILABLE'
                            ? theme.palette.success.main
                            : room.status === 'FULL'
                            ? theme.palette.warning.main
                            : room.status === 'TERMINATED'
                            ? theme.palette.error.main
                            : theme.palette.text.secondary,
                      }}
                    >
                      {room.status}
                    </Typography>
                  </TableCell>
                  <TableCell>
                    <Box display="flex" flexDirection={isMobile ? 'column' : 'row'} gap={1}>
                      <Button size="small" onClick={() => openForm('view', room)}>
                        View
                      </Button>
                      {role !== 'Student' && (
                        <Button size="small" onClick={() => openForm('edit', room)}>
                          Edit
                        </Button>
                      )}
                      {room.status !== 'TERMINATED' && role !== 'Student' && (
                        <Button
                          size="small"
                          color="error"
                          onClick={() => handleDelete(room.number)}
                        >
                          Delete
                        </Button>
                      )}
                    </Box>
                  </TableCell>
                </TableRow>
              ))}
            </TableBody>
          </Table>
        </TableContainer>
      )}

      {/* Dialog for Add/Edit/View */}
      <Dialog open={open} onClose={() => setOpen(false)} fullWidth maxWidth="sm">
        <DialogTitle>
          {mode === 'add' ? 'Add Room' : mode === 'edit' ? 'Edit Room' : 'Room Details'}
        </DialogTitle>
        <DialogContent sx={{ backgroundColor: theme.palette.background.paper }}>
          <Box component="form" onSubmit={handleSubmit(onSubmit)} mt={2}>
            <Grid container spacing={2}>
              <Grid item xs={12}>
                <TextField
                  label="Hostel ID"
                  fullWidth
                  disabled={mode === 'view'}
                  {...register('hostelId', { required: 'Hostel ID is required' })}
                  error={!!errors.hostelId}
                  helperText={errors.hostelId?.message}
                />
              </Grid>
              <Grid item xs={12}>
                <TextField
                  label="Room Type"
                  fullWidth
                  disabled={mode === 'view'}
                  {...register('type', { required: 'Room type is required' })}
                  error={!!errors.type}
                  helperText={errors.type?.message}
                />
              </Grid>
              <Grid item xs={12}>
                <TextField
                  label="Total Occupancy"
                  type="number"
                  fullWidth
                  disabled={mode === 'view'}
                  {...register('totalOccupancy', {
                    required: 'Total occupancy is required',
                    min: { value: 1, message: 'Minimum is 1' },
                  })}
                  error={!!errors.totalOccupancy}
                  helperText={errors.totalOccupancy?.message}
                />
              </Grid>
              <Grid item xs={12}>
                <TextField
                  label="Luxury Item"
                  type="String"
                  fullWidth
                  disabled={mode === 'view'}
                  {...register('luxuryItem', {
                    required: 'Luxury Item is required',
                  })}
                  error={!!errors.luxuryItem}
                  helperText={errors.luxuryItem?.message}
                />
              </Grid>
              <Grid item xs={12}>
                <TextField
                  label="Current Occupancy"
                  type="number"
                  fullWidth
                  disabled={mode === 'view'}
                  {...register('currentOccupancy')}
                  error={!!errors.currentOccupancy}
                  helperText={errors.currentOccupancy?.message}
                />
              </Grid>

              {(role === 'Warden' || role === 'Admin') && (
                <Grid item xs={12}>
                  <FormControl fullWidth>
                    <InputLabel sx={{ color: theme.palette.text.primary }}>Status</InputLabel>
                    <Select
                      defaultValue={selectedRoom?.status || 'PENDING'}
                      disabled={mode === 'view'}
                      {...register('status', { required: 'Status is required' })}
                      sx={{
                        color: theme.palette.text.primary,
                        '.MuiSvgIcon-root': { color: theme.palette.text.primary },
                      }}
                    >
                      <MenuItem value="PENDING">PENDING</MenuItem>
                      <MenuItem value="AVAILABLE">AVAILABLE</MenuItem>
                      <MenuItem value="FULL">FULL</MenuItem>
                      <MenuItem value="TERMINATED">TERMINATED</MenuItem>
                    </Select>
                  </FormControl>
                </Grid>
              )}
            </Grid>

            <DialogActions sx={{ mt: 3 }}>
              {mode !== 'view' && (
                <Button type="submit" variant="contained">
                  Submit
                </Button>
              )}
              <Button onClick={() => setOpen(false)}>Close</Button>
            </DialogActions>
          </Box>
        </DialogContent>
      </Dialog>
    </Box>
  );
};

export default Rooms;
