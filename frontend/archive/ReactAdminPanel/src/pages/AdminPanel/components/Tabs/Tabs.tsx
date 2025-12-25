import React from 'react';
import { Box, Tab, Tabs as MuiTabs } from '@mui/material';

interface TabsProps {
  activeTab: string;
  setActiveTab: (tab: string) => void;
}

export const Tabs: React.FC<TabsProps> = ({ activeTab, setActiveTab }) => {
  const tabIndex = ['На модерации', 'Опубликованные', 'Заблокированные'].indexOf(activeTab);

  const handleChange = (event: React.SyntheticEvent, newValue: number) => {
    setActiveTab(['На модерации', 'Опубликованные', 'Заблокированные'][newValue]);
  };

  return (
    <Box sx={{ display: 'flex', justifyContent: 'center' }}>
      <MuiTabs value={tabIndex} onChange={handleChange} aria-label="reviews tabs">
        <Tab label="На модерации" />
        <Tab label="Опубликованные" />
        <Tab label="Заблокированные" />
      </MuiTabs>
    </Box>
  );
};
