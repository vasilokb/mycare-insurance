import { zodResolver } from '@hookform/resolvers/zod';
import { Box, createTheme, ThemeProvider } from '@mui/material';
import { FormProvider, useForm } from 'react-hook-form';
import '../index.scss';
import { BlockFormAviation } from '../utils/BlockForm';
import { AviationScheme } from '../validator/AviationSchema';
import { InfoBlockAviation } from './InfoBlockAviation';
import { StepOneAviation } from './StepOneAviation/StepOneAviation';
import { StepThreeAviation } from './StepThreeAviation/StepThreeAviation';
import { StepTwoAviation } from './StepTwoAviation/StepTwoAviation';

export const AviationForm = () => {
  const methods = useForm({
    defaultValues: {
      crewCount: 0,
      passengersCount: 0,
      paymentFrequency: '1',
    },
    resolver: zodResolver(AviationScheme),
    mode: 'all',
  });

  const Submit = () => {
    // TODO когда будет готов эндпоинт, доделать рест
  };
  const theme = createTheme({
    palette: {
      primary: {
        main: 'rgb(141, 46, 153)',
      },
      secondary: {
        main: 'rgb(141, 46, 153)',
      },
      background: {
        default: '#f5f5f5',
      },
    },
    typography: {
      fontFamily: 'Open Sans, sans-seri',
      h1: {
        fontFamily: 'Open Sans, sans-seri',
        fontWeight: 700,
      },
      body2: {
        fontFamily: 'Open Sans, sans-seri',
        fontSize: '14px',
        fontWeight: 400,
        marginTop: '5px',
      },
    },
  });

  return (
    <ThemeProvider theme={theme}>
      <FormProvider {...methods}>
        <Box onSubmit={methods.handleSubmit(Submit)} className="form-aviation" component="form">
          <BlockFormAviation
            Step1={StepOneAviation}
            Step2={StepTwoAviation}
            Step3={StepThreeAviation}
            fields={[
              'aircraftType',
              'pilotQualification',
              'flightPurpose',
              'sumInsured',
              'crewCount',
              'amountOneCrew',
              'passengersCount',
              'amountOnePass',
              'startDate',
              'endDate',
              'paymentFrequency',
              'policyStartDate',
              'policyDate.endDate',
              'policyDate.startDate',
            ]}
          />
          <InfoBlockAviation />
        </Box>
      </FormProvider>
    </ThemeProvider>
  );
};
