import {
    Box,
    Button,
    Step,
    StepLabel,
    Stepper,
    TextField,
    Typography,
    useMediaQuery,
    useTheme
  } from "@mui/material";
  import { useState } from "react";
  import { FormProvider, useForm, useFormContext } from "react-hook-form";
  import { useNavigate, useLocation } from "react-router-dom";
  import { registeredAdmission } from "../services/admissions";
  import { useSelector } from "react-redux";
  import { RootState } from "../redux/store";
  
  const ApplyAdmission: React.FC = () => {
    const location = useLocation();
    const userId = useSelector((state: RootState) => state.user.id);
    const { hostelId, hostelName } = location.state || {};
    const [activeStep, setActiveStep] = useState(0);
    const [admissionId, setAdmissionId] = useState(0);
    const isMobile = useMediaQuery('(max-width:600px)');
    const theme = useTheme(); // 👈 theme access for dark mode
    const navigate = useNavigate();
  
    const methods = useForm({
      defaultValues: {
        name: '', fatherName: '', motherName: '', nativePlace: '',
        parentNumber: 1, contactNumber:1, emailId: '', occupation: '',
        guardianName: '', hostelId: hostelId, currentAddress: '',
        community: '', dateOfBirth: '', hostelName: hostelName, userId: userId
      }
    });
  
    const handleNext = () => setActiveStep(prev => prev + 1);
    const handlePrevious = () => setActiveStep(prev => prev - 1);
  
    const Step1 = () => {
      const { register } = useFormContext();
      return (
        <Box display="flex" flexDirection="column" gap={2}>
          <TextField label="Name" {...register('name')} />
          <TextField label="Father's Name" {...register('fatherName')} />
          <TextField label="Mother's Name" {...register('motherName')} />
          <TextField label="Native Place" {...register('nativePlace')} />
          <TextField label="Parent Number" {...register('parentNumber')} />
          <TextField label="Contact Number" {...register('contactNumber')} />
          <TextField label="Email ID" {...register('emailId')} />
          <TextField label="Occupation" {...register('occupation')} />
          <TextField label="Guardian Name" {...register('guardianName')} />
          <TextField
            disabled
            label="Hostel Name"
            helperText="Not editable, You are applying for this hostel"
            {...register('hostelName')}
          />
          <input type="hidden" {...register('hostelId')} />
          <TextField label="Current Address" {...register('currentAddress')} />
          <TextField label="Community" {...register('community')} />
          <TextField label="Date Of Birth" {...register('dateOfBirth')} />
          <input type="hidden" {...register('userId')} />
        </Box>
      );
    };
  
    const Step2 = ({ data }: { data: any }) => (
      <Box
        display="flex"
        flexDirection="column"
        gap={1.5}
        sx={{
          p: 2,
          borderRadius: 2,
          backgroundColor: theme.palette.mode === 'dark'
            ? theme.palette.background.paper
            : '#f9f9f9'
        }}
      >
        <Typography variant="h6" gutterBottom>Review Your Details</Typography>
        {[
          ['Name', data.name],
          ["Father's Name", data.fatherName],
          ["Mother's Name", data.motherName],
          ['Native Place', data.nativePlace],
          ['Parent Number', data.parentNumber],
          ['Contact Number', data.contactNumber],
          ['Email ID', data.emailId],
          ['Occupation', data.occupation],
          ['Guardian Name', data.guardianName],
          ['Hostel Name', data.hostelName],
          ['Current Address', data.currentAddress],
          ['Community', data.community],
          ['Date of Birth', data.dateOfBirth],
        ].map(([label, value]) => (
          <Box key={label} display="flex" justifyContent="space-between">
            <Typography fontWeight={500}>{label}:</Typography>
            <Typography>{value}</Typography>
          </Box>
        ))}
      </Box>
    );
  
    const Step3 = () => (
      <Box textAlign="center" mt={5}>
        <Typography variant="h4" color="success.main" gutterBottom>
          🎉 Admission Submitted Successfully!
        </Typography>
        <Typography variant="h6" color="text.secondary">
          Your Admission ID: <strong>{admissionId}</strong>
        </Typography>
      </Box>
    );
  
    const handleClose = () => navigate('/hostels');
  
    const onSubmit = async (data: any) => {
      const response = await registeredAdmission(data);
      setAdmissionId(response.data.id);
      setActiveStep(activeStep + 1);
    };
  
    return (
      <FormProvider {...methods}>
        <Box
          sx={{
            maxWidth: 600,
            m: 'auto',
            p: 2,
            backgroundColor: theme.palette.background.default,
            borderRadius: 2
          }}
        >
          <Box display="flex" justifyContent="center">
            <Typography variant="h4" color="success">Application Form</Typography>
          </Box>
          <Box mt={2}>
            <Stepper
              activeStep={activeStep}
              orientation={isMobile ? 'vertical' : 'horizontal'}
              sx={{ backgroundColor: 'transparent' }}
            >
              <Step><StepLabel>Fill the Details</StepLabel></Step>
              <Step><StepLabel>Review the Details</StepLabel></Step>
              <Step><StepLabel>Confirm the Details</StepLabel></Step>
            </Stepper>
          </Box>
  
          <Box mt={3}>
            {activeStep === 0 && <Step1 />}
            {activeStep === 1 && <Step2 data={methods.getValues()} />}
            {activeStep === 2 && <Step3 />}
          </Box>
  
          <Box mt={3} display="flex" justifyContent="space-between">
            {activeStep === 1 && (
              <Button variant="contained" color="info" onClick={handlePrevious}>
                Previous
              </Button>
            )}
            <Box ml="auto">
              <Button
                variant="contained"
                color={activeStep === 1 || activeStep === 2 ? 'success' : 'primary'}
                onClick={
                  activeStep === 1
                    ? methods.handleSubmit(onSubmit)
                    : activeStep === 2
                      ? handleClose
                      : handleNext
                }
              >
                {['Next', 'Submit', 'Close'][activeStep]}
              </Button>
            </Box>
          </Box>
        </Box>
      </FormProvider>
    );
  };
  
  export default ApplyAdmission;
  