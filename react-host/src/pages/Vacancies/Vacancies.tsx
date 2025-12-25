import { Container } from '@mui/material';
import { Breads } from './components/Breads';
import { AboutCompany } from './components/AboutCompany/AboutCompany';
import { VacanciesList } from './components/VacanciesList/VacanciesList';

export const Vacancies = () => {
  return (
    <Container>
      <Breads />
      <AboutCompany />
      <VacanciesList />
    </Container>
  );
};
