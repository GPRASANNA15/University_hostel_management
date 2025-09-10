import React, { useEffect, useState } from 'react';
import {
  getAllHostels,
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
} from '@mui/material';
import { useSelector } from 'react-redux';
import { useNavigate } from 'react-router-dom';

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

const HostelsList: React.FC = () => {
  const [hostels, setHostels] = useState<HostelResponseDTO[]>([]);
 const role = useSelector((state: any) => state.user.role);
const navigate=useNavigate();


  useEffect(() => {
    fetchHostels();
  }, []);

  const fetchHostels = async () => {
    try {
      const response = await getAllHostels();
      setHostels(response.data);
    } catch (error) {
      console.error('Error fetching hostels', error);
    }
  };

  const getImageUrl = (pic: string) => `http://localhost:8080/${pic}`;

  const handleApply = (hostel: HostelResponseDTO) => {
   navigate('/hostels/apply',{
    state:{
      hostelId:hostel.id,
      hostelName:hostel.name,
    }
   })
  };

  return (
    <Box sx={{ padding: 4 }}>
      <Typography variant="h4" align="center" gutterBottom>
        Hostel List
      </Typography>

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
                  {role!=='Warden'&&(
                  <Button size="small" variant='contained' color='success' onClick={() => handleApply(hostel)}>
                    Apply
                  </Button>)}
                </CardActions>
              </Card>
            </Grid>
          ))}
      </Grid>
    </Box>
  );
};

export default HostelsList;
