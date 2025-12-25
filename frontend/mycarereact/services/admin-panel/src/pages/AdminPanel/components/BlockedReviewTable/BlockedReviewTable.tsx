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
  FormControlLabel,
  Switch,
} from '@mui/material';
import { DatePicker } from '@mui/x-date-pickers/DatePicker';
import { LocalizationProvider } from '@mui/x-date-pickers/LocalizationProvider';
import { AdapterDateFns } from '@mui/x-date-pickers/AdapterDateFnsV3';
import styles from './styles.module.css';
import { ru as ruLocale } from 'date-fns/locale/ru';
import { useGetReviewsQuery, useAddReviewMutation } from '@packages/shared/src/entities/info';
import { ReviewStatus } from 'shared/constants/review.constants';

interface Review {
  feedbackId: string;
  shortName: string;
  isIndividual?: boolean;
  startDatetime: string;
  rating: string;
  text: string;
  insResponse?: string;
}

export const BlockedReviewTable: React.FC = () => {
  const [responseTexts, setResponseTexts] = useState<{ [key: string]: string }>({});
  const [errors, setErrors] = useState<{ [key: string]: string }>({});
  const [editMode, setEditMode] = useState<{ [key: string]: boolean }>({});
  const [startDate, setStartDate] = useState<Date | null>(null);
  const [endDate, setEndDate] = useState<Date | null>(null);
  const [showResponses, setShowResponses] = useState(false);
  const [currentPage, setCurrentPage] = useState(1);
  const reviewsPerPage = 10;

  const { data: reviews = [], isLoading, isError } = useGetReviewsQuery(ReviewStatus.BLOCKED);
  const [addReview] = useAddReviewMutation();

  const handleInputChange = (id: string, value: string) => {
    validateInput(id, value);
    setResponseTexts((prev) => ({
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

  const handleEditClick = (id: string) => {
    setEditMode((prev) => ({
      ...prev,
      [id]: true,
    }));
  };

  const handleSaveClick = async (id: string) => {
    if (errors[id]) return;

    try {
      await addReview({
        data: {
          insResponse: responseTexts[id],
        },
        method: 'PATCH',
        id: id,
      }).unwrap();

      setEditMode((prev) => ({
        ...prev,
        [id]: false,
      }));
    } catch (error) {
      console.error('Error saving response:', error);
    }
  };

  const handlePublishClick = async (id: string) => {
    try {
      await addReview({
        data: {
          status: ReviewStatus.PUBLISHED,
        },
        method: 'PATCH',
        id: id,
      }).unwrap();
    } catch (error) {
      console.error('Error publishing review:', error);
    }
  };

  const handleReset = () => {
    setStartDate(null);
    setEndDate(null);
    setShowResponses(false);
    setCurrentPage(1);
  };

  const normalizeDate = (date: Date | null) => {
    if (!date) return null;
    const normalized = new Date(date);
    normalized.setHours(0, 0, 0, 0);
    return normalized;
  };

  const filteredReviews = reviews.filter((review: Review) => {
    const reviewDate = new Date(review.startDatetime);
    reviewDate.setHours(0, 0, 0, 0);

    const normalizedStart = normalizeDate(startDate);
    const normalizedEnd = normalizeDate(endDate);

    if (showResponses && !review.insResponse) return false;

    if (!normalizedStart && !normalizedEnd) return true;
    if (normalizedStart && !normalizedEnd) return reviewDate >= normalizedStart;
    if (!normalizedStart && normalizedEnd) return reviewDate <= normalizedEnd;
    return reviewDate >= normalizedStart && reviewDate <= normalizedEnd;
  });

  const indexOfLastReview = currentPage * reviewsPerPage;
  const indexOfFirstReview = indexOfLastReview - reviewsPerPage;
  const currentReviews = filteredReviews.slice(indexOfFirstReview, indexOfLastReview);

  const paginate = (pageNumber: number) => setCurrentPage(pageNumber);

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
          <FormControlLabel
            control={
              <Switch
                checked={showResponses}
                onChange={(event) => {
                  setShowResponses(event.target.checked);
                  setCurrentPage(1);
                }}
              />
            }
            label='С ответом'
          />

          <Button variant='outlined' onClick={handleReset} size='large'>
            Сброс
          </Button>
        </Box>
      </Box>
      <TableContainer component={Paper} className={styles.container}>
        <Table className={styles.table} size='medium'>
          <TableHead>
            <TableRow>
              <TableCell className={styles.tableCell}>№</TableCell>
              <TableCell className={styles.tableCell}>Автор</TableCell>
              <TableCell className={styles.tableCell}>Оценка</TableCell>
              <TableCell className={styles.tableCell}>Дата отзыва</TableCell>
              <TableCell className={styles.tableCell}>Текст</TableCell>
              <TableCell className={styles.tableCell}>Действия</TableCell>
            </TableRow>
          </TableHead>
          <TableBody>
            {currentReviews.length === 0 ? (
              <TableRow>
                <TableCell colSpan={6} align='center'>
                  Нет заблокированных отзывов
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
                    <Typography variant='subtitle2' style={{ marginTop: '10px' }}>
                      Ответ компании:
                    </Typography>
                    {editMode[review.feedbackId] ? (
                      <TextField
                        label='Изменить ответ'
                        variant='outlined'
                        fullWidth
                        margin='normal'
                        value={responseTexts[review.feedbackId] || review.insResponse || ''}
                        onChange={(e) => handleInputChange(review.feedbackId, e.target.value)}
                        error={!!errors[review.feedbackId]}
                        helperText={errors[review.feedbackId]}
                      />
                    ) : (
                      <Typography>{review.insResponse || 'Без ответа компании'}</Typography>
                    )}
                  </TableCell>
                  <TableCell
                    className={styles.tableCell}
                    sx={{ borderBottom: '1px solid rgb(196 195 195)' }}
                  >
                    {editMode[review.feedbackId] ? (
                      <Button
                        variant='contained'
                        color='primary'
                        size='small'
                        className={styles.actionButton}
                        onClick={() => handleSaveClick(review.feedbackId)}
                        disabled={!!errors[review.feedbackId]}
                        style={{ padding: '5px', fontSize: '11px' }}
                      >
                        Сохранить
                      </Button>
                    ) : (
                      <Button
                        variant='contained'
                        color='primary'
                        size='small'
                        className={styles.actionButton}
                        onClick={() => handleEditClick(review.feedbackId)}
                        style={{ padding: '5px', fontSize: '11px' }}
                      >
                        Изменить ответ
                      </Button>
                    )}
                    <div>
                      <Button
                        variant='contained'
                        color='secondary'
                        size='small'
                        className={styles.actionButton}
                        onClick={() => handlePublishClick(review.feedbackId)}
                        sx={{ padding: '5px', fontSize: '11px', marginTop: '5px' }}
                      >
                        Опубликовать
                      </Button>
                    </div>
                  </TableCell>
                </TableRow>
              ))
            )}
          </TableBody>
        </Table>
      </TableContainer>
      {filteredReviews.length > reviewsPerPage && (
        <Box display='flex' justifyContent='center' mt={2}>
          {Array.from({ length: Math.ceil(filteredReviews.length / reviewsPerPage) }).map(
            (_, index) => (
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
