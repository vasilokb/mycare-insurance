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
  Box,
  FormControlLabel,
  Switch,
} from '@mui/material';
import { DatePicker } from '@mui/x-date-pickers/DatePicker';
import { LocalizationProvider } from '@mui/x-date-pickers/LocalizationProvider';
import { AdapterDateFns } from '@mui/x-date-pickers/AdapterDateFnsV3';
import { reviews } from '../../mockReviews';
import styles from './styles.module.css';
import { ru as ruLocale } from 'date-fns/locale/ru';
import { CardReview } from './CardReview';
import { getDatePlusOneDay } from 'shared/utils/Date/dateUtils';

export const PublishedReviewTable: React.FC = () => {
  const [startDate, setStartDate] = useState<Date | null>(null);
  const [endDate, setEndDate] = useState<Date | null>(null);
  const [showResponses, setShowResponses] = useState(false);
  const [currentPage, setCurrentPage] = useState(1);
  const reviewsPerPage = 10;
  const [filteredData, setFilteredData] = useState(reviews);
  const handleReset = () => {
    setStartDate(null);
    setEndDate(null);
    setShowResponses(false);
  };

  useEffect(() => {
    if (startDate && endDate) {
      const filteredReviews = reviews.filter((review) => {
        const reviewDate = new Date(review.publication_date).getTime();
        return reviewDate > startDate.getTime() && reviewDate < endDate.getTime();
      });
      setFilteredData(filteredReviews);
    }
  }, [startDate, endDate]);

  const filterPublish = filteredData.filter((review) => {
    return review.status === 'published';
  });

  const filterSwitch = filterPublish.filter((review) => {
    return !review.ins_response;
  });

  const filterSwitchTrue = filterPublish.filter((review) => {
    return review.ins_response;
  });

  const indexOfLastReview = currentPage * reviewsPerPage;
  const indexOfFirstReview = indexOfLastReview - reviewsPerPage;
  const currentReviews = showResponses
    ? filterSwitchTrue.slice(indexOfFirstReview, indexOfLastReview)
    : filterSwitch.slice(indexOfFirstReview, indexOfLastReview);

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
              <TableCell className={styles.tableCell}>Дата публикации</TableCell>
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
              <CardReview currentReviews={currentReviews} />
            )}
          </TableBody>
        </Table>
      </TableContainer>
      {/*To Do Кастомная пагинация */}
      {filterPublish.length > reviewsPerPage && (
        <Box display="flex" justifyContent="center" mt={2}>
          {Array.from({ length: Math.ceil(filterPublish.length / reviewsPerPage) }).map(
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
