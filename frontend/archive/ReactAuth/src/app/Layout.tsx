import { FC } from 'react';
import { Provider } from 'react-redux';
import { Outlet } from 'react-router-dom';
import { Box } from '@mui/material';

import { store } from 'store';
import { MaterialProvider, ModeProvider } from 'components/ThemeContext';

import s from './Layout.module.css';

export const Layout: FC = () => {
  return (
    <Provider store={store}>
      <ModeProvider>
        <MaterialProvider>
          <Box className={s.container}>
            <Outlet />
          </Box>
        </MaterialProvider>
      </ModeProvider>
    </Provider>
  );
};
