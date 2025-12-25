import { Box } from '@mui/material';
import { FC } from 'react';
import { Outlet } from 'react-router-dom';
import SideBar from '../shared/ui/SideBar';

export const Layout: FC = () => {
  return (
    <Box
      sx={{
        display: 'flex',
        width: '100%',
        minHeight: '100vh',
        backgroundColor: 'background.default',
      }}
    >
      <aside>
        <SideBar />
      </aside>
      <Box
        sx={{
          px: 1,
          py: 3,
          width: '100%',
          minWidth: 0,
          overflowX: 'hidden',
          maxWidth: 'calc(100vw - 330px)',
          boxSizing: 'border-box',
          borderRadius: 0,
          backgroundColor: 'background.default',
          color: 'text.primary',
        }}
        component='main'
      >
        <Outlet />
      </Box>
    </Box>
  );
};
