import React, { Dispatch, FC, memo, SetStateAction, useState } from 'react';
import { Box, Grid2, SvgIconTypeMap, Typography } from '@mui/material';
import { motion } from 'framer-motion';
import { OverridableComponent } from '@mui/material/OverridableComponent';

import './Tabs.css';

export interface ITabProps {
  title: string;
  to: string;
  icon: OverridableComponent<SvgIconTypeMap<object, 'svg'>> & { muiName: string };
}

interface IProps {
  tabs: ITabProps[];
  activeRoute: ITabProps['to'];
  setActiveRoute: Dispatch<SetStateAction<string>>
  onTabClick?: (tab: ITabProps) => void;
}

const Tabs: FC<IProps> = ({ tabs = [], activeRoute, setActiveRoute, onTabClick }) => {
  const onClickTab = (tab: ITabProps) => {
    setActiveRoute(tab.to)
    onTabClick?.(tab);
  }

  return (
    <div>
      <Grid2
        className={'my-tabs-123 container'}
        sx={{ backgroundColor: 'background.paper' }}
        container
        alignItems="center"
        justifyContent="center"
        spacing={1}
      >
        {tabs.map((tab) => {
          const TabIcon = tab.icon;
          const isActive = activeRoute === tab.to;
          return (
            <Box
              sx={isActive ? { backgroundColor: 'background.default' } : {}} className={'tab'} key={tab.to}
              component={motion.div}
              whileHover={{ scale: 1.06 }}

              onClick={() => onClickTab(tab)}
            >
              <TabIcon
                sx={{ color: isActive ? 'primary.main' : 'text.secondary' }}
                fontSize="small"
              />
              <Typography color="text.secondary" fontSize={14}>
                {tab.title}
              </Typography>
            </Box>
          );
        })}
      </Grid2>
    </div>
  );
};

export default memo(Tabs);
