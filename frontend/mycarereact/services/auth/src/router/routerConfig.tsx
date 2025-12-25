import { createBrowserRouter } from 'react-router-dom';

import { AuthApp } from 'app/AuthApp';
import { authRoutes } from './routes';

export const routes = [
  {
    path: authRoutes.login,
    element: <AuthApp />,
  },
  {
    path: authRoutes.register,
    element: <AuthApp />,
  },
  {
    path: authRoutes.emailConfirmation,
    element: <AuthApp />,
  },
  {
    path: authRoutes.roleSelection,
    element: <AuthApp />,
  },
  {
    path: authRoutes.twoFactorSetup,
    element: <AuthApp />,
  },
  {
    path: authRoutes.forgotPassword,
    element: <AuthApp />,
  },
];

export const router = createBrowserRouter(routes);
export default routes;
