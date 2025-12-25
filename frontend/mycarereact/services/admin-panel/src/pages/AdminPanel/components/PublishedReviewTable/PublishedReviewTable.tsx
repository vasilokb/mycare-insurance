import React, { useState, useMemo } from 'react';
import {
  Table,
  TableCell,
  TableContainer,
  TableHead,
  TableRow,
  Paper,
  Button,
  Box,
  FormControlLabel,
  Switch,
  Typography,
  CircularProgress,
} from '@mui/material';
import { DatePicker } from '@mui/x-date-pickers/DatePicker';
import { LocalizationProvider } from '@mui/x-date-pickers/LocalizationProvider';
import { AdapterDateFns } from '@mui/x-date-pickers/AdapterDateFnsV3';
import styles from './styles.module.css';
import { ru as ruLocale } from 'date-fns/locale/ru';
import { CardReview } from './CardReview';
import { useGetReviewsQuery } from '@packages/shared/src/entities/info';
import { Pagination } from 'pages/Contracts/components/Pagination';
import { HEADERS_REVIEW } from 'pages/Contracts/constants/const';

export const PublishedReviewTable: React.FC = () => {
  const [startDate, setStartDate] = useState<Date | null>(null);
  const [endDate, setEndDate] = useState<Date | null>(null);
  const [showResponses, setShowResponses] = useState(false);
  const { data: reviews = [], isLoading, isError } = useGetReviewsQuery('PUBLISHED');
  const [paginateData, setPaginateData] = useState([]);

  const filterReviews = useMemo(() => {
    return reviews.filter((review) => {
      const reviewDate = new Date(review.startDatetime);
      reviewDate.setHours(0, 0, 0, 0);

      const normalizedStart = startDate ? new Date(startDate) : null;
      if (normalizedStart) normalizedStart.setHours(0, 0, 0, 0);

      const normalizedEnd = endDate ? new Date(endDate) : null;
      if (normalizedEnd) normalizedEnd.setHours(0, 0, 0, 0);

      const response = review.insResponse && review.insResponse.trim().length > 0;
      const responseFilter = showResponses ? response : true;

      if (!normalizedStart && !normalizedEnd) return responseFilter;
      if (normalizedStart && !normalizedEnd) return reviewDate >= normalizedStart && responseFilter;

      if (!normalizedStart && normalizedEnd) return reviewDate <= normalizedEnd && responseFilter;

      return reviewDate >= normalizedStart && reviewDate <= normalizedEnd && responseFilter;
    });
  }, [reviews, startDate, endDate, showResponses]);

  const handleReset = () => {
    setStartDate(null);
    setEndDate(null);
    setShowResponses(false);
  };

  if (isLoading) {
    return <CircularProgress />;
  }
  if (isError) {
    return <Typography>Нет Отзывов</Typography>;
  }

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
              if (!endDate && newValue) {
                setEndDate(new Date(newValue));
              }
            }}
          />
          <DatePicker
            disableFuture={true}
            label='Конечная дата'
            minDate={startDate || undefined}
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
            label='С ответом'
            labelPlacement='start'
          />
          <Button
            variant='outlined'
            onClick={handleReset}
            size='large'
            disabled={!startDate && !endDate && !showResponses}
          >
            Сброс
          </Button>
        </Box>
      </Box>
      <TableContainer component={Paper} className={styles.container}>
        <Table className={styles.table} size='medium'>
          <TableHead>
            <TableRow>
              {HEADERS_REVIEW.map((header, index) => (
                <TableCell
                  key={index}
                  sx={{ textAlign: 'center', verticalAlign: 'middle' }}
                  className={styles.tableCell}
                >
                  {header}
                </TableCell>
              ))}
            </TableRow>
          </TableHead>
          <CardReview currentReviews={filterReviews} />
        </Table>
      </TableContainer>
      {filterReviews.length === 0 && (
        <Box display='flex' justifyContent='center' mt={2}>
          <Typography>Нет отзывов, соответствующих критериям поиска</Typography>
        </Box>
      )}
      <Box display='flex' justifyContent='center' mt='10px'>
        <Button variant='contained' color='primary'>
          Показать еще
        </Button>
      </Box>
      <Pagination data={filterReviews} setPaginateData={setPaginateData} />
    </LocalizationProvider>
  );
};
