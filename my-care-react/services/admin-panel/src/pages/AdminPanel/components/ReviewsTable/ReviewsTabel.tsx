import React, { useState } from 'react';
import {
  Table,
  TableBody,
  TableCell,
  TableContainer,
  TableHead,
  TableRow,
  Paper,
  Button,
  Typography,
  TextField,
  Box,
} from '@mui/material';
import { Review, reviews } from '../../mockReviews';
import { ru as ruLocale } from 'date-fns/locale/ru';
import { LocalizationProvider, DatePicker } from '@mui/x-date-pickers';
import { AdapterDateFns } from '@mui/x-date-pickers/AdapterDateFnsV3';
import { BlockModal } from '../BlockModal/BlockModal';
import styles from './styles.module.css';
import { getDatePlusOneDay } from 'shared/utils/Date/dateUtils';

export const ReviewTable: React.FC = () => {
  const [responseTexts, setResponseTexts] = useState<{ [key: number]: string }>({});
  const [errors, setErrors] = useState<{ [key: number]: string }>({});
  const [startDate, setStartDate] = useState<Date | null>(null);
  const [endDate, setEndDate] = useState<Date | null>(null);
  const [currentPage, setCurrentPage] = useState(1);
  const reviewsPerPage = 10;

  const handleInputChange = (id: number, value: string) => {
    validateInput(id, value);
    setResponseTexts((prev: { [key: number]: string }) => ({
      ...prev,
      [id]: value,
    }));
  };

  const validateInput = (id: number, value: string) => {
    const regex = /^[а-яА-Яa-zA-Z0-9?!@$%*\-.,\s]+$/;
    if (value.length < 6) {
      setErrors((prev) => ({
        ...prev,
        [id]: 'Недостаточное количество символов',
      }));
    } else if (value.length > 500) {
      setErrors((prev) => ({
        ...prev,
        [id]: 'Количество символов больше 500',
      }));
    } else if (!regex.test(value)) {
      setErrors((prev) => ({
        ...prev,
        [id]: 'Недопустимые символы',
      }));
    } else {
      setErrors((prev) => ({
        ...prev,
        [id]: '',
      }));
    }
  };

  const handleReset = () => {
    setStartDate(null);
    setEndDate(null);
  };

  const [isModalOpen, setIsModalOpen] = useState(false);

  const handleOpenModal = () => {
    setIsModalOpen(true);
  };

  const handleCloseModal = () => {
    setIsModalOpen(false);
  };

  const reviewsWithNewStatus = reviews.filter((review) => {
    const reviewDate = new Date(review.publication_date);
    const isWithinDateRange =
      (!startDate || reviewDate >= startDate) && (!endDate || reviewDate <= endDate);

    return review.status === 'new' && isWithinDateRange;
  });

  const indexOfLastReview = currentPage * reviewsPerPage;
  const indexOfFirstReview = indexOfLastReview - reviewsPerPage;
  const currentReviews = reviewsWithNewStatus.slice(indexOfFirstReview, indexOfLastReview);

  const paginate = (pageNumber: number) => setCurrentPage(pageNumber);

  return (
    <LocalizationProvider dateAdapter={AdapterDateFns} adapterLocale={ruLocale}>
      <Box
        display="flex"
        sx={{ justifyContent: 'center', marginTop: '10px', marginBottom: '10px' }}
      >
        <Box display="flex" alignItems="center" gap={2}>
          <DatePicker
            label="Начальная дата"
            maxDate={endDate}
            value={startDate}
            onChange={(newValue) => {
              setStartDate(newValue);
              setEndDate(new Date(getDatePlusOneDay(newValue)));
            }}
          />
          <DatePicker
            disableFuture={true}
            label="Конечная дата"
            minDate={new Date(getDatePlusOneDay(startDate))}
            value={endDate}
            onChange={(newValue) => setEndDate(newValue)}
          />

          <Button variant="outlined" onClick={handleReset} size="large">
            Сброс
          </Button>
        </Box>
      </Box>
      <TableContainer component={Paper} className={styles.container}>
        <Table className={styles.table} size="medium">
          <TableHead>
            <TableRow>
              <TableCell className={styles.tableCell}>№</TableCell>
              <TableCell className={styles.tableCell}>Автор</TableCell>
              <TableCell className={styles.tableCell}>Оценка</TableCell>
              <TableCell className={styles.tableCell}>Дата отправки</TableCell>
              <TableCell className={styles.tableCell}>Текст</TableCell>
              <TableCell className={styles.tableCell}>Действия</TableCell>
            </TableRow>
          </TableHead>
          <TableBody>
            {currentReviews.length === 0 ? (
              <TableRow>
                <TableCell colSpan={6} align="center">
                  Нет опубликованных отзывов
                </TableCell>
              </TableRow>
            ) : (
              currentReviews.map((review: Review) => (
                <TableRow key={review.feedback_id}>
                  <TableCell
                    className={styles.tableCell}
                    sx={{ borderBottom: '1px solid rgb(196 195 195)' }}
                  >
                    {review.feedback_id}
                  </TableCell>
                  <TableCell
                    className={styles.tableCell}
                    sx={{ borderBottom: '1px solid rgb(196 195 195)' }}
                  >
                    {review.user_name}
                  </TableCell>
                  <TableCell
                    className={styles.tableCell}
                    sx={{ borderBottom: '1px solid rgb(196 195 195)' }}
                  >
                    {review.rating}
                  </TableCell>
                  <TableCell
                    className={styles.tableCell}
                    sx={{ borderBottom: '1px solid rgb(196 195 195)' }}
                  >
                    {review.publication_date}
                  </TableCell>
                  <TableCell
                    className={styles.tableCell}
                    sx={{ borderBottom: '1px solid rgb(196 195 195)' }}
                  >
                    <Typography>{review.text}</Typography>
                    <TextField
                      label="Добавить ответ"
                      variant="outlined"
                      fullWidth={true}
                      margin="normal"
                      value={responseTexts[review.feedback_id] || ''}
                      onChange={(e) => handleInputChange(review.feedback_id, e.target.value)}
                      error={!!errors[review.feedback_id]}
                      helperText={errors[review.feedback_id]}
                    />
                    <Button
                      variant="contained"
                      color="primary"
                      size="small"
                      disabled={!!errors[review.feedback_id]}
                    >
                      Отправить ответ
                    </Button>
                  </TableCell>
                  <TableCell
                    className={styles.tableCell}
                    sx={{ borderBottom: '1px solid rgb(196 195 195)' }}
                  >
                    <Button
                      variant="contained"
                      color="secondary"
                      size="small"
                      className={styles.actionButton}
                    >
                      Опубликовать
                    </Button>
                    <Button
                      variant="contained"
                      color="error"
                      size="small"
                      className={styles.actionButton}
                      style={{ marginTop: '5px' }}
                      onClick={handleOpenModal}
                    >
                      Заблокировать
                    </Button>
                    <BlockModal open={isModalOpen} onClose={handleCloseModal} />
                  </TableCell>
                </TableRow>
              ))
            )}
          </TableBody>
        </Table>
      </TableContainer>
      {reviewsWithNewStatus.length > reviewsPerPage && (
        <Box display="flex" justifyContent="center" mt={2}>
          {Array.from({ length: Math.ceil(reviewsWithNewStatus.length / reviewsPerPage) }).map(
            (item, index) => (
              <Button
                key={index}
                variant={currentPage === index + 1 ? 'contained' : 'outlined'}
                color="primary"
                onClick={() => paginate(index + 1)}
                sx={{ margin: '0 2px' }}
              >
                {index + 1}
              </Button>
            )
          )}
        </Box>
      )}
    </LocalizationProvider>
  );
};
