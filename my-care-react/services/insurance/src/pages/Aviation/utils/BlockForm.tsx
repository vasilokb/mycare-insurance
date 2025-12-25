import { FC, ReactNode, useState } from 'react';
import { Box, Step, StepLabel, Stepper } from '@mui/material';
import { useFormContext } from 'react-hook-form';

const steps = ['шаг 1', 'шаг 2', 'шаг 3'];
type Props = {
  Step1: FC<{ moveForward: () => void }>;
  Step2: FC<{ moveBackward: () => void; moveForward: () => void }>;
  Step3: FC<{ moveBackward: () => void }>;
  fields: string[];
};
export const BlockFormAviation = ({ Step1, Step2, Step3, fields }: Props) => {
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
      <Stepper sx={{ width: '280px' }} activeStep={activeStep} className="steper-aviation">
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
        {activeStep === 0 && <Step1 moveForward={handleNext} />}
        {activeStep === 1 && <Step2 moveBackward={handleBack} moveForward={handleNext} />}
        {activeStep === 2 && <Step3 moveBackward={handleBack} />}
      </Box>
    </>
  );
};
