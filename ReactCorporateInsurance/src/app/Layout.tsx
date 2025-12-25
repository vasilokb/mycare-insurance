import { Outlet } from 'react-router-dom';
import { Box } from '@mui/material';
import { MaterialProvider } from 'providers/MaterialProvider';
import { ModeProvider } from 'providers/ModeProvider';
import styles from './Layout.module.scss';

export const Layout = () => {
  return (
    <ModeProvider>
      <MaterialProvider>
        <Box
          className={styles.containerCorporateInsurance}
          bgcolor="background.default"
          color="text.primary"
          component="div"
        >
          <Outlet />
        </Box>
      </MaterialProvider>
    </ModeProvider>
  );
};
