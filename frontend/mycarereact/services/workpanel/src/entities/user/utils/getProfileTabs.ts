import PersonIcon from '@mui/icons-material/Person';
import PhoneIcon from '@mui/icons-material/Phone';
import HomeIcon from '@mui/icons-material/Home';
import AssignmentIcon from '@mui/icons-material/Assignment';
import ApartmentIcon from '@mui/icons-material/Apartment';
import DescriptionIcon from '@mui/icons-material/Description';
import FmdGoodIcon from '@mui/icons-material/FmdGood';
import GroupIcon from '@mui/icons-material/Group';
import CreditCardIcon from '@mui/icons-material/CreditCard';
import BusinessIcon from '@mui/icons-material/Business';
import SettingsIcon from '@mui/icons-material/Settings';

import type { ITabProps } from '@packages/shared/src/components/Tabs';

export const profileTabs: ITabProps[] = [
  { icon: PersonIcon, title: 'Личные данные', to: 'personal_data' },
  { icon: AssignmentIcon, title: 'Паспортные данные', to: 'passport_data' },
  { icon: BusinessIcon, title: 'Адрес офиса', to: 'office_address' },
  { icon: PhoneIcon, title: 'Контактные данные', to: 'contacts' },
  { icon: SettingsIcon, title: 'Настройки', to: 'settings' },
];

export const companyTabs: ITabProps[] = [
  { icon: ApartmentIcon, title: 'Данные компании', to: 'company_data' },
  { icon: DescriptionIcon, title: 'Документ-основание', to: 'basis_document' },
  { icon: HomeIcon, title: 'Юр. адрес', to: 'legal_address' },
  { icon: PersonIcon, title: 'Личные данные', to: 'personal_data' },
  { icon: AssignmentIcon, title: 'Паспортные данные', to: 'passport_data' },
  { icon: BusinessIcon, title: 'Адрес офиса', to: 'office_address' },
];

export const customerTabs: ITabProps[] = [
  { icon: ApartmentIcon, title: 'Данные компании', to: 'company_data' },
  { icon: FmdGoodIcon, title: 'Адрес офиса', to: 'legal_address' },
  { icon: DescriptionIcon, title: 'Документы', to: 'basis_document' },
  { icon: PersonIcon, title: 'Личные данные', to: 'personal_data' },
  { icon: PhoneIcon, title: 'Контактные данные', to: 'contacts' },
  { icon: CreditCardIcon, title: 'Паспортные данные', to: 'passport_data' },
  { icon: GroupIcon, title: 'Сотрудники компании', to: 'employees' },
];
