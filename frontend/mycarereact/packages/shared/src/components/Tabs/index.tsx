import { Dispatch, FC, memo, SetStateAction } from 'react';
import { Box, SvgIconTypeMap, Typography } from '@mui/material';
import { motion } from 'framer-motion';
import { OverridableComponent } from '@mui/material/OverridableComponent';

import './Tabs.css';

export interface ITabProps {
  title: string;
  to: string;
  icon: OverridableComponent<SvgIconTypeMap<object, 'svg'>> & { muiName: string };
  count?: number;
}

export interface ITabListProps {
  tabs: ITabProps[];
  activeTab: string;
  setActiveTab: Dispatch<SetStateAction<string>>;
}

const getCountBadgeSx = (isActive: boolean) => ({
  ml: 1,
  px: 1,
  py: 0.25,
  borderRadius: 10,
  fontSize: 12,
  fontWeight: 600,
  backgroundColor: isActive ? 'primary.light' : 'grey.200',
  color: isActive ? 'primary.contrastText' : 'text.secondary',
  minWidth: 28,
  display: 'inline-flex',
  alignItems: 'center',
  justifyContent: 'center',
});

const TabList: FC<ITabListProps> = ({ tabs, activeTab, setActiveTab }) => {
  return (
    <Box className='ui-tabs-i container' sx={{ backgroundColor: 'background.paper' }}>
      {tabs.map((tab) => {
        const TabIcon = tab.icon;
        const isActive = activeTab === tab.to;
        return (
          <Box
            key={tab.to}
            component={motion.div}
            whileHover={{ scale: 1.04 }}
            sx={isActive ? { backgroundColor: 'background.default' } : {}}
            className='tab'
            onClick={() => setActiveTab(tab.to)}
          >
            <TabIcon
              sx={{ color: isActive ? 'primary.main' : 'text.secondary' }}
              fontSize='small'
            />
            <Typography color='text.secondary' fontSize={14}>
              {tab.title}
            </Typography>
            {tab.count !== undefined && (
              <Box component='span' sx={getCountBadgeSx(isActive)}>
                {tab.count}
              </Box>
            )}
          </Box>
        );
      })}
    </Box>
  );
};

export default memo(TabList);
