import { Box, Typography } from '@mui/material';
import { AnimatePresence, motion } from 'framer-motion';
import { FC, useState } from 'react';

import TabList from '@packages/shared/src/components/Tabs';
import { claimTabs } from '../../shared/utils/getClaimsTabs';
import AutoList from './tabs/AutoList';
import DmsList from './tabs/DmsList';
import PropertyList from './tabs/PropertyList';
import RiskList from './tabs/RiskList';
import TravelList from './tabs/TravelList';

const motionProps = {
  initial: { x: -200, opacity: 0 },
  exit: { x: 400, opacity: 0 },
  animate: { x: 0, opacity: 1 },
  transition: { type: 'spring', duration: 0.6 },
};

const tabComponents: Record<string, FC> = {
  auto: AutoList,
  dms: DmsList,
  property: PropertyList,
  travel: TravelList,
  risks: RiskList,
};

const Policies: FC = () => {
  const [activeTab, setActiveTab] = useState(claimTabs[0]?.to);
  const CurrentComponent = tabComponents[activeTab] || null;

  return (
    <Box
      sx={{
        width: '100%',
        maxWidth: '100%',
        px: { xs: 1, md: 1.5 },
        mx: 0,
        overflowX: 'hidden',
        boxSizing: 'border-box',
      }}
    >
      <Typography variant='h4'>Полисы</Typography>
      <Typography variant='subtitle1' color='primary' sx={{ mb: 2 }}>
        Управление страховыми полисами
      </Typography>
      <TabList activeTab={activeTab} setActiveTab={setActiveTab} tabs={claimTabs} />
      <br />
      <Box sx={{ width: '100%' }}>
        <AnimatePresence mode='popLayout'>
          {CurrentComponent && (
            <motion.div {...motionProps} key={activeTab}>
              <CurrentComponent />
            </motion.div>
          )}
        </AnimatePresence>
      </Box>
    </Box>
  );
};

export default Policies;
