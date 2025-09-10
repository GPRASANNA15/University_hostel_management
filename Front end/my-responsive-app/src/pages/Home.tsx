import React from 'react';
import { Container, Typography, Box } from '@mui/material';

const Home: React.FC = () => {
  return (
    <Container maxWidth="md">
      <Box sx={{ pt: 6, pb: 4 }}>
        <Typography variant="h3" gutterBottom>
          Welcome to the Hostel Management System
        </Typography>
        <Typography variant="body1">
          Use the navigation bar above to manage hostels, rooms, admissions, fees, and more.
        </Typography>
      </Box>
    </Container>
  );
};

export default Home;
