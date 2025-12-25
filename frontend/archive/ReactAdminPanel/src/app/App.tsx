import { ErrorBoundary } from 'pages/ErrorBoundary';
import { Layout } from './Layout';

export const App = () => {
  return (
    <div>
      <ErrorBoundary>
        <Layout />
      </ErrorBoundary>
    </div>
  );
};
