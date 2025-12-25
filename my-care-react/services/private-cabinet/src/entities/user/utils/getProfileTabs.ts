import PersonIcon from '@mui/icons-material/Person';
import PhoneIcon from '@mui/icons-material/Phone';
import HomeIcon from '@mui/icons-material/Home';
import AssignmentIcon from '@mui/icons-material/Assignment';
import ApartmentIcon from '@mui/icons-material/Apartment';
import DescriptionIcon from '@mui/icons-material/Description';

import { ITabProps } from 'shared/ui';

export const profileTabs: ITabProps[] = [
  { icon: PersonIcon, title: 'Личные данные', to: 'personal_data' },
  { icon: AssignmentIcon, title: 'Паспортные данные', to: 'passport_data' },
  { icon: HomeIcon, title: 'Адрес', to: 'address' },
  { icon: PhoneIcon, title: 'Контактные данные', to: 'contacts' },
];

export const companyTabs: ITabProps[] = [
  { icon: ApartmentIcon, title: 'Данные компании', to: 'company_data' },
  { icon: DescriptionIcon, title: 'Документ-основание', to: 'basis_document' },
  { icon: HomeIcon, title: 'Юр. адрес', to: 'legal_address' },
  ...[profileTabs[0], profileTabs[1], profileTabs[3]],
];
