import { NavBar } from 'components/Navigation/NavBar';
import styles from './App.module.scss';
import { Box } from '@mui/material';
import { TopMenu } from 'components/TopMenu/TopMenu';
import { AnimatePresence, motion } from 'framer-motion';
import { useHiddenMenu } from 'shared/hooks/useHiddenMenu';
import { useEffect, useState } from 'react';
import { navLinksDataForCorporateClient, navLinksDataForPrivateClient } from 'shared/const';
import { DrawerMenu } from 'components/DrawerNav/DrawerNav';

const Header = () => {
  const hidden = useHiddenMenu();
  const [isPrivateClient, setPrivateClient] = useState(
    localStorage.getItem('isPrivateClient') === 'true'
  );
  const [open, setOpen] = useState(false);

  const toggleDrawer = (newOpen: boolean) => () => {
    setOpen(newOpen);
  };

  useEffect(() => {
    localStorage.setItem('isPrivateClient', String(isPrivateClient));
  }, [isPrivateClient]);

  return (
    <motion.div
      className={styles.header}
      variants={{
        visible: { y: 0 },
        hidden: { y: '-65px' },
      }}
      animate={hidden ? 'hidden' : 'visible'}
      transition={{ duration: 0.35 }}
    >
      <Box component='header' bgcolor='transparent' color='text.primary' className={styles.header}>
        <TopMenu setPrivateClient={setPrivateClient} isPrivateClient={isPrivateClient} />
        <Box
          sx={{
            display: 'flex',
            justifyContent: 'center',
            bgcolor: 'background.primary',
            height: '65px',
          }}
        >
          {isPrivateClient && (
            <AnimatePresence>
              <motion.div
                className={styles.appBar}
                key='navLinksDataForPrivateClient'
                initial={{ opacity: 0, scaleY: 0 }}
                animate={{ opacity: 1, scaleY: 1 }}
                exit={{ opacity: 0, scaleY: 0 }}
                transition={{ duration: 0.3, type: 'tween', ease: 'easeIn' }}
              >
                <NavBar toggleDrawer={toggleDrawer} navLinksData={navLinksDataForPrivateClient} />
              </motion.div>
            </AnimatePresence>
          )}

          {!isPrivateClient && (
            <AnimatePresence>
              <motion.div
                className={styles.appBar}
                key='navLinksDataForCorporateClient'
                initial={{ opacity: 0, scaleY: 0 }}
                animate={{ opacity: 1, scaleY: 1 }}
                exit={{ opacity: 0, scaleY: 0 }}
                transition={{ duration: 0.3, type: 'tween', ease: 'easeIn' }}
              >
                <NavBar toggleDrawer={toggleDrawer} navLinksData={navLinksDataForCorporateClient} />
              </motion.div>
            </AnimatePresence>
          )}
        </Box>
        <DrawerMenu
          isPrivateClient={isPrivateClient}
          setPrivateClient={setPrivateClient}
          open={open}
          toggleDrawer={toggleDrawer}
        />
      </Box>
    </motion.div>
  );
};

export default Header;
