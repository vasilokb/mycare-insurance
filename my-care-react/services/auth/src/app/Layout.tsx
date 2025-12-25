import { FC } from 'react';
import { Outlet } from 'react-router-dom';
import { Box } from '@mui/material';

import s from './Layout.module.css';

export const Layout: FC = () => {
  return (
    <Box className={s.container}>
      <Outlet />
    </Box>
  );
};
