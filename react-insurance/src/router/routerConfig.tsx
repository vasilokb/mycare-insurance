import { Auto } from 'pages/Auto';
import { House } from 'pages/House';
import { createBrowserRouter } from 'react-router-dom';
import { Layout } from 'app/Layout';
import { insuranceRoutes } from 'utils/routes/insurance';

export const routes = [
  {
    path: '/',
    Component: Layout,
    children: [
      {
        path: insuranceRoutes.auto,
        Component: Auto,
      },
      {
        path: insuranceRoutes.house,
        Component: House,
      },
    ],
  },
];

export const router = createBrowserRouter(routes);

export default routes;
