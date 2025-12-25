import * as React from 'react';
import { AppBar, Toolbar, Typography, IconButton, Box, Link as MaterialLink } from '@mui/material';
import LocationOnIcon from '@mui/icons-material/LocationOn';
import useMediaQuery from '@mui/material/useMediaQuery';
import { Link } from 'react-router-dom';

import { useThemeMode } from '@packages/shared/src/providers';
import { hostRoutes } from 'shared/routes/host';
import Authbuttons from 'components/Authbuttons';

import Logo from '/public/icons/logo.svg';
import LocalPhoneIcon from '@mui/icons-material/LocalPhone';
import Brightness4Icon from '@mui/icons-material/Brightness4';
import Brightness7Icon from '@mui/icons-material/Brightness7';

import styles from './TopMenu.module.scss';
import ClientsButtons from 'components/ClientsButtons';

type Props = {
  setPrivateClient: React.Dispatch<React.SetStateAction<boolean>>;
  isPrivateClient: boolean;
};

export const TopMenu: React.FC<Props> = ({ setPrivateClient, isPrivateClient }) => {
  const isMobile = useMediaQuery('(min-width:600px)');
  const isTablet = useMediaQuery('(min-width:900px)');
  const { mode, toggleColorMode } = useThemeMode();

  return (
    <AppBar
      position="static"
      sx={{
        boxShadow: 'none',
        backgroundColor: 'transparent',
        backdropFilter: 'blur(12px)',
        backgroundImage: 'none',
      }}
      color="default"
      component="div"
      className={styles.appBar}
    >
      <Box className={styles.headerWrapper}>
        <Toolbar>
          <div className={styles.logoWrapper}>
            <Link to="/">
              <Logo className={styles.logo} />
            </Link>
            {isTablet && (
              <ClientsButtons
                isPrivateClient={isPrivateClient}
                setPrivateClient={setPrivateClient}
              />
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
          <IconButton className={styles.buttonLink} onClick={() => toggleColorMode()}>
            {mode === 'dark' ? (
              <Brightness7Icon color="primary" />
            ) : (
              <Brightness4Icon color="primary" />
            )}
          </IconButton>
          <Authbuttons isMobile={isMobile} />
        </Toolbar>
      </Box>
    </AppBar>
  );
};
