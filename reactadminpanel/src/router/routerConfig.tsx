import { createBrowserRouter } from 'react-router-dom';
import { App } from 'app/App';
import { adminPanelRoutes } from 'shared/utils/routes/adminPanel';
import { AdminPanel } from 'pages/AdminPanel/AdminPanel';
import { NewsPage } from 'pages/News/NewsPage';

export const routes = [
  {
    path: '/',
    Component: App,
    children: [
      {
        path: adminPanelRoutes.adminPanel,
        Component: AdminPanel,
      },
      {
        path: '/admin-panel/news',
        Component: NewsPage,
      },
    ],
  },
];

export const router = createBrowserRouter(routes);

export default routes;
