import { Layout } from 'app/Layout';
import { createBrowserRouter } from 'react-router-dom';

import { routes as baseRoutes } from 'shared/routes';

import Notifications from 'pages/Notifications';
import LegalProfile from 'pages/LegalProfile';
import Profile from 'pages/Profile';

import Payments from 'pages/Payments';
import Policies from 'pages/Policies';
import { PolicyPages } from 'pages/policies/index';
import { PaymentsPages } from 'pages/payments/index';
import PrivateCabinet from 'pages/PrivateCabinet';

const policyRoutes = [
  {
    path: baseRoutes.policies.index,
    element: <Policies />,
  },
  {
    path: baseRoutes.policies.auto,
    element: <PolicyPages.AutoList />,
  },
  {
    path: baseRoutes.policies.dms,
    element: <PolicyPages.DMSList />,
  },
  {
    path: baseRoutes.policies.risks,
    element: <PolicyPages.RiskList />,
  },
  {
    path: baseRoutes.policies.travel,
    element: <PolicyPages.TravelList />,
  },
  {
    path: baseRoutes.policies.travel + '/:id',
    element: <PolicyPages.TravelItem />,
  },
  {
    path: baseRoutes.policies.property,
    element: <PolicyPages.PropertyList />,
  },
  {
    path: baseRoutes.policies.property + '/:id',
    element: <PolicyPages.PropertyItem />,
  },
];
const paymentsRoutes = [
  {
    path: baseRoutes.payments.index,
    element: <Payments />,
  },
  {
    path: baseRoutes.payments.auto,
    element: <PaymentsPages.AutoList />,
  },
  {
    path: baseRoutes.payments.dms,
    element: <PaymentsPages.DMSList />,
  },
  {
    path: baseRoutes.payments.risks,
    element: <PaymentsPages.RiskList />,
  },
  {
    path: baseRoutes.payments.travel,
    element: <PaymentsPages.TravelList />,
  },
  {
    path: baseRoutes.payments.property,
    element: <PaymentsPages.PropertyList />,
  },
  {
    path: baseRoutes.payments.property + '/:id',
    element: <PaymentsPages.PropertyItem />,
  },
  {
    path: baseRoutes.payments.addPayment,
    element: <PaymentsPages.AddPayment />,
  },
];

const routes = [
  {
    path: baseRoutes.privateCabinet,
    Component: Layout,

    children: [
      {
        path: baseRoutes.privateCabinet,
        element: <PrivateCabinet />,
      },

      ...policyRoutes,
      ...paymentsRoutes,
      {
        path: baseRoutes.payments.index,
        element: <Payments />,
      },
      {
        path: baseRoutes.notifications,
        element: <Notifications />,
      },
      {
        path: baseRoutes.profile,
        element: <Profile />,
      },
      {
        path: baseRoutes.profileLegal,
        element: <LegalProfile />,
      },
    ],
  },
];

export const router = createBrowserRouter(routes);

export default routes;
