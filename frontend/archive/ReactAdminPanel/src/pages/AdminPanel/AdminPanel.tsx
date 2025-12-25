import { useState } from 'react';
import { Container, Typography } from '@mui/material';
import { Sidebar } from './components/Sidebar/Sidebar';
import { Tabs } from './components/Tabs/Tabs';
import { ReviewTable } from './components/ReviewsTable/ReviewsTabel';
import { PublishedReviewTable } from './components/PublishedReviewTable/PublishedReviewTable';
import { BlockedReviewTable } from './components/BlockedReviewTable/BlockedReviewTable';
import styles from './styles.module.css';

export const AdminPanel: React.FC = () => {
  const [activeTab, setActiveTab] = useState('На модерации');

  const renderTable = () => {
    switch (activeTab) {
      case 'На модерации':
        return <ReviewTable />;
      case 'Опубликованные':
        return <PublishedReviewTable />;
      case 'Заблокированные':
        return <BlockedReviewTable />;
      default:
        return null;
    }
  };

  return (
    <div className={styles.container}>
      <Sidebar />
      <div className={styles.content}>
        <Typography variant="h3">Отзывы</Typography>
        <Container>
          <Tabs activeTab={activeTab} setActiveTab={setActiveTab} />
          {renderTable()}
        </Container>
      </div>
    </div>
  );
};
