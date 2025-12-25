import { Box } from '@mui/material';
import { FC } from 'react';
import { Outlet } from 'react-router-dom';

import { SideBar } from 'shared/ui';

export const Layout: FC = () => {
  return (
    <Box
      sx={{ display: 'flex', width: '100%', minHeight: '100vh', backgroundColor: 'background.default' }}
      className='layout'
    >
      <aside>
        <SideBar />
      </aside>
      <Box
        sx={{
          pl: 1,
          pr: 3,
          py: 2,
          width: '100%',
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
