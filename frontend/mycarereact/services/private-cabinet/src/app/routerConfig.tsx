import { Layout } from 'app/Layout';
import { createBrowserRouter, RouteObject } from 'react-router-dom';
import { routes as baseRoutes } from 'shared/routes';
import Notifications from 'pages/Notifications';
import Profile from 'pages/Profile';
import Claims from 'pages/Claims';
import { AutoForm } from 'pages/claims/AutoForm';
import { PolicyPages } from 'pages/claims/index';
import Payments from 'pages/Payments';
import { PaymentsPages } from 'pages/payments/index';
import Policies from 'pages/Policies';
import PrivateCabinet from 'pages/PrivateCabinet';
import { Employees } from 'pages/Employees/Employees';
import LegalProfile from 'pages/LegalProfile';
import Customers from 'pages/Customers';
import CustomerDetails from 'pages/CustomerDetails';
import ClaimsToPayments from 'pages/ClaimsToPayments';

const policyRoutes: RouteObject[] = [
  {
    path: baseRoutes.policies.index,
    element: <Policies />,
  },
  {
    path: baseRoutes.policies.auto,
    element: <PolicyPages.AutoList />,
  },
  {
    path: baseRoutes.policies.auto + '/:id',
    element: <PolicyPages.AutoItem />,
  },
  {
    path: baseRoutes.policies.auto + '/:id' + '/payment',
    element: <AutoForm />,
  },
  {
    path: baseRoutes.policies.dms,
    element: <PolicyPages.DMSList />,
  },
  {
    path: baseRoutes.policies.dms + '/:id',
    element: <PolicyPages.DmsItem />,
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
const paymentsRoutes: RouteObject[] = [
  {
    path: baseRoutes.payouts.index,
    element: <Payments />,
  },
  {
    path: baseRoutes.payouts.auto,
    element: <PaymentsPages.AutoList />,
  },
  {
    path: baseRoutes.payouts.dms,
    element: <PaymentsPages.DMSList />,
  },
  {
    path: baseRoutes.payouts.risks,
    element: <PaymentsPages.RiskList />,
  },
  {
    path: baseRoutes.payouts.travel,
    element: <PaymentsPages.TravelList />,
  },
  {
    path: baseRoutes.payouts.property,
    element: <PaymentsPages.PropertyList />,
  },
  {
    path: baseRoutes.payouts.property + '/:id',
    element: <PaymentsPages.PropertyItem />,
  },
  {
    path: baseRoutes.payouts.addPayment,
    element: <PaymentsPages.AddPayment />,
  },
];
const claimsRoutes: RouteObject[] = [
  {
    path: baseRoutes.applications.index,
    element: <Claims />,
  },
  {
    path: baseRoutes.applications.auto,
    element: <PolicyPages.AutoList />,
  },
  {
    path: baseRoutes.applications.auto + '/:id',
    element: <PolicyPages.AutoItem />,
  },
  {
    path: baseRoutes.applications.dms,
    element: <PolicyPages.DMSList />,
  },
  {
    path: baseRoutes.applications.dms + '/:id',
    element: <PolicyPages.DmsItem />,
  },
  {
    path: baseRoutes.applications.risks,
    element: <PolicyPages.RiskList />,
  },
  {
    path: baseRoutes.applications.travel,
    element: <PolicyPages.TravelList />,
  },
  {
    path: baseRoutes.applications.travel + '/:id',
    element: <PolicyPages.TravelItem />,
  },
  {
    path: baseRoutes.applications.property,
    element: <PolicyPages.PropertyList />,
  },
  {
    path: baseRoutes.applications.property + '/:id',
    element: <PolicyPages.PropertyItem />,
  },
];

const routes: RouteObject[] = [
  {
    path: '/',
    Component: Layout,

    children: [
      {
        path: baseRoutes.home,
        element: <PrivateCabinet />,
      },

      ...policyRoutes,
      ...paymentsRoutes,
      ...claimsRoutes,
      {
        path: baseRoutes.payouts.index,
        element: <Payments />,
      },
      {
        path: baseRoutes.notifications,
        element: <Notifications />,
      },
      {
        path: baseRoutes.clients,
        element: <Customers />,
      },
      {
        path: baseRoutes.clients + '/:id',
        element: <CustomerDetails />,
      },
      {
        path: baseRoutes.requests,
        element: <ClaimsToPayments />,
      },
      {
        path: baseRoutes.profile,
        element: <Profile />,
      },
      {
        path: baseRoutes.profileLegal,
        element: <LegalProfile />,
      },
      {
        path: baseRoutes.employees,
        element: <Employees />,
      },
    ],
  },
];

export const router = createBrowserRouter(routes);
export default routes;
