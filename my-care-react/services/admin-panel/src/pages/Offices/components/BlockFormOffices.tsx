import { Box, Step, StepLabel, Stepper } from '@mui/material';
import { FC, ReactNode, useState } from 'react';
import { useFormContext } from 'react-hook-form';
const steps = ['Основная информация', 'Адрес и местоположение', 'График работы'];
type Props = {
  StepOne: FC<{ moveForward: () => void }>;
  StepTwo: FC<{ moveBackward: () => void; moveForward: () => void }>;
  StepThree: FC<{ moveBackward: () => void; metod: string; id: string }>;
  fields: string[];
  metod: string;
  id: string;
};

export const BlockFormOffices = ({ StepOne, StepTwo, StepThree, fields, metod, id }: Props) => {
  const [activeStep, setActiveStep] = useState(0);
  const { trigger } = useFormContext();
  const handleNext = async () => {
    if (activeStep < steps.length - 1) {
      const isValidated = await trigger(fields);
      if (isValidated) {
        setActiveStep((prevActiveStep) => prevActiveStep + 1);
      }
    }
  };

  const handleBack = () => {
    setActiveStep((prevActiveStep) => prevActiveStep - 1);
  };
  return (
    <>
      <Stepper activeStep={activeStep} sx={{ marginTop: '25px' }}>
        {steps.map((label) => {
          const stepProps: { completed?: boolean } = {};
          const labelProps: {
            optional?: ReactNode;
          } = {};
          return (
            <Step key={label} {...stepProps}>
              <StepLabel {...labelProps}>{label}</StepLabel>
            </Step>
          );
        })}
      </Stepper>
      <Box>
        {activeStep === 0 && <StepOne moveForward={handleNext} />}
        {activeStep === 1 && <StepTwo moveBackward={handleBack} moveForward={handleNext} />}
        {activeStep === 2 && <StepThree moveBackward={handleBack} metod={metod} id={id} />}
      </Box>
    </>
  );
};
