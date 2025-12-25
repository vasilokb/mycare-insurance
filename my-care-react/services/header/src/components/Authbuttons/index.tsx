import { FC, memo, MouseEventHandler, useEffect, useState } from 'react';
import { Button, IconButton } from '@mui/material';
import { Link } from 'react-router-dom';

import { privateCabinetRoutes } from 'shared/routes/privateCabinet';
import { authRoutes } from 'shared/routes/auth';
import { events } from 'shared/const';

import LogoutIcon from '@mui/icons-material/Logout';
import LoginIcon from '@mui/icons-material/Login';
import HomeIcon from '@mui/icons-material/Home';

import styles from './Authbuttons.module.scss';

interface IProps {
  isMobile?: boolean;
}

interface IAuthEventData {
  isLogin: boolean;
}

type TAuthEvent = CustomEvent<IAuthEventData>;

const buttonStyle = {
  fontSize: '16px',
  textTransform: 'none',
};

const Authbuttons: FC<IProps> = ({ isMobile }) => {
  const [isLoggedIn, setIsLoggedIn] = useState(false);

  useEffect(() => {
    document.addEventListener(events.auth, onAuthEvent);

    return () => {
      document.removeEventListener(events.auth, onAuthEvent);
    };
  }, []);

  const handleDispatchAuthEvent = (isLogin: boolean) => {
    document.dispatchEvent(new CustomEvent<IAuthEventData>(events.auth, { detail: { isLogin } }));
  };

  const onClickLogout: MouseEventHandler<HTMLAnchorElement> = () => {
    handleDispatchAuthEvent(false);
  };

  const onAuthEvent = (event: TAuthEvent) => {
    const isLogin = event.detail?.isLogin ?? false;
    setIsLoggedIn(isLogin);
  };

  return isLoggedIn ? (
    <div>
      {isMobile ? (
        <>
          <Button
            size="medium"
            variant="outlined"
            startIcon={<HomeIcon />}
            component={Link}
            to={privateCabinetRoutes.main}
            sx={{ ...buttonStyle, marginRight: '10px' }}
          >
            Личный кабинет
          </Button>
          <Button
            size="medium"
            variant="outlined"
            startIcon={<LogoutIcon />}
            component={Link}
            to="/"
            onClick={onClickLogout}
            sx={{ ...buttonStyle, marginRight: '10px' }}
          >
            Выход
          </Button>
        </>
      ) : (
        <>
          <IconButton
            title="Личный кабинет"
            component={Link}
            to={privateCabinetRoutes.main}
            className={styles.buttonLink}
          >
            <HomeIcon color="primary" />
          </IconButton>
          <IconButton
            component={Link}
            to="/"
            title="выйти из личного кабинета"
            className={styles.buttonLink}
            onClick={onClickLogout}
          >
            <LogoutIcon color="primary" />
          </IconButton>
        </>
      )}
    </div>
  ) : (
    <Button
      component={Link}
      to={authRoutes.login}
      size="medium"
      variant="outlined"
      startIcon={<LoginIcon />}
      sx={{ ...buttonStyle, marginRight: '10px' }}
    >
      Войти
    </Button>
  );
};

export default memo(Authbuttons);
