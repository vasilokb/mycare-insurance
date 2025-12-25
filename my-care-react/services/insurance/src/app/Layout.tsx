import { Outlet, useLocation } from 'react-router-dom';
import styles from './Layout.module.scss';
import { Box } from '@mui/material';
import { MaterialProvider } from 'providers/MaterialProvider';
import { ModeProvider } from 'providers/ModeProvider';
import { BreadcrumbsElement } from 'shared/ui/Breadcrumbs/BreadcrumbsElement';
import { BREADCRUMBS } from 'shared/consts';

export const Layout = () => {
  const location = useLocation();
  let links: { text: string; to: string }[] = [];

  if (location.pathname.includes('dms')) {
    links = location.pathname.endsWith('dms')
      ? BREADCRUMBS.DMS.slice(0, BREADCRUMBS.DMS.length - 1)
      : BREADCRUMBS.DMS;
  }

  if (location.pathname.includes('travel')) {
    links = location.pathname.endsWith('travel')
      ? BREADCRUMBS.TRAVEL.slice(0, BREADCRUMBS.DMS.length - 1)
      : BREADCRUMBS.TRAVEL;
  }
  if (location.pathname.includes('car')) {
    links = location.pathname.endsWith('car')
      ? BREADCRUMBS.CAR.slice(0, BREADCRUMBS.DMS.length - 1)
      : BREADCRUMBS.CAR;
  }
  return (
    <ModeProvider>
      <MaterialProvider>
        <Box
          className={styles.containerInsurance}
          bgcolor="background.default"
          color="text.primary"
          component="div"
        >
          <BreadcrumbsElement links={links} />
          <Outlet />
        </Box>
      </MaterialProvider>
    </ModeProvider>
  );
};
