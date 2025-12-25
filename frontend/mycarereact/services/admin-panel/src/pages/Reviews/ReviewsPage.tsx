import styles from '../AdminPanel/styles.module.css';
import { AdminPanel } from 'pages/AdminPanel/AdminPanel';
import { useState } from 'react';
import TabList from 'pages/Profile/TabList';
import { ReviewTable } from 'pages/AdminPanel/components/ReviewsTable/ReviewsTabel';
import { PublishedReviewTable } from 'pages/AdminPanel/components/PublishedReviewTable/PublishedReviewTable';
import { BlockedReviewTable } from 'pages/AdminPanel/components/BlockedReviewTable/BlockedReviewTable';
import { REVIEWS_TABS } from 'pages/Contracts/constants/const';

export const ReviewsPage: React.FC = () => {
  const [activeTab, setActiveTab] = useState(REVIEWS_TABS[0]?.to);

  return (
    <AdminPanel>
      <div className={styles.content}>
        <TabList activeTab={activeTab} setActiveTab={setActiveTab} tabs={REVIEWS_TABS} />
        <div className={styles.content}>
          {activeTab === REVIEWS_TABS[0].to && <ReviewTable />}
          {activeTab === REVIEWS_TABS[1].to && <PublishedReviewTable />}
          {activeTab === REVIEWS_TABS[2].to && <BlockedReviewTable />}
        </div>
      </div>
    </AdminPanel>
  );
};
