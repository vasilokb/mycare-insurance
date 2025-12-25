import { FC, memo } from 'react';
import { Button, IconButton } from '@mui/material';
import { Link } from 'react-router-dom';

import { privateCabinetRoutes } from 'shared/routes/privateCabinet';
import { authRoutes } from 'shared/routes/auth';

import LogoutIcon from '@mui/icons-material/Logout';
import LoginIcon from '@mui/icons-material/Login';
import HomeIcon from '@mui/icons-material/Home';

import { useAuthUser } from '@packages/shared/src/entities/user';

import styles from './Authbuttons.module.scss';

interface IProps {
  isMobile?: boolean;
}

const buttonStyle = {
  fontSize: '16px',
  textTransform: 'none',
};

const Authbuttons: FC<IProps> = ({ isMobile }) => {
  const { authUser, logOut } = useAuthUser();

  return authUser ? (
    <div>
      {isMobile ? (
        <>
          <Button
            size='medium'
            variant='outlined'
            startIcon={<HomeIcon />}
            component={Link}
            to={privateCabinetRoutes.main}
            sx={{ ...buttonStyle, marginRight: '10px' }}
          >
            Личный кабинет
          </Button>
          <Button
            size='medium'
            variant='outlined'
            startIcon={<LogoutIcon />}
            component={Link}
            to='/'
            onClick={logOut}
            sx={{ ...buttonStyle, marginRight: '10px' }}
          >
            Выход
          </Button>
        </>
      ) : (
        <>
          <IconButton
            title='Личный кабинет'
            component={Link}
            to={privateCabinetRoutes.main}
            className={styles.buttonLink}
          >
            <HomeIcon color='primary' />
          </IconButton>
          <IconButton
            component={Link}
            to='/'
            title='выйти из личного кабинета'
            className={styles.buttonLink}
            onClick={logOut}
          >
            <LogoutIcon color='primary' />
          </IconButton>
        </>
      )}
    </div>
  ) : (
    <Button
      component={Link}
      to={authRoutes.login}
      size='medium'
      variant='outlined'
      sx={{ ...buttonStyle, marginRight: '10px', backgroundColor: '#A333B4', color: '#F6F6F7' }}
    >
      Войти
    </Button>
  );
};

export default memo(Authbuttons);
