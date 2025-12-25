import { FC, useMemo } from 'react';
import { Typography } from '@mui/material';

import {
  AuthTypeToggle,
  PageContainer,
  Paper,
  SignupCompanyForm,
  SignupConfirmationForm,
  SignupCredentialsForm,
  SignUpSteps,
  SignUpTypeToggle,
  SignupUserForm,
} from 'components';
import { useTypedSelector } from 'lib/hooks';

const Auth: FC = () => {
  const { step, authType } = useTypedSelector((s) => s.auth);

  const steps = useMemo(() => {
    const baseSteps = [
      <SignupCredentialsForm key='sinupcredentialformel' />,
      <SignupUserForm key='sinupuserformel' />,
      <SignupConfirmationForm key='sinupconfirmationformel' />,
    ];
    if (authType === 'legal') {
      return [<SignupCompanyForm key='sinupcompanyformel' />, ...baseSteps];
    }
    return baseSteps;
  }, [authType]);

  return (
    <PageContainer>
      <Typography textAlign='center' variant='h5' color='primary.main'>
        Регистрация нового пользователя
      </Typography>
      <AuthTypeToggle />
      <SignUpSteps />
      <Paper fixedWidth>
        <SignUpTypeToggle />
        {steps.map((Element, inx) => (step === inx ? Element : null))}
      </Paper>
    </PageContainer>
  );
};

export default Auth;
