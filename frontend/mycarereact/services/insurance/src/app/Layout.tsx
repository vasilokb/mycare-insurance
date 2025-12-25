import { FC, useMemo } from 'react';
import { Outlet, useLocation } from 'react-router-dom';
import { Box } from '@mui/material';
import { MaterialProvider, ModeProvider } from '@packages/shared/src/providers';

import { BreadcrumbsElement } from 'shared/ui/Breadcrumbs/BreadcrumbsElement';
import { BREADCRUMBS } from 'shared/consts';

import styles from './Layout.module.scss';

interface IBreadcrumLink {
  text: string;
  to: string;
}
console.log('Insurince  Layout module');

export const Layout: FC = () => {
  console.log('Insurince  Layout component');
  // const location = useLocation();

  // const links: IBreadcrumLink[] = useMemo(() => {
  //   const availablePaths = ['dms', 'travel', 'car'];
  //     console.log('Insurince  Layout - BreadcrumbsElement component');

  //   for (const path of availablePaths) {
  //     if (location.pathname.includes(path)) {
  //       const link = BREADCRUMBS[path.toUpperCase() as keyof typeof BREADCRUMBS];
  //       return location.pathname.endsWith(path) ? [link[0]] : link;
  //     }
  //   }
  //   return [];
  // }, [location]);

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
          bgcolor='background.default'
          color='text.primary'
        >
          <BreadcrumbsElement links={links} />
          <Outlet />
        </Box>
      </MaterialProvider>
    </ModeProvider>
  );
};
