import { createBrowserRouter } from 'react-router-dom';
import { insuranceRoutes } from 'shared/utils/routes/insurance';
import { App } from 'app/App';
import { FinancialRisksApplicationFilling, FinancialRisksPromo } from 'pages/FinancialRisks';
import { ModalProvider } from 'providers/ModalProvider';
import { ConstructionInstallationPage } from 'pages/CorporateRisks/ConstructionInstallationWorks/ConstructionInstallationPage';
import { ConstructionInstallationForm } from 'pages/CorporateRisks/ConstructionInstallationWorks/Form/ConstructionInstallationForm';
import { InsuranceCargoMainPage } from 'pages/CorporateRisks/InsuranceCargo/InsuranceCargoMainPage';
import { InsuranceCargoForm } from 'pages/CorporateRisks/InsuranceCargo/Form/InsuranceCargoForm';
import { InsuranceBuildings } from 'pages/RealProperties/Buildings/InsuranceBuildings';
import { InsuranceBuildingsForm } from 'pages/RealProperties/Buildings/Form/InsuranceBuildingsForm';
import { CommercialPage } from 'pages/RealProperties/Commercial/CommercialPage';
import { InsuranceCommercialForm } from 'pages/RealProperties/Commercial/Form/InsuranceCommercialForm';

export const routes = [
  {
    path: '/',
    Component: App,
    children: [
      {
        path: insuranceRoutes.risks.promo,
        Component: FinancialRisksPromo,
      },
      {
        path: insuranceRoutes.risks.form,
        element: (
          <ModalProvider>
            <FinancialRisksApplicationFilling />
          </ModalProvider>
        ),
      },
      {
        path: insuranceRoutes.corporateRisk.constructionInstallationWork.page,
        Component: ConstructionInstallationPage,
      },
      {
        path: insuranceRoutes.corporateRisk.constructionInstallationWork.form,
        element: (
          <ModalProvider>
            <ConstructionInstallationForm />
          </ModalProvider>
        ),
      },
      {
        path: insuranceRoutes.corporateRisk.insuranceCargo.page,
        Component: InsuranceCargoMainPage,
      },
      {
        path: insuranceRoutes.corporateRisk.insuranceCargo.form,
        element: (
          <ModalProvider>
            <InsuranceCargoForm />
          </ModalProvider>
        ),
      },
      {
        path: insuranceRoutes.realProperties.buildings.page,
        Component: InsuranceBuildings,
      },
      {
        path: insuranceRoutes.realProperties.buildings.form,
        element: (
          <ModalProvider>
            <InsuranceBuildingsForm />
          </ModalProvider>
        ),
      },
      {
        path: insuranceRoutes.realProperties.commercial.page,
        Component: CommercialPage,
      },
      {
        path: insuranceRoutes.realProperties.commercial.form,
        element: (
          <ModalProvider>
            <InsuranceCommercialForm />
          </ModalProvider>
        ),
      },
    ],
  },
];

export const router = createBrowserRouter(routes);

export default routes;
