import { FC } from 'react';
import { Outlet } from 'react-router-dom';
import { Box } from '@mui/material';

import Header from 'header/Header';

import { Footer } from 'widgets/Footer/Footer';
import { AnimatePresence } from 'framer-motion';

import styles from './Layout.module.scss';

export const Layout: FC = () => {
  return (
    <Box bgcolor="background.default" className={styles.layout}>
      <Header />
      <Box
        component="main"
        bgcolor="background.default"
        color="text.primary"
        className={styles.main}
      >
        <AnimatePresence mode="wait">
          <Outlet />
        </AnimatePresence>
      </Box>
      <Footer />
    </Box>
  );
};
