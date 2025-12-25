import React, { useState, memo } from 'react';
import { Box, Typography, Menu, MenuItem } from '@mui/material';
import { motion } from 'framer-motion';
import s from './TabList.module.scss';
import { TTab, TTabListProps } from 'pages/Contracts/types/types';

const TabList = ({ activeTab, setActiveTab, setActiveSubTab, tabs }: TTabListProps) => {
  const [anchorEl, setAnchorEl] = useState<null | HTMLElement>(null);
  const handleClick = (event: React.MouseEvent<HTMLElement>, tab: TTab) => {
    if (tab.subTabs) {
      setAnchorEl(event.currentTarget);
      setActiveTab(tab.to);
      if (setActiveSubTab) {
        setActiveSubTab(tab.subTabs[0].to);
      }
    } else {
      setActiveTab(tab.to);
      if (setActiveSubTab) {
        setActiveSubTab(tab.to);
      }
    }
  };

  const handleClose = () => {
    setAnchorEl(null);
  };

  return (
    <Box className={s.container} sx={{ backgroundColor: 'background.paper' }}>
      {tabs.map((tab: TTab) => {
        const TabIcon = tab.icon;
        const isActive = activeTab === tab.to;
        return (
          <Box
            key={tab.to}
            component={motion.div}
            whileHover={{ scale: 1.04 }}
            sx={isActive ? { backgroundColor: 'background.default' } : {}}
            className={s.tab}
            onClick={(event) => handleClick(event, tab)} // Обработчик клика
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
      <Menu anchorEl={anchorEl} open={Boolean(anchorEl)} onClose={handleClose}>
        {tabs
          .find((tab) => tab.to === activeTab)
          ?.subTabs?.map((subTab) => (
            <MenuItem
              key={subTab.to}
              onClick={() => {
                handleClose();
                setActiveSubTab(subTab.to);
              }}
            >
              {subTab.label}
            </MenuItem>
          ))}
      </Menu>
    </Box>
  );
};

export default memo(TabList);
