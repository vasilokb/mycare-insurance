import React from 'react';
import { Box, Button, CardMedia, List, ListItem, ListItemText, Typography } from '@mui/material';
import { Link } from 'react-router-dom';
import { hostRoutes } from 'utils/routes/host';
import { NewsItem } from '../../News/components/MockNews';
import { getNewsMain } from 'api/infoServiceApi';
import { useQuery } from 'react-query';
import styles from './styles.module.css';

export const NewsMain: React.FC = () => {
  const { data: newsData, isLoading, error } = useQuery<NewsItem[]>('news', getNewsMain);

  if (isLoading) return <div>Загрузка...</div>;
  if (error) return <div>Ошибка загрузки данных</div>;

  const isArray = Array.isArray(newsData);

  const sortedNews: NewsItem[] = isArray
    ? newsData
        .sort(
          (a, b) =>
            new Date(b.publication_datetime).getTime() - new Date(a.publication_datetime).getTime()
        )
        .slice(0, 2)
    : [];

  const renderNewsText = (news: NewsItem) => {
    const { text, id } = news;
    if (text.length > 200) {
      return (
        <>
          {`${text.slice(0, 200)}... `}
          <Link to={`/news/${id}`} className={styles.newsLink}>
            Читать далее
          </Link>
        </>
      );
    }
    return text;
  };

  return (
    <Box className={styles.wrapper}>
      <Box sx={{ backgroundColor: 'background.paper' }} className={styles.newsContainer}>
        <Typography variant="h4" component="h3" className={styles.newsTitle} gutterBottom={true}>
          Новости
        </Typography>
        <List>
          {sortedNews.map((news) => {
            const publicationDate = new Date(news.publication_datetime);
            return (
              <ListItem
                sx={{ backgroundColor: 'background.default' }}
                key={news.id}
                className={styles.newsListItem}
              >
                {news.file && (
                  <Box className={styles.imageWrapper} boxShadow={1}>
                    <CardMedia
                      component="img"
                      image={news.file}
                      alt={news.title}
                      className={styles.newsImage}
                    />
                  </Box>
                )}
                <ListItemText
                  sx={{
                    backgroundColor: 'background.paper',
                    padding: '30px',
                    borderRadius: '20px',
                  }}
                  primary={
                    <Typography variant="h5" component="div" mb={3}>
                      <Link to={`/news/${news.id}`} className={styles.newsTitleLink}>
                        {news.title}
                      </Link>
                    </Typography>
                  }
                  secondary={
                    <>
                      <Typography component="span" variant="body2" color="textSecondary">
                        {renderNewsText(news)}
                      </Typography>
                      <br />
                      <Typography component="p" variant="caption" color="textSecondary" mt={2}>
                        {publicationDate.toLocaleString('ru-RU', {
                          year: 'numeric',
                          month: 'long',
                          day: 'numeric',
                        })}
                      </Typography>
                    </>
                  }
                />
              </ListItem>
            );
          })}
        </List>
        <Box sx={{ display: 'flex', justifyContent: 'center' }}>
          <Button
            variant="text"
            color="primary"
            className={styles.allNewsButton}
            href={hostRoutes.news}
          >
            Все новости
          </Button>
        </Box>
      </Box>
    </Box>
  );
};
