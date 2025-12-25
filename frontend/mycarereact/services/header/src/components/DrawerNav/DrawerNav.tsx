import { FC } from 'react';
import { Drawer, IconButton } from '@mui/material';
import { AnimatePresence, motion } from 'framer-motion';

import CloseIcon from '@mui/icons-material/Close';

import { DrawerNavList } from './components/DrawerNavList/DrawerNavList';
import { navLinksDataForCorporateClient, navLinksDataForPrivateClient } from 'shared/const';
import ClientsButtons from 'components/ClientsButtons';

import styles from './DrawerNav.module.scss';

interface Props {
  open: boolean;
  toggleDrawer: (newOpen: boolean) => () => void;
  setPrivateClient: React.Dispatch<React.SetStateAction<boolean>>;
  isPrivateClient: boolean;
}

const motionDivProps = {
  className: styles.motionWrapper,
  initial: { opacity: 0, scaleX: 0 },
  animate: { opacity: 1, scaleX: 1 },
  exit: { opacity: 0, scaleX: 0 },
  transition: { duration: 0.3, type: 'tween', ease: 'easeIn' },
};

export const DrawerMenu: FC<Props> = ({
  open,
  toggleDrawer,
  setPrivateClient,
  isPrivateClient,
}) => {
  return (
    <Drawer
      PaperProps={{ classes: { root: styles.drawerPaper } }}
      sx={{ background: 'background.default', position: 'relative' }}
      open={open}
      onClose={toggleDrawer(false)}
    >
      <div className={styles.topButtonsWrapper}>
        <ClientsButtons
          direction='column'
          isPrivateClient={isPrivateClient}
          setPrivateClient={setPrivateClient}
        />
      </div>
      <AnimatePresence mode='popLayout'>
        {!isPrivateClient ? (
          <motion.div key='navLinksDataForCorporateClient' {...motionDivProps}>
            <DrawerNavList navLinksData={navLinksDataForCorporateClient} />
          </motion.div>
        ) : (
          <motion.div key='navLinksDataForPrivateClient' {...motionDivProps}>
            <DrawerNavList navLinksData={navLinksDataForPrivateClient} />
          </motion.div>
        )}
      </AnimatePresence>
      <IconButton
        onClick={toggleDrawer(false)}
        className={styles.closeButton}
        aria-label='delete'
        color='primary'
      >
        <CloseIcon />
      </IconButton>
    </Drawer>
  );
};
