import React, { useEffect, useState } from 'react';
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
import { addAnswerisBlokced, PublicisBloced, Review, reviews } from '../../mockReviews';
import styles from './styles.module.css';
import { ru as ruLocale } from 'date-fns/locale/ru';
import { getDatePlusOneDay } from 'shared/utils/Date/dateUtils';

export const BlockedReviewTable: React.FC = () => {
  const [responseTexts, setResponseTexts] = useState<{ [key: number]: string }>({});
  const [errors, setErrors] = useState<{ [key: number]: string }>({});
  const [editMode, setEditMode] = useState<{ [key: number]: boolean }>({});
  const [startDate, setStartDate] = useState<Date | null>(null);
  const [endDate, setEndDate] = useState<Date | null>(null);
  const [showResponses, setShowResponses] = useState(false);
  const [currentPage, setCurrentPage] = useState(1);
  const [data, setData] = useState<Review[]>([]);
  const reviewsPerPage = 10;
  const getLocal = JSON.parse(sessionStorage.getItem('server')) || reviews;
  useEffect(() => {
    setData(getLocal);
  }, [editMode, getLocal]);

  const handleInputChange = (id: number, value: string) => {
    validateInput(id, value);
    setResponseTexts((prev) => ({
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

  const handleEditClick = (id: number) => {
    setEditMode((prev) => ({
      ...prev,
      [id]: true,
    }));
  };

  const handleSaveClick = (id: number) => {
    if (!errors[id]) {
      addAnswerisBlokced(data, id, responseTexts);
      setEditMode((prev) => ({
        ...prev,
        [id]: false,
      }));
    }
  };

  const handleReset = () => {
    setStartDate(null);
    setEndDate(null);
    setShowResponses(false);
  };

  const filteredReviews = data.filter((review) => {
    const reviewDate = new Date(review.publication_date);
    const isWithinDateRange =
      (!startDate || reviewDate >= startDate) && (!endDate || reviewDate <= endDate);
    const hasResponse = !showResponses || (showResponses && review.ins_response);
    return review.status === 'blocked' && isWithinDateRange && hasResponse;
  });

  const indexOfLastReview = currentPage * reviewsPerPage;
  const indexOfFirstReview = indexOfLastReview - reviewsPerPage;
  const currentReviews = filteredReviews.slice(indexOfFirstReview, indexOfLastReview);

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
          <FormControlLabel
            control={
              <Switch
                checked={showResponses}
                onChange={(event) => setShowResponses(event.target.checked)}
              />
            }
            label="С ответом"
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
              <TableCell className={styles.tableCell}>Дата блокировки</TableCell>
              <TableCell className={styles.tableCell}>Текст</TableCell>
              <TableCell className={styles.tableCell}>Действия</TableCell>
            </TableRow>
          </TableHead>
          <TableBody>
            {currentReviews.length === 0 ? (
              <TableRow>
                <TableCell colSpan={6} align="center">
                  Нет заблокированных отзывов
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
                    <Typography variant="subtitle2" style={{ marginTop: '10px' }}>
                      Ответ компании:
                    </Typography>
                    {editMode[review.feedback_id] ? (
                      <TextField
                        label="Изменить ответ"
                        variant="outlined"
                        fullWidth={true}
                        margin="normal"
                        value={responseTexts[review.feedback_id] || ''}
                        onChange={(e) => handleInputChange(review.feedback_id, e.target.value)}
                        error={!!errors[review.feedback_id]}
                        helperText={errors[review.feedback_id]}
                      />
                    ) : (
                      <Typography>
                        {review.ins_response ? review.ins_response : 'Без ответа компании'}
                      </Typography>
                    )}
                  </TableCell>
                  <TableCell
                    className={styles.tableCell}
                    sx={{ borderBottom: '1px solid rgb(196 195 195)' }}
                  >
                    {editMode[review.feedback_id] ? (
                      <Button
                        variant="contained"
                        color="primary"
                        size="small"
                        className={styles.actionButton}
                        onClick={() => handleSaveClick(review.feedback_id)}
                        disabled={!!errors[review.feedback_id]}
                        style={{ padding: '5px', fontSize: '11px' }}
                      >
                        Сохранить
                      </Button>
                    ) : (
                      <Button
                        variant="contained"
                        color="primary"
                        size="small"
                        className={styles.actionButton}
                        onClick={() => handleEditClick(review.feedback_id)}
                        style={{ padding: '5px', fontSize: '11px' }}
                      >
                        Изменить ответ
                      </Button>
                    )}
                    <div>
                      <Button
                        variant="contained"
                        color="secondary"
                        size="small"
                        className={styles.actionButton}
                        onClick={() => {
                          review.ins_response && PublicisBloced(data, review.feedback_id);
                        }}
                        style={{ padding: '5px', fontSize: '11px', marginTop: '5px' }}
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
        <Box display="flex" justifyContent="center" mt={2}>
          {Array.from({ length: Math.ceil(filteredReviews.length / reviewsPerPage) }).map(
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
