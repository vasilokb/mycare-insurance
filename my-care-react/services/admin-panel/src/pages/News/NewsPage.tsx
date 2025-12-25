import { Typography } from '@mui/material';
import { NewsContainer } from './components/NewsContainer';
import { FormProvider, useForm } from 'react-hook-form';
import { PublishNews } from './components/PublishNews';
import { DraftsNews } from './components/DraftsNews';
import styles from '../AdminPanel/styles.module.css';
import './styledComponents/index.scss';
import { zodResolver } from '@hookform/resolvers/zod';
import { NewsScheme } from './validator/sheme';
import { AdminPanel } from 'pages/AdminPanel/AdminPanel';

export const NewsPage: React.FC = () => {
  const methods = useForm({
    mode: 'all',
    resolver: zodResolver(NewsScheme),
  });

  return (
    <AdminPanel>
      <FormProvider {...methods}>
        <div className={styles.content}>
          <Typography variant="h3">Новости</Typography>
          <NewsContainer PublishNews={PublishNews} DraftsNews={DraftsNews} />
        </div>
      </FormProvider>
    </AdminPanel>
  );
};
