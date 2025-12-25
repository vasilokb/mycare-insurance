import Tab from '@mui/material/Tab';
import TabContext from '@mui/lab/TabContext';
import TabList from '@mui/lab/TabList';
import TabPanel from '@mui/lab/TabPanel';
import { type FC, useState } from 'react';
import { Box, useMediaQuery } from '@mui/material';

import FeedIcon from '@mui/icons-material/Feed';
import HelpOutlineIcon from '@mui/icons-material/HelpOutline';
import IsoIcon from '@mui/icons-material/Iso';
import s from './PromoTabs.module.scss';

type Props = {
  Information: FC;
  Conditions: FC;
  Questions: FC;
  Accident?: FC;
};

export const PromoTabs = (props: Props) => {
  const { Information, Conditions, Questions, Accident } = props;

  const [value, setValue] = useState('1');
  const isMobile = useMediaQuery('(max-width:600px)');

  const handleChange = (event: React.SyntheticEvent, newValue: string) => {
    setValue(newValue);
  };

  return (
    <Box component='section' className={s.tabs}>
      <TabContext value={value}>
        <TabList
          onChange={handleChange}
          className={s.tabNav}
          sx={{
            maxWidth: { xs: 320, sm: 520 },
            bgcolor: 'background.paper',
          }}
          variant='scrollable'
          scrollButtons='auto'
          allowScrollButtonsMobile={true}
          aria-label='Вкладки с информацией по страхованию'
        >
          {isMobile && <Tab icon={<FeedIcon />} aria-label='Информация' value='1' />}
          {isMobile && <Tab icon={<IsoIcon />} aria-label='Условия' value='2' />}
          {isMobile && <Tab icon={<HelpOutlineIcon />} aria-label='Частые вопросы' value='3' />}
          {isMobile && Accident && (
            <Tab icon={<HelpOutlineIcon />} aria-label='Страховой случай' value='4' />
          )}
          {!isMobile && <Tab className={s.tab} label='Информация' value='1' />}
          {!isMobile && <Tab className={s.tab} label='Условия' value='2' />}
          {!isMobile && <Tab className={s.tab} label='Частые вопросы' value='3' />}
          {!isMobile && Accident && <Tab className={s.tab} label='Страховой случай' value='4' />}
        </TabList>
        <TabPanel sx={{ padding: 0 }} value='1'>
          <Information />
        </TabPanel>
        <TabPanel sx={{ padding: 0 }} value='2'>
          <Conditions />
        </TabPanel>
        <TabPanel sx={{ padding: 0 }} value='3'>
          <Questions />
        </TabPanel>
        <TabPanel sx={{ padding: 0 }} value='4'>
          {/* <Accident /> */}
        </TabPanel>
      </TabContext>
    </Box>
  );
};
