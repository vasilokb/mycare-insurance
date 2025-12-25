import AirplanemodeActiveIcon from '@mui/icons-material/AirplanemodeActive';
import DirectionsCarIcon from '@mui/icons-material/DirectionsCar';
import GppMaybeIcon from '@mui/icons-material/GppMaybe';
import HealthAndSafetyIcon from '@mui/icons-material/HealthAndSafety';
import MapsHomeWorkIcon from '@mui/icons-material/MapsHomeWork';

import { ITabProps } from 'shared/ui';

export const claimTabs: ITabProps[] = [
  { icon: DirectionsCarIcon, title: 'Авто', to: 'auto' },
  { icon: HealthAndSafetyIcon, title: 'Здоровье', to: 'dms' },
  { icon: MapsHomeWorkIcon, title: 'Недвижимость', to: 'property' },
  { icon: AirplanemodeActiveIcon, title: 'Путешествия', to: 'travel' },
  { icon: GppMaybeIcon, title: 'Риски', to: 'risks' },
];
