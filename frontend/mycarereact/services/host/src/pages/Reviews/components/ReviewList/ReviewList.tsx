/* eslint-disable react/prop-types */
import { Typography, Pagination } from '@mui/material';
import styles from './reviewList.module.css';
import { useReviews } from 'entities/info';
import { ReviewCard } from '../ReviewCard/ReviewCard';
import type { FetchBaseQueryError } from '@reduxjs/toolkit/query';
import { usePagination } from 'admin-panel/src/shared/hooks/usePagination';

const REVIEWS_STATUS_PUBLISHED = 'PUBLISHED'; // спросить мб вынести в объект в файл с константами

export const ReviewList: React.FC = () => {
  const { isError, error, isLoading, reviews } = useReviews(REVIEWS_STATUS_PUBLISHED);

  const { currentPage, totalPages, handlePageChange, nextPageStartIndex } = usePagination({
    totalItems: reviews.length,
    initialPage: 1,
    itemsPerPage: 5,
  });

  const currentReviews = reviews.slice(nextPageStartIndex, nextPageStartIndex + 5);

  if (isLoading) return <Typography> Загрузка...</Typography>;

  if (isError)
    return (
      <Typography variant='h5'>
        {(error as FetchBaseQueryError).status === 401
          ? 'Неверный аргумент'
          : 'Произошла ошибка, попробуйте обновить страницу'}
      </Typography>
    );

  return (
    <>
      <ul className={styles.reviewBox}>
        {currentReviews.map((reviews) => {
          return (
            <ReviewCard
              key={reviews.feedbackId}
              rating={reviews.rating}
              name={reviews.shortName}
              text={reviews.text}
            />
          );
        })}
      </ul>
      <div className={styles.review__Pagination}>
        <Pagination
          count={totalPages}
          color='secondary'
          page={currentPage}
          onChange={(_, page) => handlePageChange(page)}
          sx={{ display: 'flex', justifyContent: 'center', marginTop: 2 }}
        />
      </div>
    </>
  );
};
