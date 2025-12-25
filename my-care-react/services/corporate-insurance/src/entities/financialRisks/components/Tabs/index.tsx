import { FC, memo, useState } from 'react';
import { TabContext, TabList, TabPanel } from '@mui/lab';
import { Box, useMediaQuery, Tab } from '@mui/material';

import FeedIcon from '@mui/icons-material/Feed';
import HelpOutlineIcon from '@mui/icons-material/HelpOutline';
import IsoIcon from '@mui/icons-material/Iso';

import { Information } from '../TabInformation';
import { Conditions } from '../TabConditions';
import { Questions } from '../TabQuestions';
import { Accident } from '../TabAccident';

import styles from './TabsElem.module.scss';

const TabsElem: FC = () => {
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
          allowScrollButtonsMobile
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

export default memo(TabsElem);
