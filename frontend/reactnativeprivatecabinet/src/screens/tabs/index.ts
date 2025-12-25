import Insurances from './Insurances';
import Home from './Home';
import Profile from './Profile';
import Agreements from './Agreements';
import Claims from './Claims';
import { TRouteName } from '@/shared/types';

export const Tabs = { Home, Profile, Agreements, Claims, Insurances };

interface ITabList {
  icon: string;
  route: string;
  name: TRouteName;
}

export const tabList: ITabList[] = [
  { icon: 'home', name: 'Home', route: 'Главная' },
  { icon: 'person', name: 'Profile', route: 'Профиль' },
  { icon: 'post-add', name: 'Insurances', route: 'Заявки' },
  { icon: 'health-and-safety', name: 'Agreements', route: 'Полисы' },
  { icon: 'local-atm', name: 'Claims', route: 'Выплаты' },
];
