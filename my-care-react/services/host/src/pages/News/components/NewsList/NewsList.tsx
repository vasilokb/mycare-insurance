import React, { useState } from 'react';
import { Link } from 'react-router-dom';
import { Box, Button, CardMedia, List, ListItem, ListItemText, Typography } from '@mui/material';
import { NewsItem } from '../MockNews';
import { getNews } from 'api/infoServiceApi';
import { useQuery } from 'react-query';
import styles from './styles.module.css';

interface NewsListProps {
  selectedYear: string;
  selectedMonth: string;
}

export const NewsList: React.FC<NewsListProps> = ({ selectedYear, selectedMonth }) => {
  const [visibleCount, setVisibleCount] = useState<number>(5);

  const { data: newsData, isLoading, error } = useQuery<NewsItem[]>('news', getNews);

  if (isLoading) return <div>Загрузка...</div>;
  if (error) return <div>Ошибка загрузки данных</div>;

  const filterNews = (news: NewsItem) => {
    const publicationDate = new Date(news.publication_datetime);
    const yearMatches =
      selectedYear === 'Все' || publicationDate.getFullYear().toString() === selectedYear;
    const monthMatches =
      selectedMonth === 'Все' ||
      publicationDate.toLocaleString('default', { month: 'long' }) === selectedMonth;
    return yearMatches && monthMatches;
  };

  const publishedNews = (newsData || [])
    .filter((news) => filterNews(news))
    .sort(
      (a, b) =>
        new Date(b.publication_datetime).getTime() - new Date(a.publication_datetime).getTime()
    );

  const handleShowMore = () => {
    setVisibleCount((prevCount) => prevCount + 5);
  };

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
          {publishedNews.slice(0, visibleCount).map((news) => {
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
        {visibleCount < publishedNews.length && (
          <Box sx={{ display: 'flex', justifyContent: 'center' }}>
            <Button
              variant="text"
              color="primary"
              className={styles.showMoreButton}
              onClick={handleShowMore}
            >
              Показать ещё
            </Button>
          </Box>
        )}
      </Box>
    </Box>
  );
};
