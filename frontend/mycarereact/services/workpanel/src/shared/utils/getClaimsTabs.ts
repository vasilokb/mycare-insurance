import AirplanemodeActiveIcon from '@mui/icons-material/AirplanemodeActive';
import DirectionsCarIcon from '@mui/icons-material/DirectionsCar';
import GppMaybeIcon from '@mui/icons-material/GppMaybe';
import HealthAndSafetyIcon from '@mui/icons-material/HealthAndSafety';
import MapsHomeWorkIcon from '@mui/icons-material/MapsHomeWork';

import type { ITabProps } from '@packages/shared/src/components/Tabs';

export const claimTabs: ITabProps[] = [
  { icon: DirectionsCarIcon, title: 'Авто', to: 'auto', count: 6 },
  { icon: HealthAndSafetyIcon, title: 'Здоровье', to: 'dms', count: 10 },
  { icon: MapsHomeWorkIcon, title: 'Имущество', to: 'property', count: 0 },
  { icon: AirplanemodeActiveIcon, title: 'Путешествия', to: 'travel', count: 0 },
  { icon: GppMaybeIcon, title: 'Риски', to: 'risks', count: 0 },
];

export default claimTabs;
