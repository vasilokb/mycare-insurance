import { Outlet } from 'react-router-dom';
import styles from './Layout.module.scss';
import { Box } from '@mui/material';
import { MaterialProvider } from 'providers/MaterialProvider';
import { ModeProvider } from 'providers/ModeProvider';
import { Provider } from 'react-redux';
import { store } from '@packages/shared/src/store';

export const Layout = () => {
  return (
    <ModeProvider>
      <MaterialProvider>
        <Provider store={store}>
          <Box className={styles.container} bgcolor='background.paper' color='text.primary'>
            <Outlet />
          </Box>
        </Provider>
      </MaterialProvider>
    </ModeProvider>
  );
};
