import { Outlet } from 'react-router-dom';
import styles from './Layout.module.scss';
// eslint-disable-next-line @typescript-eslint/ban-ts-comment
// @ts-expect-error
import Header from 'header/Header';
import { Footer } from 'widgets/Footer/Footer';
import { Box } from '@mui/material';
import { AnimatePresence } from 'framer-motion';

export const Layout = () => {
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
