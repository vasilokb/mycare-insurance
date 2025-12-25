import { Box, Typography } from '@mui/material';
import styles from '../AdminPanel/styles.module.css';
import { AdminPanel } from 'pages/AdminPanel/AdminPanel';
import { NavLink } from 'react-router-dom';
import { adminPanelRoutes } from 'shared/utils/routes/adminPanel';
import { ListOffices } from './ListOffices/ListOffices';

export const Offices = () => {
  return (
    <AdminPanel>
      <Box
        sx={{
          marginTop: '15px',
          bgcolor: 'background.paper',
          width: '100%',
          position: 'relative',
          minHeight: '1000px',
        }}
      >
        <div className={styles.content}>
          <Typography variant='h4'>Офисы</Typography>
          <NavLink to={adminPanelRoutes.addingOffice}>Добавить новый офис</NavLink>
          <br />
          <ListOffices />
        </div>
      </Box>
    </AdminPanel>
  );
};
