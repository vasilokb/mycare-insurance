import { App } from 'app/App';
import { AdminPanel } from 'pages/AdminPanel/AdminPanel';
import { NewsPage } from 'pages/News/NewsPage';
import { AddingOffice } from 'pages/Offices/AddingOffice';
import { createBrowserRouter } from 'react-router-dom';
import { adminPanelRoutes } from 'shared/utils/routes/adminPanel';
import { ApplicationsIndividuals } from 'pages/Contracts/page/ApplicationsIndividuals';
import { Contract } from 'pages/Contracts/components/Contract';
import { RegistrationForm } from 'pages/Contracts/components/RegistrationForm';
import { ChangesOfficesPage } from 'pages/Offices/СhangesOffices/ChangesOfficesPage';
import { OfficeChangePage } from 'pages/Offices/СhangesOffices/OfficeChangePage';
import { ReviewsPage } from 'pages/Reviews/ReviewsPage';
import { Profile } from 'pages/Profile/Profile';
import { UserManagement } from 'pages/UserManagement/UserManagement';
import { Offices } from 'pages/Offices/Offices';
import { Vacancies } from 'pages/Vacancies/Vacancies';
import { AddingVacancy } from 'pages/Vacancies/AddingVacancy';
import { EditingVacancy } from 'pages/Vacancies/EditingVacancy';
import AdminLogin from '../../src/components/AdminLogin';
import { ProtectedRoute } from './ProtectedRoute';

export const routes = [
  {
    path: '/',
    Component: App,
    children: [
      {
        path: adminPanelRoutes.login,
        Component: AdminLogin,
      },
      {
        element: <ProtectedRoute />,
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
            path: adminPanelRoutes.addingOffice,
            Component: AddingOffice,
          },
          {
            path: adminPanelRoutes.offices,
            Component: Offices,
          },
          {
            path: adminPanelRoutes.vacancies,
            Component: Vacancies,
          },
          {
            path: adminPanelRoutes.addingVacancy,
            Component: AddingVacancy,
          },
          {
            path: `${adminPanelRoutes.editingVacancy}/:id`,
            Component: EditingVacancy,
          },
          {
            path: adminPanelRoutes.changesOffices,
            Component: ChangesOfficesPage,
          },
          {
            path: adminPanelRoutes.userManagementPage,
            Component: UserManagement,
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
        ],
      },
    ],
  },
];

export const router = createBrowserRouter(routes);

export default routes;
