import { Container, Typography } from '@mui/material';
import styles from '../AdminPanel/styles.module.css';
import { AdminPanel } from 'pages/AdminPanel/AdminPanel';
import { Tabs } from 'pages/AdminPanel/components/Tabs/Tabs';
import { useState } from 'react';
import { PublishedReviewTable } from 'pages/AdminPanel/components/PublishedReviewTable/PublishedReviewTable';
import { ReviewTable } from 'pages/AdminPanel/components/ReviewsTable/ReviewsTabel';
import { BlockedReviewTable } from 'pages/AdminPanel/components/BlockedReviewTable/BlockedReviewTable';
import { ReviewTabs } from 'pages/Contracts/types/enums';

export const ReviewsPage: React.FC = () => {
  const [activeTab, setActiveTab] = useState<ReviewTabs>(ReviewTabs.Moderation);

  const renderTable = () => {
    switch (activeTab) {
      case ReviewTabs.Moderation:
        return <ReviewTable />;
      case ReviewTabs.Published:
        return <PublishedReviewTable />;
      case ReviewTabs.Blocked:
        return <BlockedReviewTable />;
      default:
        return null;
    }
  };
  return (
    <AdminPanel>
      <div className={styles.content}>
        <Typography variant="h3">Отзывы</Typography>
        <Container>
          <Tabs activeTab={activeTab} setActiveTab={setActiveTab} />
          {renderTable()}
        </Container>
      </div>
    </AdminPanel>
  );
};
