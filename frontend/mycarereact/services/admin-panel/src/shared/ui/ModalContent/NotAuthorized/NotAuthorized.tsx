import { Box, Button, IconButton, Typography } from '@mui/material';
import CloseIcon from '@mui/icons-material/Close';
import { Link } from 'react-router-dom';
import { authRoutes } from 'shared/utils/routes/auth';
import AccountCircleIcon from '@mui/icons-material/AccountCircle';

const style = {
  position: 'absolute' as const,
  top: '50%',
  left: '50%',
  transform: 'translate(-50%, -50%)',
  width: 'fit-content',
  minWidth: '300px',
  maxWidth: '500px',
  bgcolor: 'background.paper',
  boxShadow: 24,
  borderRadius: 5,
  p: 4,
};

export const NotAuthorized = (handleClose: () => void) =>
  // eslint-disable-next-line react/display-name
  function (): JSX.Element {
    return (
      <Box sx={style}>
        <Typography color='text.primary' id='transition-modal-title' variant='h6' component='h2'>
          Авторизация
        </Typography>
        <Box sx={{ marginTop: '30px', display: 'flex', justifyContent: 'center' }}>
          <AccountCircleIcon sx={{ width: '120px', height: '120px', color: 'text.primary' }} />
        </Box>
        <Typography color='text.primary' id='transition-modal-description' sx={{ mt: 2 }}>
          Для того чтобы продолжить оформление, Вам необходимо авторизоваться
        </Typography>
        <IconButton
          sx={{ position: 'absolute', top: 20, right: 20 }}
          onClick={handleClose}
          aria-label='delete'
        >
          <CloseIcon />
        </IconButton>
        <Box sx={{ marginTop: '30px', display: 'flex', justifyContent: 'center' }}>
          <Button to={authRoutes.login} variant='outlined' component={Link}>
            Авторизаваться
          </Button>
        </Box>
      </Box>
    );
  };
