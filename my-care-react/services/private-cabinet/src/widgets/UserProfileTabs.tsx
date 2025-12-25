import { FC, useState } from 'react';
import { Box } from '@mui/material';
import { AnimatePresence, motion } from 'framer-motion';

import { TabList } from 'shared/ui';
import { UserAddressInfo, UserContactInfo, UserPassportInfo, UserPersonalInfo } from 'features';
import { profileTabs } from 'entities/user';

const motionProps = {
  initial: { x: -200, opacity: 0 },
  exit: { x: 400, opacity: 0 },
  animate: { x: 0, opacity: 1 },
  transition: { type: 'spring', duration: 0.6 },
};

const UserProfileTabs: FC = () => {
  const [activeTab, setActiveTab] = useState(profileTabs[0]?.to);

  return (
    <>
      <TabList activeTab={activeTab} setActiveTab={setActiveTab} tabs={profileTabs} />

      <br />

      <Box sx={{ maxWidth: 'max-content' }}>
        <AnimatePresence mode="popLayout">
          {activeTab === profileTabs[0].to && (
            <motion.div {...motionProps} key="UserPersonalInfo">
              <UserPersonalInfo />
            </motion.div>
          )}
          {activeTab === profileTabs[1].to && (
            <motion.div {...motionProps} key="UserPassportInfo">
              <UserPassportInfo />
            </motion.div>
          )}
          {activeTab === profileTabs[2].to && (
            <motion.div {...motionProps} key="UserAddressInfo">
              <UserAddressInfo />
            </motion.div>
          )}
          {activeTab === profileTabs[3].to && (
            <motion.div {...motionProps} key="UserContactInfo">
              <UserContactInfo />
            </motion.div>
          )}
        </AnimatePresence>
      </Box>
    </>
  );
};

export default UserProfileTabs;
