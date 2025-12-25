import { FC, useState } from 'react';
import { Box, Typography } from '@mui/material';
import { AnimatePresence, motion } from 'framer-motion';
import { TabList } from '../shared/ui';
import { customerTabs } from '../entities/user';


import {
  CompanyInfo,
  LegalAddressInfo,
  BasisDocumentInfo,
  UserPersonalInfo,
  UserContactInfo,
  UserPassportInfo,
  CustomerEmployees,
} from '../features';

import { TableRowData, TStatus } from '@/shared/types';

const motionProps = {
  initial: { x: -200, opacity: 0 },
  exit: { x: 400, opacity: 0 },
  animate: { x: 0, opacity: 1 },
  transition: { type: 'spring', duration: 0.6 },
};

interface Props {
  client: TableRowData;
  isEditMode: boolean;
  currentStatus: TStatus;
  setCurrentStatus: (status: TStatus) => void;
}

const CustomerDetailsTabs: FC<Props> = ({ client, isEditMode }) => {
  const [activeTab, setActiveTab] = useState(customerTabs[0].to);

  if (!client) {
    return (
      <Box p={4}>
        <Typography variant='h5' color='error'>
          Клиент не найден
        </Typography>
      </Box>
    );
  }

  return (
    <Box p={4}>
      <TabList activeTab={activeTab} setActiveTab={setActiveTab} tabs={customerTabs} />
      <br />
      <Box sx={{ maxWidth: '100%' }}>
        <AnimatePresence mode='popLayout'>
          {activeTab === 'company_data' && (
            <motion.div {...motionProps} key='company_data'>
              <CompanyInfo client={client} isEditMode={isEditMode} />
            </motion.div>
          )}
          {activeTab === 'legal_address' && (
            <motion.div {...motionProps} key='legal_address'>
              <LegalAddressInfo client={client} isEditMode={isEditMode} />
            </motion.div>
          )}
          {activeTab === 'basis_document' && (
            <motion.div {...motionProps} key='basis_document'>
              <BasisDocumentInfo client={client} isEditMode={isEditMode} />
            </motion.div>
          )}
          {activeTab === 'contacts' && (
            <motion.div {...motionProps} key='contacts'>
              <UserPersonalInfo client={client} isEditMode={isEditMode} />
              <UserContactInfo client={client} isEditMode={isEditMode} />
              <UserPassportInfo client={client} isEditMode={isEditMode} />
            </motion.div>
          )}
          {activeTab === 'employees' && (
            <motion.div {...motionProps} key='employees'>
              <CustomerEmployees isEditMode={isEditMode} />
            </motion.div>
          )}
        </AnimatePresence>
      </Box>
    </Box>
  );
};

export default CustomerDetailsTabs;
