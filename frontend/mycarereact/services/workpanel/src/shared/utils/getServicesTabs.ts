import { routes, TTabRoute } from '../../shared/routes';
import { ITabProps } from '../../shared/ui';

import GppMaybeSharpIcon from '@mui/icons-material/GppMaybeSharp';
import HealthAndSafetyIcon from '@mui/icons-material/HealthAndSafety';
import LocalAirportIcon from '@mui/icons-material/LocalAirport';
import MapsHomeWorkIcon from '@mui/icons-material/MapsHomeWork';
import TimeToLeaveIcon from '@mui/icons-material/TimeToLeave';

export const getServicesTabs = (
  route: TTabRoute,
  params: string = '',
  additionalTabs: ITabProps[] = []
) => {
  const tabs: ITabProps[] = [
    {
      icon: TimeToLeaveIcon,
      title: 'Авто',
      to: routes?.[route].auto + params,
    },
    {
      icon: HealthAndSafetyIcon,
      title: 'Здоровье',
      to: routes?.[route].dms + params,
    },
    {
      icon: MapsHomeWorkIcon,
      title: 'Недвижимость',
      to: routes?.[route].property + params,
    },
    {
      icon: LocalAirportIcon,
      title: 'Путешествия',
      to: routes?.[route].travel + params,
    },
    {
      icon: GppMaybeSharpIcon,
      title: 'Риски',
      to: routes?.[route].risks + params,
    },
  ];

  return [...tabs, ...additionalTabs];
};
