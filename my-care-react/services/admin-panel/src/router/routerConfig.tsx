import { App } from 'app/App';
import { AdminPanel } from 'pages/AdminPanel/AdminPanel';
import { NewsPage } from 'pages/News/NewsPage';
import { OfficesPage } from 'pages/Offices/OfficesPage';
import { createBrowserRouter } from 'react-router-dom';
import { adminPanelRoutes } from 'shared/utils/routes/adminPanel';
// import { ContractsPage } from 'pages/Contracts/ContractsPage';
import { ApplicationsIndividuals } from 'pages/Contracts/page/ApplicationsIndividuals';
// import { ApplicationsLegalEntities } from 'pages/Contracts/page/ApplicationsLegalEntities';
// import { AgreementIndividuals } from 'pages/Contracts/page/AgreementIndividuals';
// import { AgreementLegalEntities } from 'pages/Contracts/page/AgreementLegalEntities';
import { Contract } from 'pages/Contracts/components/Contract';
import { RegistrationForm } from 'pages/Contracts/components/RegistrationForm';
import { ChangesOfficesPage } from 'pages/Offices/СhangesOffices/ChangesOfficesPage';
import { OfficeChangePage } from 'pages/Offices/СhangesOffices/OfficeChangePage';
import { ReviewsPage } from 'pages/Reviews/ReviewsPage';
import { Profile } from 'pages/Profile/Profile';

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
        path: adminPanelRoutes.reviewsPage,
        Component: ReviewsPage,
      },
      {
        path: adminPanelRoutes.profilePage,
        Component: Profile,
      },
      {
        path: adminPanelRoutes.newsPage,
        Component: NewsPage,
      },
      {
        path: adminPanelRoutes.officesPage,
        Component: OfficesPage,
      },
      {
        path: adminPanelRoutes.changesOffices,
        Component: ChangesOfficesPage,
      },
      {
        path: `${adminPanelRoutes.changesOffice}:idoffice`,
        Component: OfficeChangePage,
      },
      {
        path: adminPanelRoutes.applicationIndividuals,
        Component: ApplicationsIndividuals,
      },
      {
        path: `${adminPanelRoutes.applicationAviation}`,
        Component: RegistrationForm,
      },
      {
        path: `${adminPanelRoutes.applicationTravel}`,
        Component: RegistrationForm,
      },
      {
        path: `${adminPanelRoutes.applicationAuto}`,
        Component: RegistrationForm,
      },
      {
        path: adminPanelRoutes.contract,
        Component: Contract,
      },
      // {
      //   path: adminPanelRoutes.contract,
      //   Component: ContractsPage,
      //   children: [
      //     {
      //       path: adminPanelRoutes.aplication.legalentities,
      //       Component: ApplicationsLegalEntities,
      //     },
      //     {
      //       path: adminPanelRoutes.aplication.agreementindividuals,
      //       Component: AgreementIndividuals,
      //     },
      //     {
      //       path: adminPanelRoutes.aplication.agreementlegalentities,
      //       Component: AgreementLegalEntities,
      //     },
      //   ],
      // },
    ],
  },
];

export const router = createBrowserRouter(routes);

export default routes;
