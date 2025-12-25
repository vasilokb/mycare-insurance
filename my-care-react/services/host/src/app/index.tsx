import { RouterProvider } from 'react-router-dom';
import { QueryClient, QueryClientProvider } from 'react-query';

import { MaterialProvider, ModeProvider } from '@packages/shared/src/providers';

import { ErrorBoundary } from 'pages/ErrorBoundary';
import { router } from 'router/routerConfig';

import 'styles/global.scss';

const queryClient = new QueryClient();

export const App = () => {
  return (
    <ModeProvider>
      <MaterialProvider>
        <ErrorBoundary>
          <QueryClientProvider client={queryClient}>
            <RouterProvider router={router} />
          </QueryClientProvider>
        </ErrorBoundary>
      </MaterialProvider>
    </ModeProvider>
  );
};
