import React from "react";
import { useForm } from "react-hook-form";
import { authenticateUser } from "../services/userService";
import { useDispatch } from "react-redux";
import { setRole, setUserDetails } from "../redux/userSlice";
import {
  Container,
  TextField,
  Button,
  Typography,
  Box,
  useTheme,
  useMediaQuery,
} from "@mui/material";
import { useNavigate } from "react-router-dom";

type FormData = {
  userName: string;
  password: string;
};

const SignIn: React.FC = () => {
  const dispatch = useDispatch();
  const navigate = useNavigate();
  const theme = useTheme();
  const isMobile = useMediaQuery(theme.breakpoints.down("sm"));

  const {
    register,
    handleSubmit,
    formState: { errors },
  } = useForm<FormData>();

  const onSubmit = async (data: FormData) => {
    try {
      const signInResponse: any = await authenticateUser(data);
      if (!signInResponse.data.userName) {
        alert("Sign in failed. Check console for details.");
      } else {
        console.log("Sign in Response:", signInResponse);
        dispatch(setUserDetails(signInResponse.data));
        navigate("/hostels");
      }
    } catch (err) {
      alert("Sign in failed. Check console for details.");
      console.error("Sign in error:", err);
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
          display: "flex",
          flexDirection: "column",
          gap: 3,
        }}
      >
        <Typography
          variant={isMobile ? "h5" : "h4"}
          textAlign="center"
          gutterBottom
        >
          Sign In
        </Typography>

        <form onSubmit={handleSubmit(onSubmit)} noValidate>
          <TextField
            fullWidth
            label="Username"
            variant="outlined"
            {...register("userName", { required: true })}
            error={!!errors.userName}
            helperText={errors.userName ? "Username is required" : ""}
            margin="normal"
            sx={{ input: { color: theme.palette.text.primary } }}
          />

          <TextField
            fullWidth
            label="Password"
            type="password"
            variant="outlined"
            {...register("password", { required: true })}
            error={!!errors.password}
            helperText={errors.password ? "Password is required" : ""}
            margin="normal"
            sx={{ input: { color: theme.palette.text.primary } }}
          />

          <Button
            fullWidth
            type="submit"
            variant="contained"
            color="primary"
            sx={{ mt: 3 }}
          >
            Submit
          </Button>
        </form>
      </Box>
    </Container>
  );
};

export default SignIn;
