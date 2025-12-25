import { FC } from 'react';
import { Outlet } from 'react-router-dom';
import { Box } from '@mui/material';
import { ErrorBoundary } from 'pages/ErrorBoundary';

console.log('Insurince service APP module');

export const App: FC = () => {
  console.log('Insurince service APP component');
  return (
    <ErrorBoundary>
      <Outlet />
    </ErrorBoundary>
  );
};
