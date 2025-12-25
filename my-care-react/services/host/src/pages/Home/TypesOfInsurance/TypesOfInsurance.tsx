import { Box, Tab, Tabs, Typography } from '@mui/material';
import { SyntheticEvent, useState } from 'react';
import styles from './TypesOfInsurance.module.scss';
import { PrivateClient } from './components/PrivateClient/PrivateClient';
import { СorporateСlient } from './components/СorporateСlient/СorporateСlient';

interface TabPanelProps {
  children?: React.ReactNode;
  index: number;
  value: number;
}

const CustomTabPanel = (props: TabPanelProps) => {
  const { children, value, index, ...other } = props;

  return (
    <div
      role="tabpanel"
      hidden={value !== index}
      id={`simple-tabpanel-${index}`}
      aria-labelledby={`simple-tab-${index}`}
      {...other}
    >
      {value === index && <Box sx={{ p: 3 }}>{children}</Box>}
    </div>
  );
};

function a11yProps(index: number) {
  return {
    id: `simple-tab-${index}`,
    'aria-controls': `simple-tabpanel-${index}`,
  };
}

export const TypesOfInsurance = () => {
  const [value, setValue] = useState(0);

  const handleChange = (event: SyntheticEvent, newValue: number) => {
    setValue(newValue);
  };

  return (
    <Box className={styles.container} sx={{ width: '100%', p: 3 }}>
      <Box
        className={styles.contantWrapper}
        sx={{ width: '100%', backgroundColor: 'background.paper', p: 3 }}
      >
        <Typography variant="h4" component="h3" className={styles.title} gutterBottom={true}>
          Виды страхования
        </Typography>
        <Box sx={{ borderBottom: 1, borderColor: 'divider' }}>
          <Tabs value={value} onChange={handleChange} aria-label="basic tabs example">
            <Tab label="Частным клиентам" {...a11yProps(0)} />
            <Tab label="Корпоративным клиентам" {...a11yProps(1)} />
          </Tabs>
        </Box>
        <CustomTabPanel value={value} index={0}>
          <PrivateClient />
        </CustomTabPanel>
        <CustomTabPanel value={value} index={1}>
          <СorporateСlient />
        </CustomTabPanel>
      </Box>
    </Box>
  );
};
