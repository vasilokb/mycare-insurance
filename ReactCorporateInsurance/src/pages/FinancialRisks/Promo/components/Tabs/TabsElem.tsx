import Tab from '@mui/material/Tab';
import TabContext from '@mui/lab/TabContext';
import TabList from '@mui/lab/TabList';
import TabPanel from '@mui/lab/TabPanel';
import styles from './TabsElem.module.scss';
import { useState } from 'react';
import { Information } from './components/Information/Information';
import { Box, useMediaQuery } from '@mui/material';

import FeedIcon from '@mui/icons-material/Feed';
import HelpOutlineIcon from '@mui/icons-material/HelpOutline';
import IsoIcon from '@mui/icons-material/Iso';
import { Conditions } from './components/Conditions/Conditions';
import { Questions } from './components/Questions/Questions';
import { Accident } from './components/Accident/Accident';

export const TabsElem = () => {
  const [value, setValue] = useState('1');
  const isMobile = useMediaQuery('(max-width:600px)');
  const handleChange = (event: React.SyntheticEvent, newValue: string) => {
    setValue(newValue);
  };

  return (
    <Box component="section" className={styles.tabs}>
      <TabContext value={value}>
        <TabList
          onChange={handleChange}
          className={styles.tabNav}
          sx={{
            maxWidth: { xs: 320, sm: 520 },
            bgcolor: 'background.paper',
          }}
          variant="scrollable"
          scrollButtons="auto"
          allowScrollButtonsMobile={true}
          aria-label="ДМС страхование табы с информацией, условиями и частыми вопросами"
        >
          {isMobile && <Tab icon={<FeedIcon />} aria-label="information" value="1" />}
          {isMobile && <Tab icon={<IsoIcon />} aria-label="conditions" value="2" />}
          {isMobile && <Tab icon={<HelpOutlineIcon />} aria-label="questions" value="3" />}
          {isMobile && <Tab icon={<HelpOutlineIcon />} aria-label="accident" value="4" />}
          {!isMobile && <Tab className={styles.tab} label="Информация" value="1" />}
          {!isMobile && <Tab className={styles.tab} label="Условия" value="2" />}
          {!isMobile && <Tab className={styles.tab} label="Частые вопросы" value="3" />}
          {!isMobile && <Tab className={styles.tab} label="Страховой случай" value="4" />}
        </TabList>
        <TabPanel sx={{ padding: 0 }} value="1">
          <Information />
        </TabPanel>
        <TabPanel sx={{ padding: 0 }} value="2">
          <Conditions />
        </TabPanel>
        <TabPanel sx={{ padding: 0 }} value="3">
          <Questions />
        </TabPanel>
        <TabPanel sx={{ padding: 0 }} value="4">
          <Accident />
        </TabPanel>
      </TabContext>
    </Box>
  );
};
