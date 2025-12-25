import { Divider, IconButton, List, ListItem } from '@mui/material';
import MuiDrawer from '@mui/material/Drawer';
import { styled } from '@mui/material/styles';
import { FC } from 'react';
import { useLocation, useNavigate } from 'react-router-dom';
import HomeIcon from '../../../assets/icons/HomeIcon';
import ProfileIcon from '../../../assets/icons/ProfileIcon';
import EmployeesIcon from '../../../assets/icons/EmployeesIcon';
import ApplicationsIcon from '../../../assets/icons/ApplicationsIcon';
import PoliciesIcon from '../../../assets/icons/PoliciesIcon';
import NotificationsIcon from '../../../assets/icons/NotificationsIcon';
import LogoutIcon from '../../../assets/icons/LogoutIcon';
import { useAuthUser } from '@packages/shared/src/entities/user';
import { SidebarButton } from './SidebarButton';
import { routes } from '../../routes';
import logo_insurance from '@packages/shared/src/assets/logo_insurance.png';
import s from './SideBar.module.scss';

const drawerWidth: string = '320px';

const linksForDrawer = [
  { text: 'Главная', route: routes.home, icon: <HomeIcon /> },
  { text: 'Профиль', route: routes.profile, icon: <ProfileIcon /> },
  { text: 'Список Клиентов', route: routes.clients, icon: <EmployeesIcon /> },
  { text: 'Полисы', route: routes.policies.index, icon: <PoliciesIcon /> },
  { text: 'Заявки на полисы', route: routes.applications.index, icon: <ApplicationsIcon /> },
  { text: 'Уведомления', route: routes.notifications, icon: <NotificationsIcon /> },
];

const excludedRoutes = new Set<string>([routes.employees, routes.payouts.index, routes.requests]);

const Drawer = styled(MuiDrawer)(() => ({
  width: drawerWidth,
  flexShrink: 0,
  whiteSpace: 'nowrap',
  boxSizing: 'border-box',
  '& .MuiDrawer-paper': {
    width: drawerWidth,
    display: 'flex',
    flexDirection: 'column',
    overflowY: 'auto',
    scrollbarWidth: 'none',
    boxShadow: 'none',
    paddingRight: '8px',
    backgroundColor: '#F7F8FA',
    '&::-webkit-scrollbar': {
      display: 'none',
    },
  },
}));

const SideBar: FC = () => {
  const location = useLocation();
  const navigate = useNavigate();
  const { logOut } = useAuthUser();

  const onClickLogout = () => {
    logOut();
    navigate('/');
  };

  return (
    <Drawer PaperProps={{ sx: { position: 'fixed', minHeight: '100vh' } }} variant='permanent' open>
      <IconButton
        onClick={() => navigate('/')}
        sx={{
          padding: 0,
          backgroundColor: 'transparent',
          '&:hover': {
            backgroundColor: 'transparent',
          },
          '&:focus': {
            outline: 'none',
          },
        }}
      >
        <img
          style={{ width: '160px', height: '54px', marginTop: '10px', marginLeft: '8px', marginBottom: '14px' }}
          src={logo_insurance}
          alt='MyCare'
        />
      </IconButton>

      <Divider sx={{ borderWidth: '1.8px' }} />
      <List>
        {linksForDrawer
          .filter(({ route }) => !excludedRoutes.has(route))
          .map((route) => (
            <ListItem key={route.route} disablePadding sx={{ display: 'block' }}>
              <SidebarButton
                icon={route.icon}
                text={route.text}
                onClick={() => navigate(route.route)}
                active={location.pathname === route.route}
              />
            </ListItem>
          ))}
      </List>
      <div className={s.footer}>
        <SidebarButton
          icon={<LogoutIcon />}
          text='Выйти'
          onClick={onClickLogout}
        />
      </div>
    </Drawer>
  );
};

export default SideBar;
