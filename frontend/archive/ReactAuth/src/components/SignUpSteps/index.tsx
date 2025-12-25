import { FC } from 'react';
import { Typography, Stack, Stepper, Step, StepLabel } from '@mui/material';

import { useTypedSelector } from 'lib/hooks';
import { SignupStepConnector } from 'components/SignupStepConnector';
import SignupStepItem from 'components/SignupStepItem';

interface ISteps {
  user: string[];
  legal: string[];
}

const steps: ISteps = {
  user: ['Данные для входа', 'Данные пользователя', 'Подтвержение'],
  legal: ['Данные компании', 'Данные представителя компании', 'Данные для входа', 'Подтвержение'],
};

const SignUpSteps: FC = () => {
  const { step, authType } = useTypedSelector((s) => s.auth);

  return (
    <Stack spacing={5}>
      <Stepper alternativeLabel activeStep={step} connector={<SignupStepConnector />}>
        {steps[authType].map((label) => (
          <Step key={label}>
            <StepLabel StepIconComponent={SignupStepItem}>
              <Typography fontSize={12}>{label}</Typography>
            </StepLabel>
          </Step>
        ))}
      </Stepper>
    </Stack>
  );
};

export default SignUpSteps;
