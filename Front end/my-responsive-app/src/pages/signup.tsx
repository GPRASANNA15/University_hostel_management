import React from 'react';
import { useForm } from 'react-hook-form';
import { registerUser } from '../services/userService';
import { useNavigate } from 'react-router-dom';
import PasswordChecklist from 'react-password-checklist';
import {
  Container,
  TextField,
  Button,
  Typography,
  Box,
  Select,
  MenuItem,
  InputLabel,
  FormControl,
  FormHelperText,
  useTheme,
  useMediaQuery,
} from '@mui/material';

type FormData = {
  userName: string;
  emailId: string;
  password: string;
  role: string;
  confirmPassword: string;
};

const SignUp: React.FC = () => {
  const {
    register,
    handleSubmit,
    formState: { errors },
    watch,
  } = useForm<FormData>();

  const password = watch('password') || '';
  const confirmPassword = watch('confirmPassword');
  const theme = useTheme();
  const isMobile = useMediaQuery(theme.breakpoints.down('sm'));
  const navigate = useNavigate();

  const onSubmit = async (data: FormData) => {
    const { confirmPassword, ...submitData } = data;
    try {
      await registerUser(submitData);
      alert('Sign up successful!');
      navigate('/signin');
    } catch (err) {
      console.error('Sign up error:', err);
      alert('Failed to sign up. Check console for details.');
    }
  };

  return (
    <Container maxWidth="sm">
      <Box
        sx={{
          mt: 8,
          p: isMobile ? 3 : 4,
          boxShadow: 3,
          borderRadius: 2,
          backgroundColor: theme.palette.background.paper,
          color: theme.palette.text.primary,
          display: 'flex',
          flexDirection: 'column',
          gap: 3,
        }}
      >
        <Typography variant={isMobile ? 'h5' : 'h4'} textAlign="center" gutterBottom>
          Sign Up
        </Typography>

        <form onSubmit={handleSubmit(onSubmit)} noValidate>
          <TextField
            fullWidth
            label="Username"
            variant="outlined"
            {...register('userName', { required: true })}
            error={!!errors.userName}
            helperText={errors.userName ? 'Username is required' : ''}
            margin="normal"
          />

          <TextField
            fullWidth
            label="Email"
            type="email"
            variant="outlined"
            {...register('emailId', { required: true })}
            error={!!errors.emailId}
            helperText={errors.emailId ? 'Email is required' : ''}
            margin="normal"
          />

          <TextField
            fullWidth
            label="Password"
            type="password"
            variant="outlined"
            {...register('password', { required: true })}
            error={!!errors.password}
            helperText={errors.password ? 'Password is required' : ''}
            margin="normal"
          />

          <PasswordChecklist
            rules={['minLength', 'specialChar', 'number', 'capital', 'lowercase', 'match']}
            minLength={8}
            value={password}
            valueAgain={confirmPassword}
            messages={{
              minLength: 'At least 8 characters',
              specialChar: 'At least 1 special character',
              number: 'At least 1 number',
              capital: 'At least 1 uppercase letter',
              lowercase: 'At least 1 lowercase letter',
              match: 'Passwords match',
            }}
          />

          <TextField
            fullWidth
            label="Confirm Password"
            type="password"
            variant="outlined"
            {...register('confirmPassword', {
              required: true,
              validate: (value: string) => value === password || 'Passwords do not match',
            })}
            error={!!errors.confirmPassword}
            helperText={
              errors.confirmPassword ? errors.confirmPassword.message || 'Confirm password is required' : ''
            }
            margin="normal"
          />

          <FormControl
            fullWidth
            variant="outlined"
            error={!!errors.role}
            margin="normal"
          >
            <InputLabel id="role-label">Role</InputLabel>
            <Select
              labelId="role-label"
              label="Role"
              defaultValue=""
              {...register('role', { required: true })}
            >
              <MenuItem value="">
                <em>Select role</em>
              </MenuItem>
              <MenuItem value="Student">Student</MenuItem>
              <MenuItem value="Admin">Admin</MenuItem>
              <MenuItem value="Warden">Warden</MenuItem>
              <MenuItem value="Parent">Parent</MenuItem>
            </Select>
            <FormHelperText>
              {errors.role ? 'Role is required' : ''}
            </FormHelperText>
          </FormControl>

          <Button
            type="submit"
            variant="contained"
            color="primary"
            fullWidth
            sx={{ mt: 2 }}
          >
            Register
          </Button>
        </form>
      </Box>
    </Container>
  );
};

export default SignUp;
