import { useState } from 'react';
import { Typography, Box, Button, Link } from '@mui/material';
import { getVacancies } from 'api/infoServiceApi';
import { useQuery } from 'react-query';
import TelegramIcon from '@mui/icons-material/Telegram';
import styles from './styles.module.css';

export const VacanciesList = () => {
  const [visibleCount, setVisibleCount] = useState(10);
  const [expandedVacancy, setExpandedVacancy] = useState(null);

  const { data, isLoading, error } = useQuery('vacancies', getVacancies);

  if (isLoading) return <div>Загрузка...</div>;
  if (error) return <div>Ошибка загрузки данных</div>;

  const vacancies = data.slice(0, visibleCount);

  const handleShowMore = () => {
    setVisibleCount(data.length);
  };

  const handleToggleExpand = (vacancyId: string) => {
    setExpandedVacancy(expandedVacancy === vacancyId ? null : vacancyId);
  };

  return (
    <Box className={styles.container}>
      {vacancies.map((vacancy) => (
        <Box
          key={vacancy.id}
          className={`${styles.card} ${expandedVacancy === vacancy.id ? styles.expanded : ''}`}
        >
          <Box className={styles.cardHeader}>
            <Typography variant="h6">{vacancy.title}</Typography>
            <Typography variant="subtitle1">{vacancy.salary}</Typography>
          </Box>
          <Typography variant="body2" className={styles.short_description}>
            {vacancy.short_description}
          </Typography>

          {expandedVacancy === vacancy.id ? (
            <Box className={styles.expandedContent}>
              <Box className={styles.column}>
                <Typography variant="body2" className={styles.paragraph}>
                  <strong>Требования:</strong> {vacancy.requirements}
                </Typography>
                <Typography variant="body2" className={styles.paragraph}>
                  <strong>Условия:</strong> {vacancy.offers}
                </Typography>
                <Typography variant="body2" className={styles.paragraph}>
                  <strong>Задачи:</strong> {vacancy.tasks}
                </Typography>
              </Box>
              <Box className={styles.column}>
                <Typography variant="body2" className={styles.paragraph}>
                  <strong>Дата публикации:</strong> {vacancy.publication_date}
                </Typography>
                <Typography variant="body2" className={styles.paragraph}>
                  <strong>Контакты:</strong> {vacancy.contact.first_name}{' '}
                  {vacancy.contact.last_name}
                </Typography>
                <Typography variant="body2" className={styles.paragraph}>
                  <strong>Телефон: </strong>
                  <Link href={`tel: ${vacancy.contact.phone_number}`}>
                    {vacancy.contact.phone_number}
                  </Link>
                </Typography>
                <Typography variant="body2" className={styles.paragraph}>
                  <strong>Email: </strong>
                  <Link href={`mailto: ${vacancy.contact.email}`}>{vacancy.contact.email}</Link>
                </Typography>
                <Typography variant="body2" className={styles.paragraph}>
                  <strong>Telegram: </strong>
                  <Link href={`https://t.me/ ${vacancy.contact.telegram}`} target="_blank">
                    <TelegramIcon />
                  </Link>
                </Typography>
              </Box>
            </Box>
          ) : (
            <>
              <Typography variant="body2" className={styles.paragraph}>
                <strong>Требования:</strong> {vacancy.requirements}
              </Typography>
              <Typography variant="body2" className={styles.paragraph}>
                <strong>Условия:</strong> {vacancy.offers}
              </Typography>
            </>
          )}

          <Box className={styles.button}>
            <Button
              variant="contained"
              color="primary"
              onClick={() => handleToggleExpand(vacancy.id)}
            >
              {expandedVacancy === vacancy.id ? 'Свернуть' : 'Подробнее'}
            </Button>
          </Box>
        </Box>
      ))}
      {visibleCount < data.length && (
        <div className={styles.showMoreButton}>
          <Button
            variant="contained"
            color="primary"
            onClick={handleShowMore}
            className={styles.buttonShowMore}
            style={{ marginBottom: '16px' }}
          >
            Показать ещё
          </Button>
        </div>
      )}
    </Box>
  );
};
