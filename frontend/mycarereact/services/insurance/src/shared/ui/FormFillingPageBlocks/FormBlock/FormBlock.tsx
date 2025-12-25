import Box from '@mui/material/Box';
import Stepper from '@mui/material/Stepper';
import Step from '@mui/material/Step';
import StepLabel from '@mui/material/StepLabel';
import { type FC, useState, type ReactNode } from 'react';
import styles from './FormBlock.module.scss';
import { useFormContext } from 'react-hook-form';

const steps = ['Расчёт', 'Оформление'];

type Props = {
  Calculation: FC<{ moveForward: () => void }>;
  Application: FC<{
    moveBackward: () => void;
  }>;
  fields: string[];
};

export const FormBlock = ({ Calculation, Application, fields }: Props) => {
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
          {activeStep === 0 && <Calculation moveForward={handleNext} />}
          {activeStep === 1 && <Application moveBackward={handleBack} />}
        </Box>
      </Box>
    </div>
  );
};
