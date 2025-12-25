import HealthAndSafetyIcon from '@mui/icons-material/HealthAndSafety';
import AccountCircleIcon from '@mui/icons-material/AccountCircle';
import { PersonalRoutes } from './routeTypes';

export const personalRoutes: PersonalRoutes = {
  policies: {
    path: '/policies',
    label: 'Полисы',
    Icon: HealthAndSafetyIcon,
    tabs: [
      {
        label: 'Страховые полисы',
        tab: 'confirmed',
      },
      {
        label: 'Заявки на страхование',
        tab: 'applications',
      },
      {
        label: 'Заявки на выплаты',
        tab: 'payments',
      },
    ],
  },
  profile: {
    path: '/profile',
    label: 'Профиль',
    Icon: AccountCircleIcon,
  },
};
