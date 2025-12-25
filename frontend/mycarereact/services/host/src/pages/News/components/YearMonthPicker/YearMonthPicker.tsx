import React, { useMemo } from 'react';
import {
  Box,
  FormControl,
  InputLabel,
  MenuItem,
  Select,
  SelectChangeEvent,
  Typography,
} from '@mui/material';
import { INews, useNews } from 'entities/info';

import styles from './styles.module.css';

const getUniqueYears = (news: INews[]): number[] => {
  const years = Array.from(
    new Set(news.map((item) => new Date(item.publicationDatetime).getFullYear()))
  );
  return years.sort((a, b) => b - a);
};

const getUniqueMonths = (news: INews[]): string[] => {
  const months = Array.from(
    new Set(
      news.map((item) =>
        new Date(item.publicationDatetime).toLocaleString('default', { month: 'long' })
      )
    )
  );
  return months.sort(
    (a, b) => new Date(`1970-${a}-01`).getMonth() - new Date(`1970-${b}-01`).getMonth()
  );
};

interface YearMonthPickerProps {
  selectedYear: string;
  selectedMonth: string;
  handleYearChange: (event: SelectChangeEvent<string>) => void;
  handleMonthChange: (event: SelectChangeEvent<string>) => void;
}

export const YearMonthPicker: React.FC<YearMonthPickerProps> = ({
  selectedYear,
  selectedMonth,
  handleYearChange,
  handleMonthChange,
}) => {
  const { news, isLoading, isError } = useNews();

  const uniqueYears: number[] = useMemo(
    () => (news.length > 0 ? getUniqueYears(news) : []),
    [news]
  );
  const uniqueMonths: string[] = useMemo(
    () => (news.length > 0 ? getUniqueMonths(news) : []),
    [news]
  );

  if (isLoading) return <Typography>Загрузка...</Typography>;
  if (isError) return <Typography>Ошибка загрузки данных</Typography>;

  return (
    <Box className={styles.container}>
      <FormControl className={styles.formControl} size='small'>
        <InputLabel id='year-label'>Год</InputLabel>
        <Select labelId='year-label' value={selectedYear} label='Год' onChange={handleYearChange}>
          <MenuItem value='Все'>Все</MenuItem>
          {uniqueYears.map((year) => (
            <MenuItem key={year} value={year.toString()}>
              {year}
            </MenuItem>
          ))}
        </Select>
      </FormControl>
      <FormControl className={styles.formControl} size='small'>
        <InputLabel id='month-label'>Месяц</InputLabel>
        <Select
          labelId='month-label'
          value={selectedMonth}
          label='Месяц'
          onChange={handleMonthChange}
        >
          <MenuItem value='Все'>Все</MenuItem>
          {uniqueMonths.map((month, index) => (
            <MenuItem key={index} value={month}>
              {month}
            </MenuItem>
          ))}
        </Select>
      </FormControl>
    </Box>
  );
};
