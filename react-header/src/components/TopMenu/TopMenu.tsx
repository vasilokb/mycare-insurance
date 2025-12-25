import * as React from 'react';
import {
  AppBar,
  Toolbar,
  Typography,
  Button,
  IconButton,
  Box,
  Link as MaterialLink,
} from '@mui/material';
import styles from './TopMenu.module.scss';
import LocationOnIcon from '@mui/icons-material/LocationOn';
import Logo from '/public/icons/logo.svg';
import useMediaQuery from '@mui/material/useMediaQuery';
import LogoutIcon from '@mui/icons-material/Logout';
import LoginIcon from '@mui/icons-material/Login';
import HomeIcon from '@mui/icons-material/Home';

import { Link } from 'react-router-dom';
import LocalPhoneIcon from '@mui/icons-material/LocalPhone';

import Brightness4Icon from '@mui/icons-material/Brightness4';
import Brightness7Icon from '@mui/icons-material/Brightness7';
import { useThemeMode } from 'providers/ModeProvider';
import { hostRoutes } from 'shared/routes/host';
import { privateCabinetRoutes } from 'shared/routes/privateCabinet';

type Props = {
  setPrivateClient: React.Dispatch<React.SetStateAction<boolean>>;
  isPrivateClient: boolean;
};

export const TopMenu: React.FC<Props> = ({ setPrivateClient, isPrivateClient }) => {
  const [isLoggedIn, setIsLoggedIn] = React.useState(false);
  const isMobile = useMediaQuery('(min-width:600px)');
  const isTablet = useMediaQuery('(min-width:900px)');
  const isLarge = useMediaQuery('(min-width:1200px)');
  const mode = useThemeMode();

  const handleLogin = () => {
    setIsLoggedIn(true);
  };

  const handleLogout = () => {
    setIsLoggedIn(false);
  };

  const handleUsePrivateNav = () => {
    setPrivateClient(true);
  };

  const handleUseCorporateNav = () => {
    setPrivateClient(false);
  };

  const toggleColorMode = () => {
    const mode = localStorage.getItem('mode') === 'dark' ? 'light' : 'dark';
    window.dispatchEvent(new StorageEvent('storage', { key: 'mode', newValue: mode }));
    localStorage.setItem('mode', mode);
  };

  return (
    <AppBar
      position="static"
      sx={{ boxShadow: 'none', backgroundColor: 'background.default', backgroundImage: 'none' }}
      color="default"
      component="div"
      className={styles.appBar}
    >
      <Box bgcolor="background.default" className={styles.headerWrapper}>
        <Toolbar>
          <div className={styles.logoWrapper}>
            <Link to="/">
              <Logo className={styles.logo} />
            </Link>
            {isLarge && (
              <>
                <Button
                  size="medium"
                  variant="outlined"
                  component="button"
                  onClick={handleUsePrivateNav}
                  disableRipple={true}
                  sx={{
                    ':hover': {
                      backgroundColor: isPrivateClient ? 'background.paper' : 'transparent',
                    },
                    fontSize: '16px',
                    textTransform: 'none',
                    backgroundColor: isPrivateClient ? 'background.paper' : 'transparent',
                    border: isPrivateClient ? '1px solid white' : '1px solid background.default',
                    borderRadius: '30px',
                  }}
                >
                  Частным клиентам
                </Button>
                <Button
                  size="medium"
                  variant="outlined"
                  component="button"
                  onClick={handleUseCorporateNav}
                  disableRipple={true}
                  sx={{
                    ':hover': {
                      backgroundColor: !isPrivateClient ? 'background.paper' : 'transparent',
                    },
                    fontSize: '16px',
                    textTransform: 'none',
                    backgroundColor: !isPrivateClient ? 'background.paper' : 'transparent',
                    border: !isPrivateClient ? '1px solid white' : '1px solid background.default',
                    borderColor: !isPrivateClient ? 'white' : 'background.default',
                    borderRadius: '30px',
                  }}
                >
                  Корпоративным клиентам
                </Button>
              </>
            )}
          </div>
          {isMobile ? (
            <Typography variant="body1" color="primary.light">
              <MaterialLink
                className={styles.materialLink}
                color="primary"
                title="Позвоните нам"
                href="tel:+74951773737"
              >
                {isTablet ? (
                  <Typography component="span" className={styles.telLink}>
                    +7 (495) 177-37-37
                  </Typography>
                ) : (
                  <IconButton className={styles.buttonLink}>
                    <LocalPhoneIcon color="primary" />
                  </IconButton>
                )}
              </MaterialLink>
            </Typography>
          ) : null}

          <IconButton component={Link} to={hostRoutes.map} className={styles.buttonLink}>
            <LocationOnIcon color="primary" />
          </IconButton>
          <IconButton className={styles.buttonLink} onClick={toggleColorMode}>
            {mode === 'dark' ? (
              <Brightness7Icon color="primary" />
            ) : (
              <Brightness4Icon color="primary" />
            )}
          </IconButton>
          {isLoggedIn ? (
            <div>
              {isMobile ? (
                <>
                  <Button
                    size="medium"
                    variant="outlined"
                    startIcon={<HomeIcon />}
                    component={Link}
                    to={privateCabinetRoutes.main}
                    sx={{
                      textTransform: 'none',
                      marginRight: '10px',
                      fontSize: '16px',
                    }}
                  >
                    Личный кабинет
                  </Button>
                  <Button
                    size="medium"
                    variant="outlined"
                    startIcon={<LogoutIcon />}
                    onClick={handleLogout}
                    sx={{
                      textTransform: 'none',
                      fontSize: '16px',
                    }}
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
                    title="выйти из личного кабинета"
                    className={styles.buttonLink}
                    onClick={handleLogout}
                  >
                    <LogoutIcon color="primary" />
                  </IconButton>
                </>
              )}
            </div>
          ) : (
            <Button
              component={Link}
              to="http://172.17.1.36:7001/api/v1/user-service/registration"
              size="medium"
              variant="outlined"
              startIcon={<LoginIcon />}
              onClick={handleLogin}
              sx={{
                textTransform: 'none',
                fontSize: '16px',
              }}
            >
              Войти
            </Button>
          )}
        </Toolbar>
      </Box>
    </AppBar>
  );
};
