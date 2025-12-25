import { Button, Drawer, IconButton } from '@mui/material';
import styles from './DrawerNav.module.scss';
import { FC } from 'react';
import { DrawerNavList } from './components/DrawerNavList/DrawerNavList';
import { navLinksDataForCorporateClient, navLinksDataForPrivateClient } from 'shared/const';
import DisabledByDefaultIcon from '@mui/icons-material/DisabledByDefault';
import { AnimatePresence, motion } from 'framer-motion';

interface Props {
  open: boolean;
  toggleDrawer: (newOpen: boolean) => () => void;
  setPrivateClient: React.Dispatch<React.SetStateAction<boolean>>;
  isPrivateClient: boolean;
}

export const DrawerMenu: FC<Props> = ({
  open,
  toggleDrawer,
  setPrivateClient,
  isPrivateClient,
}) => {
  const handleUsePrivateNav = () => {
    setPrivateClient(true);
  };

  const handleUseCorporateNav = () => {
    setPrivateClient(false);
  };

  return (
    <Drawer
      PaperProps={{ classes: { root: styles.drawerPaper } }}
      sx={{ background: 'background.default', position: 'relative' }}
      open={open}
      onClose={toggleDrawer(false)}
    >
      <div className={styles.topButtonsWrapper}>
        <Button
          size="medium"
          variant="outlined"
          component="button"
          className={styles.topButton}
          onClick={handleUsePrivateNav}
          disableRipple={true}
          sx={{
            ':hover': {
              backgroundColor: isPrivateClient ? 'background.paper' : 'transparent',
              color: isPrivateClient ? 'primary.light' : 'primary.dark',
            },
            fontSize: '16px',
            textTransform: 'none',
            backgroundColor: isPrivateClient ? 'primary.light' : 'transparent',
            color: isPrivateClient ? 'white' : 'primary.light',
            border: isPrivateClient ? '1px solid white' : '1px solid dark',
            borderRadius: '30px',
          }}
        >
          Частным клиентам
        </Button>
        <Button
          size="medium"
          variant="outlined"
          className={styles.topButton}
          component="button"
          onClick={handleUseCorporateNav}
          disableRipple={true}
          sx={{
            ':hover': {
              backgroundColor: !isPrivateClient ? 'background.paper' : 'transparent',
              color: !isPrivateClient ? 'primary.light' : 'primary.dark',
            },
            fontSize: '16px',
            textTransform: 'none',
            backgroundColor: !isPrivateClient ? 'primary.light' : 'transparent',
            color: !isPrivateClient ? 'white' : 'primary.light',
            border: !isPrivateClient ? '1px solid white' : '1px solid dark',
            borderRadius: '30px',
          }}
        >
          Корпоративным клиентам
        </Button>
      </div>
      {isPrivateClient && (
        <AnimatePresence>
          <motion.div
            className={styles.motionWrapper}
            key="navLinksDataForPrivateClient"
            initial={{ opacity: 0, scaleX: 0 }}
            animate={{ opacity: 1, scaleX: 1 }}
            exit={{ opacity: 0, scaleX: 0 }}
            transition={{ duration: 0.3, type: 'tween', ease: 'easeIn' }}
          >
            <DrawerNavList navLinksData={navLinksDataForPrivateClient} />
          </motion.div>
        </AnimatePresence>
      )}
      {!isPrivateClient && (
        <AnimatePresence>
          <motion.div
            className={styles.motionWrapper}
            key="navLinksDataForCorporateClient"
            initial={{ opacity: 0, scaleX: 0 }}
            animate={{ opacity: 1, scaleX: 1 }}
            exit={{ opacity: 0, scaleX: 0 }}
            transition={{ duration: 0.3, type: 'tween', ease: 'easeIn' }}
          >
            <DrawerNavList navLinksData={navLinksDataForCorporateClient} />
          </motion.div>
        </AnimatePresence>
      )}
      <IconButton
        onClick={toggleDrawer(false)}
        className={styles.closeButton}
        aria-label="delete"
        color="primary"
      >
        <DisabledByDefaultIcon />
      </IconButton>
    </Drawer>
  );
};
