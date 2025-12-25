import { FC } from 'react';
import { Toolbar, IconButton, useMediaQuery } from '@mui/material';
import MenuIcon from '@mui/icons-material/Menu';
import { useTheme } from '@mui/material/styles';
import styles from './styles.module.scss';
import SecurityIcon from '@mui/icons-material/Security';
import { NavElement } from './components/NavElement/NavElement';
import { NavLinksData } from 'shared/const';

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
      style={{ justifyContent: 'flex-start' }}
      component="nav"
    >
      {isMobile ? (
        <IconButton
          size="large"
          edge="start"
          color="inherit"
          aria-label="menu"
          onClick={toggleDrawer(true)}
          className={menuButton}
        >
          <MenuIcon />
        </IconButton>
      ) : (
        <>
          <SecurityIcon className={styles.navIcon} />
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
        </>
      )}
    </Toolbar>
    // </div>
  );
};
