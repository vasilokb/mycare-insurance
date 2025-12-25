import { Box } from '@mui/material';
import { ErrorBoundary } from 'pages/ErrorBoundary';
import { Outlet } from 'react-router-dom';

export const App = () => {
  return (
    <Box bgcolor="background">
      <ErrorBoundary>
        <Outlet />
      </ErrorBoundary>
    </Box>
  );
};
