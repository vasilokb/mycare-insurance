import { useState, ReactNode, FC } from 'react';
import Box from '@mui/material/Box';
import Stepper from '@mui/material/Stepper';
import Step from '@mui/material/Step';
import StepLabel from '@mui/material/StepLabel';
import styles from './FormBlock.module.scss';

const steps = ['Расчёт', 'Оформление'];

interface StepOneProps {
  moveForward: () => void;
}
interface StepTwoProps {
  moveBackward: () => void;
}
type Props = {
  StepOne: FC<StepOneProps>;
  StepTwo: FC<StepTwoProps>;
};

export const FormBlock = ({ StepOne, StepTwo }: Props) => {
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
          {activeStep === 0 && <StepOne moveForward={handleNext} />}
          {activeStep === 1 && <StepTwo moveBackward={handleBack} />}
        </Box>
      </Box>
    </div>
  );
};
