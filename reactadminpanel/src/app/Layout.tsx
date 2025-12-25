import { Outlet } from 'react-router-dom';
import styles from './Layout.module.scss';
import { Box } from '@mui/material';
import { MaterialProvider } from 'providers/MaterialProvider';
import { ModeProvider } from 'providers/ModeProvider';

export const Layout = () => {
  return (
    <ModeProvider>
      <MaterialProvider>
        <Box
          className={styles.container}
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
