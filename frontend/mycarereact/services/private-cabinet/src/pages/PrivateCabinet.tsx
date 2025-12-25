import { FC } from 'react';
import { Grid } from '@mui/material';
import HealthAndSafetyIcon from '@mui/icons-material/HealthAndSafety';
import PersonIcon from '@mui/icons-material/Person';
import LocalAtmIcon from '@mui/icons-material/LocalAtm';
import NotificationsIcon from '@mui/icons-material/Notifications';
import PersonAddIcon from '@mui/icons-material/PersonAdd';

import { routes } from 'shared/routes';
import ServiceItem, { ITabProps } from 'shared/ui/ServiceItem';

const links: ITabProps[] = [
  { title: 'Профиль', to: routes.profile, icon: PersonIcon },
  { title: 'Юр лицо', to: routes.profileLegal, icon: PersonIcon },
  { title: 'Сотрудники', to: routes.employees, icon: PersonAddIcon },
  { title: 'Мои полисы', to: routes.policies.index, icon: HealthAndSafetyIcon },
  { title: 'Платежи', to: routes.payouts.index, icon: LocalAtmIcon },
  { title: 'Уведомления', to: routes.notifications, icon: NotificationsIcon },
];

const PrivateCabinet: FC = () => {
  return (
    <Grid container gap={2} alignItems='center' flexWrap='wrap'>
      {links.map((link) => (
        <ServiceItem key={link.to} {...link} />
      ))}
    </Grid>
  );
};

export default PrivateCabinet;
