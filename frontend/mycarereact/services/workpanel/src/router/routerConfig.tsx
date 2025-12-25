import { createBrowserRouter, Navigate } from 'react-router-dom';
import { workPanelRoutes } from '../shared/utils/routes/workPanel';
import { WorkPanel } from '../pages/WorkPanel/WorkPanel';
import { Layout } from '../app/Layout';
import { routes as appPaths } from '../shared/routes';
import Home from '../pages/Home/Home';
import Profile from '../pages/Profile/Profile';
import Employees from '../pages/Employees/Employees';
import Clients from '../pages/Clients/Clients';
import Policies from '../pages/Policies/Policies';
import Applications from '../pages/Applications/Applications';
import Payouts from '../pages/Payouts/Payouts';
import Requests from '../pages/Requests/Requests';
import Notifications from '../pages/Notifications/Notifications';
import CustomerDetails from '../pages/CustomerDetails';

export const appRoutes = [
  {
    path: '/',
    Component: Layout,
    children: [
      { path: workPanelRoutes.login, element: <Navigate to={appPaths.home} replace /> },
      {
        path: workPanelRoutes.workPanel,
        Component: WorkPanel,
      },
      { path: appPaths.home, Component: Home },
      { path: appPaths.profile, Component: Profile },
      { path: appPaths.employees, Component: Employees },
      { path: appPaths.clients, Component: Clients },
      { path: appPaths.clients + '/:id', Component: CustomerDetails },
      { path: appPaths.policies.index, Component: Policies },
      { path: appPaths.applications.index, Component: Applications },
      { path: appPaths.payouts.index, Component: Payouts },
      { path: appPaths.requests, Component: Requests },
      { path: appPaths.notifications, Component: Notifications },
      { path: '/work-panel/*', element: <Navigate to={appPaths.home} replace /> },
    ],
  },
];

export const router = createBrowserRouter(appRoutes);

export default appRoutes;
