import React from 'react';
import { Box, FormControl, InputLabel, MenuItem, Select, SelectChangeEvent } from '@mui/material';
import { NewsItem } from '../MockNews';
import { useQuery } from 'react-query';
import { getNews } from 'api/infoServiceApi';
import styles from './styles.module.css';

const getUniqueYears = (news: NewsItem[]): number[] => {
  const years = Array.from(
    new Set(news.map((item) => new Date(item.publication_datetime).getFullYear()))
  );
  return years.sort((a, b) => b - a);
};

const getUniqueMonths = (news: NewsItem[]): string[] => {
  const months = Array.from(
    new Set(
      news.map((item) =>
        new Date(item.publication_datetime).toLocaleString('default', { month: 'long' })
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
  const { data: newsData, isLoading, error } = useQuery<NewsItem[]>('news', getNews);

  if (isLoading) return <div>Загрузка...</div>;
  if (error) return <div>Ошибка загрузки данных</div>;

  const uniqueYears = getUniqueYears(newsData || []);
  const uniqueMonths = getUniqueMonths(newsData || []);

  return (
    <Box className={styles.container}>
      <FormControl className={styles.formControl} size="small">
        <InputLabel id="year-label">Год</InputLabel>
        <Select labelId="year-label" value={selectedYear} label="Год" onChange={handleYearChange}>
          <MenuItem value="Все">Все</MenuItem>
          {uniqueYears.map((year) => (
            <MenuItem key={year} value={year.toString()}>
              {year}
            </MenuItem>
          ))}
        </Select>
      </FormControl>
      <FormControl className={styles.formControl} size="small">
        <InputLabel id="month-label">Месяц</InputLabel>
        <Select
          labelId="month-label"
          value={selectedMonth}
          label="Месяц"
          onChange={handleMonthChange}
        >
          <MenuItem value="Все">Все</MenuItem>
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
