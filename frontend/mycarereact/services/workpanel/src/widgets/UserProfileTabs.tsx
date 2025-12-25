import { FC } from 'react';
import { Box } from '@mui/material';
import { AnimatePresence, motion } from 'framer-motion';

import TabList from '@packages/shared/src/components/Tabs';
import { profileTabs } from '../entities/user';
import UserPersonalInfo from '../features/tabs/UserPersonalInfo';
import UserPassportInfo from '../features/tabs/UserPassportInfo';
import UserAddressInfo from '../features/tabs/UserAddressInfo';
import UserContactInfo from '../features/tabs/UserContactInfo';
import UserSettingsInfo from '../features/tabs/UserSettingsInfo';

const motionProps = {
  initial: { x: -200, opacity: 0 },
  exit: { x: 400, opacity: 0 },
  animate: { x: 0, opacity: 1 },
  transition: { type: 'spring', duration: 0.6 },
};

interface IUserProfileTabsProps {
  isEditMode?: boolean;
  activeTab: string;
  setActiveTab: (tab: string) => void;
}

const UserProfileTabs: FC<IUserProfileTabsProps> = ({
  isEditMode = false,
  activeTab,
  setActiveTab,
}) => {
  return (
    <>
      <TabList activeTab={activeTab} setActiveTab={setActiveTab} tabs={profileTabs} />

      <br />

      <Box sx={{ width: '100%' }}>
        <AnimatePresence mode='popLayout'>
          {activeTab === profileTabs[0].to && (
            <motion.div {...motionProps} key='UserPersonalInfo'>
              <UserPersonalInfo isEditMode={isEditMode} />
            </motion.div>
          )}
          {activeTab === profileTabs[1].to && (
            <motion.div {...motionProps} key='UserPassportInfo'>
              <UserPassportInfo isEditMode={isEditMode} />
            </motion.div>
          )}
          {activeTab === profileTabs[2].to && (
            <motion.div {...motionProps} key='UserAddressInfo'>
              <UserAddressInfo isEditMode={isEditMode} />
            </motion.div>
          )}
          {activeTab === profileTabs[3].to && (
            <motion.div {...motionProps} key='UserContactInfo'>
              <UserContactInfo isEditMode={isEditMode} />
            </motion.div>
          )}
          {activeTab === profileTabs[4].to && (
            <motion.div {...motionProps} key='UserSettingsInfo'>
              <UserSettingsInfo />
            </motion.div>
          )}
        </AnimatePresence>
      </Box>
    </>
  );
};

export default UserProfileTabs;

