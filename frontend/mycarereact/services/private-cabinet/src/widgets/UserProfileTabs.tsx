import { FC } from 'react';
import { Box } from '@mui/material';
import { AnimatePresence, motion } from 'framer-motion';

import { TabList } from 'shared/ui';
import {
  UserAddressInfo,
  UserContactInfo,
  UserPassportInfo,
  UserPersonalInfo,
  UserSettingsInfo,
} from 'features';
import { profileTabs } from 'entities/user';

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
  onValidationChange?: (isValid: boolean) => void;
}

const UserProfileTabs: FC<IUserProfileTabsProps> = ({
  isEditMode = false,
  activeTab,
  setActiveTab,
  onValidationChange,
}) => {
  const handleSetActiveTab = (tab: string) => {
    if (isEditMode) {
      const handlers = window.__userPersonalInfoHandlers;
      if (handlers && handlers.cancel) handlers.cancel();
    }
    setActiveTab(tab);
  };

  return (
    <>
      <TabList activeTab={activeTab} setActiveTab={handleSetActiveTab} tabs={profileTabs} />

      <br />

      <Box sx={{ width: '100%' }}>
        <AnimatePresence mode='popLayout'>
          {activeTab === profileTabs[0].to && (
            <motion.div {...motionProps} key='UserPersonalInfo'>
              <UserPersonalInfo isEditMode={isEditMode} onValidationChange={onValidationChange} />
            </motion.div>
          )}
          {activeTab === profileTabs[1].to && (
            <motion.div {...motionProps} key='UserPassportInfo'>
              <UserPassportInfo isEditMode={isEditMode} onValidationChange={onValidationChange} />
            </motion.div>
          )}
          {activeTab === profileTabs[2].to && (
            <motion.div {...motionProps} key='UserAddressInfo'>
              <UserAddressInfo isEditMode={isEditMode} onValidationChange={onValidationChange} />
            </motion.div>
          )}
          {activeTab === profileTabs[3].to && (
            <motion.div {...motionProps} key='UserContactInfo'>
              <UserContactInfo isEditMode={isEditMode} onValidationChange={onValidationChange} />
            </motion.div>
          )}
          {activeTab === profileTabs[4].to && (
            <motion.div {...motionProps} key='UserSettingsInfo'>
              <UserSettingsInfo isEditMode={isEditMode} onValidationChange={onValidationChange} />
            </motion.div>
          )}
        </AnimatePresence>
      </Box>
    </>
  );
};

export default UserProfileTabs;
