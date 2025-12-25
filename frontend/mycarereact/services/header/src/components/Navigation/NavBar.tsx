import { FC } from 'react';
import { Link } from 'react-router-dom';
import { Toolbar, IconButton, useMediaQuery, Box } from '@mui/material';
import MenuIcon from '@mui/icons-material/Menu';
import { useTheme } from '@mui/material/styles';
import styles from './styles.module.scss';
import Authbuttons from 'components/Authbuttons';
import { NavElement } from './components/NavElement/NavElement';
import { NavLinksData } from 'shared/const';
import Logo from '/public/icons/logotips.svg';

type Props = {
  navLinksData: NavLinksData;
  toggleDrawer: (newOpen: boolean) => () => void;
};

export const NavBar: FC<Props> = ({ navLinksData, toggleDrawer }) => {
  const theme = useTheme();
  const isMobile = useMediaQuery(theme.breakpoints.down('md'));
  const { navigation, menuButton } = styles;

  return (
    <Toolbar
      className={`${navigation} ${isMobile ? '' : 'MuiToolbar-regular'}`}
      sx={{
        justifyContent: 'space-between',
        bgcolor: 'background.default',
        borderRadius: '10px',
        color: 'text.secondary',
      }}
      component='nav'
    >
      {isMobile ? (
        <IconButton
          size='large'
          edge='start'
          aria-label='menu'
          onClick={toggleDrawer(true)}
          className={menuButton}
        >
          <MenuIcon />
        </IconButton>
      ) : (
        <>
          <Box>
            <Link to='/'>
              <Logo className={styles.logo} />
            </Link>
          </Box>
          <Box sx={{ display: 'flex', flexDirection: 'row', gap: '48px' }}>
            {navLinksData.map((elem) => {
              const objForOneItemElem = elem.options
                ? elem.options
                : { title: elem.title, options: elem.path };
              return (
                <NavElement
                  key={elem.title}
                  title={elem.title}
                  options={elem.options ?? objForOneItemElem}
                />
              );
            })}
          </Box>
          <Authbuttons isMobile={!isMobile} />
        </>
      )}
    </Toolbar>
  );
};
