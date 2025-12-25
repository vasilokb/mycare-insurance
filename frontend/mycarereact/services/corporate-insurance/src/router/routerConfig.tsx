import { createBrowserRouter } from 'react-router-dom';
import { insuranceRoutes } from 'router/routes';
import { RootLayout } from 'widgets/RootLayout';

import { RisksPromo } from 'pages/risksPromo';
import { ModalProvider } from 'shared/providers/ModalProvider';
import { Ciw } from 'pages/ciw';
import { Cargo } from 'pages/cargo';
import { Buildings } from 'pages/buildings';
import { CommercialProperty } from 'pages/commercialProperty';

export const routes = [
  {
    path: '/',
    Component: RootLayout,
    children: [
      {
        path: insuranceRoutes.risks.promo,
        Component: RisksPromo.Page,
      },
      {
        path: insuranceRoutes.risks.form,
        element: (
          <ModalProvider>
            <RisksPromo.Form />
          </ModalProvider>
        ),
      },
      {
        path: insuranceRoutes.corporateRisk.constructionInstallationWork.page,
        Component: Ciw.Page,
      },
      {
        path: insuranceRoutes.corporateRisk.constructionInstallationWork.form,
        element: (
          <ModalProvider>
            <Ciw.Form />
          </ModalProvider>
        ),
      },
      {
        path: insuranceRoutes.corporateRisk.insuranceCargo.page,
        Component: Cargo.Page,
      },
      {
        path: insuranceRoutes.corporateRisk.insuranceCargo.form,
        element: (
          <ModalProvider>
            <Cargo.Form />
          </ModalProvider>
        ),
      },
      {
        path: insuranceRoutes.realProperties.buildings.page,
        Component: Buildings.Page,
      },
      {
        path: insuranceRoutes.realProperties.buildings.form,
        element: (
          <ModalProvider>
            <Buildings.Form />
          </ModalProvider>
        ),
      },
      {
        path: insuranceRoutes.realProperties.commercial.page,
        Component: CommercialProperty.Page,
      },
      {
        path: insuranceRoutes.realProperties.commercial.form,
        element: (
          <ModalProvider>
            <CommercialProperty.Form />
          </ModalProvider>
        ),
      },
    ],
  },
];

export const router = createBrowserRouter(routes);

export default routes;
