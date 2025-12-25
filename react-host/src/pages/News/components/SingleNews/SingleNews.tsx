import React from 'react';
import { useNavigate, useParams } from 'react-router-dom';
import { useQuery } from 'react-query';
import { getNewsById } from 'api/infoServiceApi';
import { Box, Button, Typography, useMediaQuery, useTheme } from '@mui/material';
import styles from './styles.module.css';
import { PageWithAnimation } from 'shared/components/PageWithAnimation/PageWithAnimation';

export const SingleNews: React.FC = () => {
  const theme = useTheme();
  const isSmallScreen = useMediaQuery(theme.breakpoints.down('sm'));

  const { news_id } = useParams<{ news_id: string }>();
  const navigate = useNavigate();

  const {
    data: newsItem,
    isLoading,
    error,
  } = useQuery(['news', news_id], () => getNewsById(String(news_id)));

  if (isLoading) return <Typography>Загрузка...</Typography>;
  if (error || !newsItem) return <Typography>Новость не найдена</Typography>;

  return (
    <PageWithAnimation>
      <Box className={styles.container}>
        <Button onClick={() => navigate(-1)} variant="text" color="primary">
          Назад
        </Button>
        <Typography
          variant="h4"
          className={styles.title}
          style={{ fontSize: isSmallScreen ? '1.2rem' : '2rem' }}
        >
          {newsItem.title}
        </Typography>
        <Typography
          variant="body1"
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
          variant="body2"
          className={styles.date}
          style={{ fontSize: isSmallScreen ? '0.75rem' : '0.875rem' }}
          mt={3}
        >
          Опубликовано:{' '}
          {new Date(newsItem.publication_datetime).toLocaleDateString('ru-RU', {
            year: 'numeric',
            month: 'long',
            day: 'numeric',
          })}
        </Typography>
      </Box>
    </PageWithAnimation>
  );
};
