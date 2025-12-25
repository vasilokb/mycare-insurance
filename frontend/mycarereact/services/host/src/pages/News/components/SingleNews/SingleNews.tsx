import React, { useMemo } from 'react';
import { useNavigate, useParams } from 'react-router-dom';
import { Box, Button, Typography, useMediaQuery, useTheme } from '@mui/material';

import { PageWithAnimation } from 'shared/components/PageWithAnimation/PageWithAnimation';
import { useNews } from 'entities/info';

import styles from './styles.module.css';

export const SingleNews: React.FC = () => {
  const theme = useTheme();
  const isSmallScreen = useMediaQuery(theme.breakpoints.down('sm'));

  const { news_id } = useParams<{ news_id: string }>();
  const navigate = useNavigate();

  const { news, isError, isLoading } = useNews();
  const newsItem = useMemo(() => news.find(({ newsId }) => news_id === newsId), [news, news_id]);

  if (isLoading) return <Typography>Загрузка...</Typography>;
  if (isError || !newsItem) return <Typography>Новость не найдена</Typography>;

  return (
    <PageWithAnimation>
      <Box className={styles.container}>
        <Button onClick={() => navigate(-1)} variant='text' color='primary'>
          Назад
        </Button>
        <Typography
          variant='h4'
          className={styles.title}
          style={{ fontSize: isSmallScreen ? '1.2rem' : '2rem' }}
        >
          {newsItem.title}
        </Typography>
        <Typography
          variant='body1'
          className={styles.text}
          style={{ fontSize: isSmallScreen ? '0.875rem' : '1rem' }}
        >
          {newsItem.text}
        </Typography>
        {newsItem.file && (
          <Box className={styles.imageContainer}>
            <img src={newsItem.file} alt={newsItem.title} className={styles.image} />
          </Box>
        )}
        <Typography
          variant='body2'
          className={styles.date}
          style={{ fontSize: isSmallScreen ? '0.75rem' : '0.875rem' }}
          mt={3}
        >
          Опубликовано:{' '}
          {new Date(newsItem.publicationDatetime).toLocaleDateString('ru-RU', {
            year: 'numeric',
            month: 'long',
            day: 'numeric',
          })}
        </Typography>
      </Box>
    </PageWithAnimation>
  );
};
