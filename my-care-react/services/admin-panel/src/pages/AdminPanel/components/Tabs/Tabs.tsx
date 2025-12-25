import React from 'react';
import { Box, Tab, Tabs as MuiTabs } from '@mui/material';
import { ReviewTabs } from 'pages/Contracts/types/enums';
import { TTabsProps } from 'pages/Contracts/types/types';

export const Tabs: React.FC<TTabsProps> = ({ activeTab, setActiveTab }) => {
  const tabIndex = Object.values(ReviewTabs).indexOf(activeTab);

  const handleChange = (event: React.SyntheticEvent, newValue: number) => {
    setActiveTab(Object.values(ReviewTabs)[newValue]);
  };

  return (
    <Box sx={{ display: 'flex', justifyContent: 'center' }}>
      <MuiTabs value={tabIndex} onChange={handleChange} aria-label="reviews tabs">
        <Tab label={ReviewTabs.Moderation} />
        <Tab label={ReviewTabs.Published} />
        <Tab label={ReviewTabs.Blocked} />
      </MuiTabs>
    </Box>
  );
};
