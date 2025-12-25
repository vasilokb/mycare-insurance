import { Layout } from 'app/Layout';
import { createBrowserRouter } from 'react-router-dom';
import insuranceRoutes from 'insurance/Router';
import privateCabinetRoutes from 'privateCabinet/Router';
import authRoutes from 'auth/Router';
import corporateInsuranceRoutes from 'corporateInsurance/Router';
import adminPanelRoutes from 'adminPanel/Router';

import { Home } from 'pages/Home';
import { NotFound } from 'pages/NotFound';
import { ErrorPage } from 'pages/ErrorPage/ErrorPage';
import { hostRoutes } from 'utils/routes/host';
import { MapOffices } from 'pages/Map';
import { Review } from 'pages/Reviews/Reviews';
import { News } from 'pages/News/News';
import { SingleNews } from 'pages/News/components/SingleNews/SingleNews';
import { Suspense } from 'react';
import { PageSkeleton } from 'widgets/PageSkeleton/PageSkeleton';
import { Vacancies } from 'pages/Vacancies/Vacancies';
import { AboutCompany } from 'pages/AboutCompany/AboutCompany';
export const router = createBrowserRouter([
  {
    path: '/',
    element: (
      <Suspense fallback={<PageSkeleton />}>
        <Layout />
      </Suspense>
    ),
    errorElement: <ErrorPage />,
    children: [
      {
        index: true,
        Component: Home,
        errorElement: <ErrorPage />,
      },
      {
        path: hostRoutes.map,
        Component: MapOffices,
        errorElement: <ErrorPage />,
      },
      {
        path: hostRoutes.reviews,
        Component: Review,
        errorElement: <ErrorPage />,
      },
      {
        path: hostRoutes.news,
        Component: News,
        errorElement: <ErrorPage />,
      },
      {
        path: `${hostRoutes.news}/:news_id`,
        element: <SingleNews />,
      },
      {
        path: hostRoutes.vacancies,
        Component: Vacancies,
        errorElement: <ErrorPage />,
      },
      {
        path: hostRoutes.aboutCompany,
        Component: AboutCompany,
        errorElement: <ErrorPage />,
      },
      ...insuranceRoutes,
      ...privateCabinetRoutes,
      ...authRoutes,
      ...corporateInsuranceRoutes,
      ...adminPanelRoutes,
    ],
  },
  {
    path: '*',
    Component: NotFound,
  },
]);
