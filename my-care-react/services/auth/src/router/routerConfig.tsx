import { createBrowserRouter } from 'react-router-dom';

import { Login } from 'pages/Login';
import Auth from 'pages/Auth';
import ResetPassword from 'pages/ResetPassword';

import { Layout } from 'app/Layout';
import { authRoutes } from './routes';

const routes = [
  {
    path: '/',
    Component: Layout,
    children: [
      {
        path: authRoutes.auth,
        Component: Auth,
      },
      {
        path: authRoutes.login,
        Component: Login,
      },
      {
        path: authRoutes.resetPassword,
        Component: ResetPassword,
      },
    ],
  },
];

export const router = createBrowserRouter(routes);
export default routes;
