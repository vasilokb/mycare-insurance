import { FC, useState } from 'react';
import { Box } from '@mui/material';
import { AnimatePresence, motion } from 'framer-motion';

import { TabList } from 'shared/ui';
import {
  BasisDocumentInfo,
  CompanyInfo,
  LegalAddressInfo,
  UserAddressInfo,
  UserContactInfo,
  UserPassportInfo,
  UserPersonalInfo,
} from 'features';
import { companyTabs } from 'entities/user';

const motionProps = {
  initial: { x: -200, opacity: 0 },
  exit: { x: 400, opacity: 0 },
  animate: { x: 0, opacity: 1 },
  transition: { type: 'spring', duration: 0.6 },
};

const CompanyProfileTabs: FC = () => {
  const [activeTab, setActiveTab] = useState(companyTabs[0]?.to);

  return (
    <>
      <TabList activeTab={activeTab} setActiveTab={setActiveTab} tabs={companyTabs} />

      <br />

      <Box sx={{ maxWidth: 'max-content' }}>
        <AnimatePresence mode='popLayout'>
          {activeTab === companyTabs[0].to && (
            <motion.div {...motionProps} key='CompanyInfo'>
              <CompanyInfo />
            </motion.div>
          )}
          {activeTab === companyTabs[1].to && (
            <motion.div {...motionProps} key='BasisDocumentInfo'>
              <BasisDocumentInfo />
            </motion.div>
          )}
          {activeTab === companyTabs[2].to && (
            <motion.div {...motionProps} key='LegalAddressInfo'>
              <LegalAddressInfo />
            </motion.div>
          )}
          {activeTab === companyTabs[3].to && (
            <motion.div {...motionProps} key='UserPersonalInfo'>
              <UserPersonalInfo />
            </motion.div>
          )}
          {activeTab === companyTabs[4].to && (
            <motion.div {...motionProps} key='UserPassportInfo'>
              <UserPassportInfo />
            </motion.div>
          )}
          {activeTab === companyTabs[5].to && (
            <motion.div {...motionProps} key='UserContactInfo'>
              <UserContactInfo />
            </motion.div>
          )}
          {activeTab === companyTabs[6].to && (
            <motion.div {...motionProps} key='OfficeAddressInfo'>
              <UserAddressInfo />
            </motion.div>
          )}
        </AnimatePresence>
      </Box>
    </>
  );
};

export default CompanyProfileTabs;
