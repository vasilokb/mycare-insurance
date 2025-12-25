import { Drawer, ListItem, ListItemButton, ListItemIcon, ListItemText } from '@mui/material';
import styles from './styles.module.css';
import { useNavigate } from 'react-router-dom';
import { adminPanelRoutes } from 'shared/utils/routes/adminPanel';
import { default as ArrowBack } from '../Icons/IconsNav/arrowBack.svg';
import { LINKS_FOR_DRAWER } from 'pages/Contracts/constants/const';

export const Sidebar: React.FC = () => {
  const navigate = useNavigate();

  const onOpenRoute = (route: string) => {
    navigate(route);
  };
  return (
    <Drawer variant='permanent' className={styles.sidebar}>
      <div className={styles.arrowBack}>
        <ArrowBack
          onClick={() => onOpenRoute(adminPanelRoutes.adminPanel)}
          width={34}
          height={28}
        />
      </div>
      {LINKS_FOR_DRAWER.map((route) => (
        <ListItem key={route.route} disablePadding={true} className={styles.customListItem}>
          <ListItemButton
            sx={{
              ...(location.pathname === route.route && {
                height: '50px',
                backgroundColor: 'background.secondary',
              }),
            }}
            onClick={() => onOpenRoute(route.route)}
          >
            <ListItemIcon>{route.icon}</ListItemIcon>
            <ListItemText className={styles.customListItemText} primary={route.text} />
          </ListItemButton>
        </ListItem>
      ))}
    </Drawer>
  );
};
