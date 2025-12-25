import { Container, type SelectChangeEvent } from '@mui/material';
import { Breads } from './components/Breads';
import { YearMonthPicker } from './components/YearMonthPicker/YearMonthPicker';
import { NewsList } from './components/NewsList/NewsList';
import { useState } from 'react';
import { PageWithAnimation } from 'shared/components/PageWithAnimation/PageWithAnimation';

export const News = () => {
  const [selectedYear, setSelectedYear] = useState<string>('Все');
  const [selectedMonth, setSelectedMonth] = useState<string>('Все');

  const handleYearChange = (event: SelectChangeEvent<string>) => {
    setSelectedYear(event.target.value);
  };

  const handleMonthChange = (event: SelectChangeEvent<string>) => {
    setSelectedMonth(event.target.value);
  };
  return (
    <PageWithAnimation>
      <Container>
        <Breads />
        <YearMonthPicker
          selectedYear={selectedYear}
          selectedMonth={selectedMonth}
          handleYearChange={handleYearChange}
          handleMonthChange={handleMonthChange}
        />
        <NewsList selectedYear={selectedYear} selectedMonth={selectedMonth} />
      </Container>
    </PageWithAnimation>
  );
};
