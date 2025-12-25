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
  TableSortLabel,
} from '@mui/material';
import { ru as ruLocale } from 'date-fns/locale/ru';
import { LocalizationProvider, DatePicker } from '@mui/x-date-pickers';
import { AdapterDateFns } from '@mui/x-date-pickers/AdapterDateFnsV3';
import { BlockModal } from '../BlockModal/BlockModal';
import { ModalResult } from '@packages/shared/src/components/Modal/index';
import styles from './styles.module.css';
import { HEADERS_REVIEW } from 'pages/Contracts/constants/const';
import { useAddReviewMutation, useGetReviewsQuery } from '@packages/shared/src/entities/info';
import { ReviewStatus } from 'shared/constants/review.constants';
import { BlockReviewButon } from '../BlockReviewButton/BlockReviewButton';
import SearchInput from '../CustomInput/SearchInput';

const reviewsPerPage = 10;

interface Review {
  feedbackId: string;
  shortName: string;
  isIndividual?: boolean;
  startDatetime: string;
  rating: string;
  text: string;
  insResponse?: string;
}

type Order = 'asc' | 'desc';

export const ReviewTable: React.FC = () => {
  const [addReview] = useAddReviewMutation();
  const [responseTexts, setResponseTexts] = useState<{ [key: string]: string }>({});
  const [errors, setErrors] = useState<{ [key: string]: string }>({});
  const [startDate, setStartDate] = useState<Date | null>(null);
  const [endDate, setEndDate] = useState<Date | null>(null);
  const [currentPage, setCurrentPage] = useState(1);
  const [isOpen, setIsOpen] = useState<boolean>(false);
  const { data: reviews = [], isLoading, isError } = useGetReviewsQuery(ReviewStatus.NEW);
  const [searchInputValue, setSearchInputValue] = useState('');
  const [order, setOrder] = useState<Order>('asc');
  const [orderBy, setOrderBy] = useState<string>('');

  const handleClose = () => {
    setIsOpen(false);
  };

  const handleInputChange = (id: string, value: string) => {
    validateInput(id, value);
    setResponseTexts((prev: { [key: number]: string }) => ({
      ...prev,
      [id]: value,
    }));
  };

  const validateInput = (id: string, value: string) => {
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
    setCurrentPage(1);
    setSearchInputValue('');
    setOrder('asc');
    setOrderBy('');
  };

  const handleSendResponse = async (value: string, id?: string) => {
    if (!id || errors[id]) return;

    try {
      await addReview({
        data: {
          status: ReviewStatus.NEW,
          insResponse: value,
        },
        method: 'PATCH',
        id: id,
      }).unwrap();
      setResponseTexts((prev) => {
        const newState = { ...prev };
        delete newState[id];
        return newState;
      });
    } catch (error) {
      console.log(error);
      setIsOpen(true);
    }
  };

  const handleChangeStatusReviewToPublished = async (id?: string) => {
    if (!id) return;
    try {
      await addReview({
        data: {
          status: ReviewStatus.PUBLISHED,
        },
        method: 'PATCH',
        id: id,
      }).unwrap();
      setResponseTexts((prev) => {
        const newState = { ...prev };
        delete newState[id];
        return newState;
      });
    } catch (error) {
      console.log(error);
      setIsOpen(true);
    }
  };

  const normalizeDate = (date: Date | null) => {
    if (!date) return null;
    const normalized = new Date(date);
    normalized.setHours(0, 0, 0, 0);
    return normalized;
  };

  const handleSort = (property: string) => {
    const isAsc = orderBy === property && order === 'asc';
    setOrder(isAsc ? 'desc' : 'asc');
    setOrderBy(property);
    setCurrentPage(1);
  };

  const reviewsWithNewStatus = reviews.filter((review: Review) => {
    const reviewDate = new Date(review.startDatetime);
    reviewDate.setHours(0, 0, 0, 0);

    const normalizedStart = normalizeDate(startDate);
    const normalizedEnd = normalizeDate(endDate);

    // Фильтрация по дате
    let dateMatch = true;
    if (normalizedStart && !normalizedEnd) {
      dateMatch = reviewDate >= normalizedStart;
    } else if (!normalizedStart && normalizedEnd) {
      dateMatch = reviewDate <= normalizedEnd;
    } else if (normalizedStart && normalizedEnd) {
      dateMatch = reviewDate >= normalizedStart && reviewDate <= normalizedEnd;
    }

    // Фильтрация по поиску (текст отзыва и имя автора)
    let searchMatch = true;
    if (searchInputValue.trim()) {
      const searchTerm = searchInputValue.toLowerCase().trim();
      searchMatch =
        review.text.toLowerCase().includes(searchTerm) ||
        review.shortName.toLowerCase().includes(searchTerm);
    }

    return dateMatch && searchMatch;
  });

  // Сортировка отзывов
  const sortedReviews = [...reviewsWithNewStatus].sort((a, b) => {
    if (orderBy === 'rating') {
      const ratingA = parseInt(a.rating);
      const ratingB = parseInt(b.rating);
      if (order === 'asc') {
        return ratingA - ratingB;
      } else {
        return ratingB - ratingA;
      }
    }
    return 0;
  });

  const indexOfLastReview = currentPage * reviewsPerPage;
  const indexOfFirstReview = indexOfLastReview - reviewsPerPage;
  const currentReviews = sortedReviews.slice(indexOfFirstReview, indexOfLastReview);
  const totalPages = Math.ceil(sortedReviews.length / reviewsPerPage);

  const paginate = (pageNumber: number) => setCurrentPage(pageNumber);

  const handleSearchInputChange = (value: string) => {
    setSearchInputValue(value);
    setCurrentPage(1);
  };

  return (
    <LocalizationProvider dateAdapter={AdapterDateFns} adapterLocale={ruLocale}>
      <Box
        display='flex'
        sx={{ justifyContent: 'center', marginTop: '10px', marginBottom: '10px' }}
      >
        <Box display='flex' alignItems='center' gap={2}>
          <DatePicker
            label='Начальная дата'
            maxDate={endDate || undefined}
            value={startDate}
            onChange={(newValue) => {
              setStartDate(newValue);
              setCurrentPage(1);
            }}
          />
          <DatePicker
            disableFuture
            label='Конечная дата'
            minDate={startDate || undefined}
            value={endDate}
            onChange={(newValue) => {
              setEndDate(newValue);
              setCurrentPage(1);
            }}
          />
          <SearchInput onChange={handleSearchInputChange} inputValue={searchInputValue} />

          <Button variant='outlined' onClick={handleReset} size='large'>
            Сброс
          </Button>
        </Box>
      </Box>

      <TableContainer component={Paper} className={styles.container}>
        <Table className={styles.table} size='medium'>
          <TableHead>
            <TableRow>
              {HEADERS_REVIEW.map((header, index) => (
                <TableCell key={index} className={styles.tableCell}>
                  {header === 'Оценка' ? (
                    <TableSortLabel
                      active={orderBy === 'rating'}
                      direction={orderBy === 'rating' ? order : 'asc'}
                      onClick={() => handleSort('rating')}
                    >
                      {header}
                    </TableSortLabel>
                  ) : (
                    header
                  )}
                </TableCell>
              ))}
            </TableRow>
          </TableHead>
          <TableBody>
            {currentReviews.length === 0 ? (
              <TableRow>
                <TableCell colSpan={6} align='center'>
                  Нет опубликованных отзывов
                </TableCell>
              </TableRow>
            ) : (
              currentReviews.map((review: Review) => (
                <TableRow key={review.feedbackId}>
                  <TableCell
                    className={styles.tableCell}
                    sx={{ borderBottom: '1px solid rgb(196 195 195)' }}
                  >
                    {review.feedbackId}
                  </TableCell>
                  <TableCell
                    className={styles.tableCell}
                    sx={{ borderBottom: '1px solid rgb(196 195 195)' }}
                  >
                    {review.shortName}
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
                    {new Date(review.startDatetime).toLocaleDateString()}
                  </TableCell>
                  <TableCell
                    className={styles.tableCell}
                    sx={{ borderBottom: '1px solid rgb(196 195 195)' }}
                  >
                    <Typography>{review.text}</Typography>
                    <TextField
                      label='Добавить ответ'
                      variant='outlined'
                      fullWidth
                      margin='normal'
                      value={responseTexts[review.feedbackId] || ''}
                      onChange={(e) => handleInputChange(review.feedbackId, e.currentTarget.value)}
                      error={!!errors[review.feedbackId]}
                      helperText={errors[review.feedbackId]}
                    />
                    <Button
                      variant='contained'
                      color='primary'
                      size='small'
                      disabled={!!errors[review.feedbackId] || !responseTexts[review.feedbackId]}
                      onClick={() =>
                        handleSendResponse(responseTexts[review.feedbackId], review.feedbackId)
                      }
                      loading={isLoading}
                    >
                      Отправить ответ
                    </Button>
                    <ModalResult
                      open={isOpen}
                      onClose={handleClose}
                      isError={isError}
                      BackdropProps={{
                        style: { backgroundColor: 'rgba(0,0,0,0.2)' },
                      }}
                    />
                  </TableCell>
                  <TableCell
                    className={styles.tableCell}
                    sx={{ borderBottom: '1px solid rgb(196 195 195)' }}
                  >
                    <Button
                      variant='contained'
                      color='secondary'
                      size='small'
                      className={styles.actionButton}
                      onClick={() => handleChangeStatusReviewToPublished(review.feedbackId)}
                    >
                      Опубликовать
                    </Button>
                    <BlockReviewButon feedbackID={review.feedbackId} />
                  </TableCell>
                </TableRow>
              ))
            )}
          </TableBody>
        </Table>
      </TableContainer>
      {sortedReviews.length > reviewsPerPage && (
        <Box display='flex' justifyContent='center' mt={2}>
          {Array.from({ length: Math.ceil(sortedReviews.length / reviewsPerPage) }).map(
            (item, index) => (
              <Button
                key={index}
                variant={currentPage === index + 1 ? 'contained' : 'outlined'}
                color='primary'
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
