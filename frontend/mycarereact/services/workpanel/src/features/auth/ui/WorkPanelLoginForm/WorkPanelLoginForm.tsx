import { IForm } from '../../../../types/types';
import { Box, Button, Container, Typography } from '@mui/material';
import EmailForm from '../../../../shared/ui/EmailForm/EmailForm';
import PasswordForm from '../../../../shared/ui/PasswordForm/PasswordForm';
import { UseFormRegister, FieldErrors } from 'react-hook-form';
import loginBackground from '../WorkPanelLoginForm/assets/login_background.png';
import logo from '../WorkPanelLoginForm/assets/logo_insurance.png';

type WorkPanelLoginFormProps = {
  register: UseFormRegister<IForm>;
  errors: FieldErrors<IForm>;
  onSubmit: React.FormEventHandler<HTMLFormElement>;
  isLoading: boolean;
  isValid: boolean;
};

export const WorkPanelLoginForm = ({
  register,
  errors,
  onSubmit,
  isLoading,
  isValid,
}: WorkPanelLoginFormProps) => (
  <Container
    maxWidth={false}
    disableGutters
    sx={{
      display: 'flex',
      justifyContent: 'center',
      flexDirection: 'column',
      alignItems: 'center',
      width: '100vw',
      minHeight: '100vh',
      margin: 0,
      padding: 0,
      backgroundImage: `url(${loginBackground})`,
      backgroundSize: 'cover',
      backgroundPosition: 'center',
      backgroundRepeat: 'no-repeat',
      position: 'fixed',
    }}
  >
    <Box sx={{ mb: 1 }}>
      <img
        src={logo}
        alt='Логотип приложения'
        style={{
          width: '120px',
          height: 'auto',
          maxWidth: '100%',
          display: 'block',
          margin: '20px auto',
        }}
      />
    </Box>
    <Box
      component='form'
      onSubmit={onSubmit}
      sx={{
        width: 540,
        height: 480,
        bgcolor: 'white',
        border: '1px solid #dddddd',
        borderRadius: '15px',
        p: 4,
        boxSizing: 'border-box',
        display: 'flex',
        flexDirection: 'column',
        padding: '20px 60px',
      }}
    >
      <Typography variant='h5_host' mb={2} sx={{ textAlign: 'center' }}>
        Авторизация
      </Typography>
      <EmailForm register={register} errors={errors} />
      <PasswordForm register={register} errors={errors} />
      <Box sx={{ width: '100%', height: '55px' }}>
        <Button
          variant='contained'
          size='large'
          sx={{ width: '100%', height: '55px' }}
          type='submit'
          disabled={!isValid || isLoading}
        >
          Войти
        </Button>
      </Box>
      <Button
        variant='text'
        size='large'
        sx={{
          width: '100%',
          height: '55px',
          color: '#9c27b0',
          textTransform: 'none',
          fontWeight: 500,
          '&:hover': {
            backgroundColor: 'transparent',
            textDecoration: 'underline',
          },
        }}
        type='button'
        disableRipple
      >
        Забыли пароль?
      </Button>
    </Box>
  </Container>
);
