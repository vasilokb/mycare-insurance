import { RouterProvider } from 'react-router-dom';
import { MaterialProvider, ModeProvider } from '@packages/shared/src/providers';

import { ErrorBoundary } from 'pages/ErrorBoundary';
import { router } from 'router/routerConfig';

import './global.scss';

export const App = () => (
  <ModeProvider>
    <MaterialProvider>
      <ErrorBoundary>
        <RouterProvider router={router} />
      </ErrorBoundary>
    </MaterialProvider>
  </ModeProvider>
);
