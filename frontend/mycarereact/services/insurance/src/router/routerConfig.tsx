import { App } from 'app/App';
import { Layout } from 'app/Layout';
import { Aviation } from 'pages/Aviation';
import { AviationForm } from 'pages/Aviation/Form/AviationForm';
import { DMSApplicationFilling, DMSPromo } from 'pages/DMS';
import { FlatPage } from 'pages/Flat/FlatPage';
import { FlatForm } from 'pages/Flat/Form/FlatForm';
import { House } from 'pages/House';
import { HouseForm } from 'pages/House/Form/HouseForm';
import { TravelPromo } from 'pages/Travel';
import { AutoPage } from 'pages/Travel/AutoPage';
import { AutoPageForm } from 'pages/Travel/AutoPage/Form/AutoPageForm';
import { TravelForm } from 'pages/Travel/pages/TravelForm';
import { ModalProvider } from 'providers/ModalProvider';
import { createBrowserRouter } from 'react-router-dom';
import { insuranceRoutes } from 'shared/utils/routes/insurance';

const testObj = { testHose: House };

export const routes = [
  {
    path: '/',
    Component: App,
    children: [
      {
        path: '/insurance',
        Component: Layout,
        children: [
          {
            path: insuranceRoutes.property.house.promo,
            Component: testObj.testHose,
          },
          // {
          //   path: insuranceRoutes.property.house.form,
          //   element: <HouseForm />,
          // },
          {
            path: insuranceRoutes.health.dms.promo,
            Component: DMSPromo,
          },
          // {
          //   path: insuranceRoutes.health.dms.form,
          //   element: (
          //     <ModalProvider>
          //       <DMSApplicationFilling />
          //     </ModalProvider>
          //   ),
          // },
          {
            path: insuranceRoutes.travel.promo,
            element: (
              <ModalProvider>
                <TravelPromo />
              </ModalProvider>
            ),
          },
          // {
          //   path: insuranceRoutes.travel.form,
          //   element: <TravelForm />,
          // },
          {
            path: insuranceRoutes.travel.car.promo,
            element: <AutoPage />,
          },
          // {
          //   path: insuranceRoutes.travel.car.form,
          //   element: <AutoPageForm />,
          // },
          {
            path: insuranceRoutes.property.flat.promo,
            element: <FlatPage />,
          },
          // {
          //   path: insuranceRoutes.property.flat.form,
          //   element: <FlatForm />,
          // },
          {
            path: insuranceRoutes.aviation.avia,
            Component: Aviation,
          },
          // {
          //   path: insuranceRoutes.aviation.form,
          //   Component: AviationForm,
          // },
        ],
      },
    ],
  },
];

export const router = createBrowserRouter(routes);

export default routes;
