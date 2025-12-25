import Box from '@mui/material/Box';
import Step from '@mui/material/Step';
import StepLabel from '@mui/material/StepLabel';
import Stepper from '@mui/material/Stepper';
import { useState, type ReactNode } from 'react';
import styles from './FormBlock.module.scss';
import { Step1 } from './components/Step1/Step1';
import { Step2 } from './components/Step2/Step2';

const steps = ['Расчёт', 'Оформление'];

export const FormBlock = () => {
  const [activeStep, setActiveStep] = useState(0);

  const handleNext = () => {
    if (activeStep < steps.length - 1) {
      setActiveStep((prevActiveStep) => prevActiveStep + 1);
    }
  };

  const handleBack = () => {
    setActiveStep((prevActiveStep) => prevActiveStep - 1);
  };

  return (
    <div className={styles.formBlock}>
      <Box sx={{ width: '100%' }}>
        <Stepper sx={{ width: '280px' }} activeStep={activeStep}>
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

        <Box className={styles.stepsContainer}>
          {activeStep === 0 && <Step1 moveForward={handleNext} />}
          {activeStep === 1 && <Step2 moveBackward={handleBack} />}
        </Box>
      </Box>
    </div>
  );
};
