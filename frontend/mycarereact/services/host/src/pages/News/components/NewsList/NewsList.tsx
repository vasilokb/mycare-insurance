import { FC, useCallback, useMemo, useState } from 'react';
import { Link } from 'react-router-dom';
import { Box, Button, CardMedia, Grid, Typography } from '@mui/material';

import { Card } from '@packages/shared/src/components';
import { dateUtils } from '@packages/shared/src/utils';

import { INews, useNews } from 'entities/info';

import styles from './styles.module.css';

interface NewsListProps {
  selectedYear: string;
  selectedMonth: string;
}

export const NewsList: FC<NewsListProps> = ({ selectedYear, selectedMonth }) => {
  const [visibleCount, setVisibleCount] = useState<number>(5);

  const { news, isLoading, isError } = useNews();

  const filterNews = useCallback(
    (news: INews) => {
      const publicationDate = new Date(news.publicationDatetime);
      const yearMatches =
        selectedYear === 'Все' || publicationDate.getFullYear().toString() === selectedYear;
      const monthMatches =
        selectedMonth === 'Все' ||
        publicationDate.toLocaleString('default', { month: 'long' }) === selectedMonth;
      return yearMatches && monthMatches;
    },
    [selectedMonth, selectedYear]
  );

  const publishedNews = useMemo(
    () =>
      (news || [])
        .filter((item) => filterNews(item))
        .sort(
          (a, b) =>
            new Date(b.publicationDatetime).getTime() - new Date(a.publicationDatetime).getTime()
        ),
    [news, filterNews]
  );

  if (isLoading) return <Typography>Загрузка...</Typography>;
  if (isError) return <Typography>Ошибка загрузки данных</Typography>;

  const handleShowMore = () => {
    setVisibleCount((prevCount) => prevCount + 5);
  };

  const renderNewsText = (news: INews) => {
    const { text, newsId } = news;
    if (text.length > 200) {
      return (
        <>
          {`${text.slice(0, 200)}... `}
          <Link to={`/news/${newsId}`} className={styles.newsLink}>
            Читать далее
          </Link>
        </>
      );
    }
    return text;
  };

  return (
    <Box className={styles.wrapper}>
      <Grid container gap={2} sx={{ my: 3 }}>
        {[...publishedNews].slice(0, visibleCount).map((news) => (
          <Card withScale={false} key={news.newsId}>
            {news.file && (
              <Box className={styles.imageWrapper} boxShadow={1}>
                <CardMedia
                  component='img'
                  image={news.file}
                  alt={news.title}
                  className={styles.newsImage}
                />
              </Box>
            )}
            <Typography variant='h5' component='div' mb={3}>
              <Link to={`/news/${news.newsId}`} className={styles.newsTitleLink}>
                {news.title}
              </Link>
            </Typography>
            <Typography component='span' variant='body2' color='textSecondary'>
              {renderNewsText(news)}
            </Typography>
            <br />
            <Typography component='p' variant='caption' color='textSecondary' mt={2}>
              {dateUtils.getDate(news.publicationDatetime)}
            </Typography>
          </Card>
        ))}
      </Grid>
      {visibleCount < publishedNews.length && (
        <Box sx={{ display: 'flex', justifyContent: 'center' }}>
          <Button
            variant='text'
            color='primary'
            className={styles.showMoreButton}
            onClick={handleShowMore}
          >
            Показать ещё
          </Button>
        </Box>
      )}
    </Box>
  );
};
