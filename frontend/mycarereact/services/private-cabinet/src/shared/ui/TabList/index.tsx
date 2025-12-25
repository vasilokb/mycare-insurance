import { Box, Typography } from '@mui/material';
import { motion } from 'framer-motion';
import { Dispatch, FC, memo, SetStateAction } from 'react';

import { ITabProps } from '../ServiceItem';

import s from './TabList.module.scss';

interface IProps {
  tabs: ITabProps[];
  activeTab: string;
  setActiveTab: Dispatch<SetStateAction<string>>;
}

const TabList: FC<IProps> = ({ tabs, activeTab, setActiveTab }) => {
  return (
    <Box className={s.container} sx={{ backgroundColor: 'background.paper' }}>
      {tabs.map((tab) => {
        const TabIcon = tab.icon;
        const isActive = activeTab === tab.to;
        return (
          <Box
            key={tab.to}
            component={motion.div}
            whileHover={{ scale: 1.04 }}
            sx={{
              backgroundColor: isActive ? 'rgba(0, 0, 0, 0.08)' : 'transparent',
              boxShadow: isActive ? '0px 2px 4px rgba(0, 0, 0, 0.1)' : 'none',
            }}
            className={s.tab}
            onClick={() => setActiveTab(tab.to)}
          >
            <TabIcon
              sx={{ color: isActive ? 'primary.main' : 'text.secondary' }}
              fontSize='small'
            />
            <Typography color='text.secondary' fontSize={14}>
              {tab.title}
            </Typography>
          </Box>
        );
      })}
    </Box>
  );
};

export default memo(TabList);
