import { FC, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { styled, Theme, CSSObject, Duration } from '@mui/material/styles';
import MuiDrawer from '@mui/material/Drawer';
import {
  List,
  ListItemText,
  ListItemIcon,
  ListItemButton,
  ListItem,
  IconButton,
  Divider,
  Typography,
} from '@mui/material';

import MenuIcon from '@mui/icons-material/Menu';
import HealthAndSafetyIcon from '@mui/icons-material/HealthAndSafety';
import PersonIcon from '@mui/icons-material/Person';
import ChevronLeftIcon from '@mui/icons-material/ChevronLeft';
import LocalAtmIcon from '@mui/icons-material/LocalAtm';
import NotificationsIcon from '@mui/icons-material/Notifications';
import LogoutIcon from '@mui/icons-material/Logout';

import { routes } from 'shared/routes';

import myCare from 'assets/mycare.png';
import s from './SideBar.module.scss';
import { useUsers } from 'entities/user';

const drawerWidth = 240;

const linksForDrawer = [
  { text: 'Профиль', route: routes.profile, icon: <PersonIcon /> },
  { text: 'Юр лицо', route: routes.profileLegal, icon: <PersonIcon /> },

  { text: 'Мои полисы', route: routes.policies.index, icon: <HealthAndSafetyIcon /> },
  { text: 'Мои выплаты', route: routes.payments.index, icon: <LocalAtmIcon /> },

  { text: 'Уведомления', route: routes.notifications, icon: <NotificationsIcon /> },
];

const commonMixin = (theme: Theme, duration: keyof Duration): CSSObject => ({
  transition: theme.transitions.create('width', {
    easing: theme.transitions.easing.sharp,
    duration: theme.transitions.duration[duration],
  }),
  overflowX: 'hidden',
  backgroundColor: theme.palette.background.default,
});

const openedMixin = (theme: Theme): CSSObject => ({
  ...commonMixin(theme, 'enteringScreen'),
  width: drawerWidth,
});

const closedMixin = (theme: Theme): CSSObject => ({
  ...commonMixin(theme, 'leavingScreen'),
  width: `calc(${theme.spacing(7)} + 1px)`,
  [theme.breakpoints.up('sm')]: {
    width: `calc(${theme.spacing(8)} + 1px)`,
  },
});

const Drawer = styled(MuiDrawer, { shouldForwardProp: (prop) => prop !== 'open' })(({ theme }) => ({
  width: drawerWidth,
  flexShrink: 0,
  whiteSpace: 'nowrap',
  boxSizing: 'border-box',
  variants: [
    {
      props: ({ open }) => open,
      style: {
        ...openedMixin(theme),
        '& .MuiDrawer-paper': openedMixin(theme),
      },
    },
    {
      props: ({ open }) => !open,
      style: {
        ...closedMixin(theme),
        '& .MuiDrawer-paper': closedMixin(theme),
      },
    },
  ],
}));

const SideBar: FC = () => {
  const [open, setOpen] = useState(false);
  const navigate = useNavigate();
  const { onClearUser } = useUsers();

  const onDrawerToggle = () => {
    setOpen((prev) => !prev);
  };

  const onOpenRoute = (route: string) => {
    navigate(route);
  };

  const onClickLogout = () => {
    onClearUser();
    navigate('/');
  };

  return (
    <Drawer
      PaperProps={{ sx: { position: 'relative', minHeight: '100vh' } }}
      variant="permanent"
      open={open}
    >
      <div className={s.header}>
        <img style={{ width: 24, height: 28 }} src={myCare} alt="MyCare" />
        {open && <Typography color="primary"> MyCare</Typography>}
      </div>
      <Divider />
      <List>
        {linksForDrawer.map((route) => (
          <ListItem key={route.route} disablePadding sx={{ display: 'block' }}>
            <ListItemButton
              sx={{
                minHeight: 48,
                px: 2.5,
                justifyContent: open ? 'initial' : 'center',
              }}
              onClick={() => onOpenRoute(route.route)}
            >
              <ListItemIcon
                sx={[
                  {
                    minWidth: 0,
                    justifyContent: 'center',
                    mr: open ? 3 : 'auto',
                  },
                ]}
              >
                {route.icon}
              </ListItemIcon>
              <ListItemText primary={route.text} sx={{ opacity: open ? 1 : 0, fontSize: 16 }} />
            </ListItemButton>
          </ListItem>
        ))}
      </List>
      <div className={s.footer}>
        <IconButton className={s.footerBtn} onClick={onDrawerToggle}>
          {open ? <ChevronLeftIcon /> : <MenuIcon />}
        </IconButton>
        <IconButton onClick={onClickLogout}>
          <LogoutIcon /> {open && <Typography> Выйти</Typography>}
        </IconButton>
      </div>
    </Drawer>
  );
};

export default SideBar;
