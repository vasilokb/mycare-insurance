import { RouterProvider } from 'react-router-dom';
import { router } from '../router/routerConfig';
import 'styles/global.scss';
import { ErrorBoundary } from 'pages/ErrorBoundary';
import { MaterialProvider } from 'providers/MaterialProvider';
import { ModeProvider } from 'providers/ModeProvider';
import { QueryClient, QueryClientProvider } from 'react-query';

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
