import { Breadcrumbs, Link } from '@mui/material';
import { hostRoutes } from 'shared/routes/host';

export const Breads = () => {
  return (
    <Breadcrumbs aria-label='breadcrumb' style={{ marginTop: '20px' }}>
      <Link color='inherit' href='/'>
        Главная
      </Link>
      <Link color='inherit' href={hostRoutes.aboutCompany}>
        О компании
      </Link>
    </Breadcrumbs>
  );
};
