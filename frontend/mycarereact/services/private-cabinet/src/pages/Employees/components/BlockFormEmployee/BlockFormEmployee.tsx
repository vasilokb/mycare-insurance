import { Box, Step, StepLabel, Stepper } from '@mui/material';
import { FC, ReactNode, useState } from 'react';
import { useFormContext } from 'react-hook-form';

interface Props {
  StepOne: FC<{ moveForward: () => void }>;
  StepTwo: FC<{ moveBackward: () => void; moveForward: () => void; method: string }>;
  fieldsStepOne: string[];
  fieldsStepTwo: string[];
  method: string;
}

const STEPS: string[] = ['Персональные данные', 'Данные для входа'];

export const BlockFormEmployee = ({
  StepOne,
  StepTwo,
  fieldsStepOne,
  fieldsStepTwo,
  method,
}: Props) => {
  const [activeStep, setActiveStep] = useState(0);
  const { trigger } = useFormContext();

  const handleNext = async () => {
    let isValidated = false;
    if (activeStep === 0) {
      isValidated = await trigger(fieldsStepOne);
    } else if (activeStep === 1) {
      isValidated = await trigger(fieldsStepTwo);
    }

    if (isValidated) {
      setActiveStep((prevActiveStep) => prevActiveStep + 1);
    }
  };

  const handleBack = () => {
    setActiveStep((prevActiveStep) => prevActiveStep - 1);
  };

  const renderStepContent = (step: number) => {
    switch (step) {
      case 0:
        return <StepOne moveForward={handleNext} />;
      case 1:
        return <StepTwo moveBackward={handleBack} moveForward={handleNext} method={method} />;
      default:
        return null;
    }
  };

  return (
    <>
      <Stepper
        activeStep={activeStep}
        sx={{ marginTop: '25px', position: 'relative', minWidth: '700px', alignSelf: 'center' }}
      >
        {STEPS.map((label) => {
          const stepProps: { completed?: boolean } = {};
          const labelProps: { optional?: ReactNode } = {};
          return (
            <Step key={label} {...stepProps}>
              <StepLabel {...labelProps}>{label}</StepLabel>
            </Step>
          );
        })}
      </Stepper>
      <Box>{renderStepContent(activeStep)}</Box>
    </>
  );
};
