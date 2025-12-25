import { Layout } from 'Layout';
import { Policies } from 'pages/Policies';
import { Details } from 'pages/Policies/pages/Details';
import { Profile } from 'pages/Profile';
import { LegalProfile } from 'pages/Profile/components/LegalProfile';
import { type RouteObject, createBrowserRouter } from 'react-router-dom';

const routes: RouteObject[] = [
  {
    path: '/',
    Component: Layout,

    children: [
      {
        path: 'policies',
        element: <Policies />,
      },
      {
        path: 'policies/:id',
        element: <Details />,
      },
      {
        path: 'profile',
        element: <Profile />,
      },
      {
        path: 'profile/legal',
        element: <LegalProfile />,
      },
    ],
  },
];

export const router = createBrowserRouter(routes);

export default routes;
