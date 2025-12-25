import { FC } from 'react';
import { Outlet } from 'react-router-dom';
import { Box } from '@mui/material';

import styles from './RootLayout.module.scss';
import { ErrorBoundary } from 'shared/providers/ErrorProvider';
import { MaterialProvider, ModeProvider } from '@packages/shared/src/providers';

export const RootLayout: FC = () => {
  return (
    <ErrorBoundary>
      <ModeProvider>
        <MaterialProvider>
          <Box
            className={styles.containerCorporateInsurance}
            bgcolor='background.default'
            color='text.primary'
          >
            <Outlet />
          </Box>
        </MaterialProvider>
      </ModeProvider>
    </ErrorBoundary>
  );
};
