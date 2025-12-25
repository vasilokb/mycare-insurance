import { useState } from 'react';
import * as React from 'react';
import Box from '@mui/material/Box';
import TabList from 'pages/Profile/TabList';
import styles from '../../AdminPanel/styles.module.css';
import { NEWS_TABS } from 'pages/Contracts/constants/const';

interface Props {
  PublishNews: () => React.ReactNode;
  DraftsNews: () => React.ReactNode;
}

export const NewsContainer = ({ PublishNews, DraftsNews }: Props) => {
  const [activeTab, setActiveTab] = useState(NEWS_TABS[0]?.to);

  return (
    <Box
      sx={{
        bgcolor: 'background.paper',
        width: '100%',
        position: 'relative',
        minHeight: 200,
      }}
    >
      <TabList activeTab={activeTab} setActiveTab={setActiveTab} tabs={NEWS_TABS} />
      <div className={styles.content}>
        {activeTab === NEWS_TABS[0].to && <PublishNews />}
        {activeTab === NEWS_TABS[1].to && <DraftsNews />}
      </div>
    </Box>
  );
};
