import { useMemo, useState } from 'react';
import { Typography, Box, Button, Link } from '@mui/material';
import TelegramIcon from '@mui/icons-material/Telegram';
import styles from './styles.module.css';
import { useVacancies } from 'entities/info';

export const VacanciesList = () => {
  const [visibleCount, setVisibleCount] = useState(10);
  const [expandedVacancy, setExpandedVacancy] = useState(null);

  const { isLoading, isError, vacancies, error } = useVacancies();

  const slicedVacancies = useMemo(
    () => [...vacancies].slice(0, visibleCount),
    [vacancies, visibleCount]
  );
  if (isLoading) return <Typography>Загрузка...</Typography>;
  if (isError)
    return (
      <Typography variant='h5' sx={{ my: 2 }}>
        {(error as { status: number })?.status === 404
          ? 'Сейчас нет доступных вакансий'
          : 'Произшла ошибка'}
      </Typography>
    );

  const handleShowMore = () => {
    setVisibleCount(vacancies.length);
  };

  const handleToggleExpand = (vacancyId: string) => {
    setExpandedVacancy(expandedVacancy === vacancyId ? null : vacancyId);
  };

  return (
    <Box className={styles.container}>
      {slicedVacancies.map((vacancy) => (
        <Box
          key={vacancy.vacancyId}
          className={`${styles.card} ${expandedVacancy === vacancy.vacancyId ? styles.expanded : ''}`}
        >
          <Box className={styles.cardHeader}>
            <Typography variant='h6'>{vacancy.title}</Typography>
            <Typography variant='subtitle1'>{vacancy.salary}</Typography>
          </Box>
          <Typography variant='body2' className={styles.short_description}>
            {vacancy.descriptionShort}
          </Typography>

          {expandedVacancy === vacancy.vacancyId ? (
            <Box className={styles.expandedContent}>
              <Box className={styles.column}>
                <Typography variant='body2' className={styles.paragraph}>
                  <strong>Требования:</strong> {vacancy.requirements}
                </Typography>
                <Typography variant='body2' className={styles.paragraph}>
                  <strong>Условия:</strong> {vacancy.offers}
                </Typography>
                <Typography variant='body2' className={styles.paragraph}>
                  <strong>Задачи:</strong> {vacancy.tasks}
                </Typography>
              </Box>
              <Box className={styles.column}>
                <Typography variant='body2' className={styles.paragraph}>
                  <strong>Дата публикации:</strong> {vacancy.publicationDate}
                </Typography>
                <Typography variant='body2' className={styles.paragraph}>
                  <strong>Контакты:</strong> {vacancy.contact.firstName} {vacancy.contact.lastName}
                </Typography>
                <Typography variant='body2' className={styles.paragraph}>
                  <strong>Телефон: </strong>
                  <Link href={`tel: ${vacancy.contact.phoneNumber}`}>
                    {vacancy.contact.phoneNumber}
                  </Link>
                </Typography>
                <Typography variant='body2' className={styles.paragraph}>
                  <strong>Email: </strong>
                  <Link href={`mailto: ${vacancy.contact.email}`}>{vacancy.contact.email}</Link>
                </Typography>
                <Typography variant='body2' className={styles.paragraph}>
                  <strong>Telegram: </strong>
                  <Link href={`https://t.me/ ${vacancy.contact.telegram}`} target='_blank'>
                    <TelegramIcon />
                  </Link>
                </Typography>
              </Box>
            </Box>
          ) : (
            <>
              <Typography variant='body2' className={styles.paragraph}>
                <strong>Требования:</strong> {vacancy.requirements}
              </Typography>
              <Typography variant='body2' className={styles.paragraph}>
                <strong>Условия:</strong> {vacancy.offers}
              </Typography>
            </>
          )}

          <Box className={styles.button}>
            <Button
              variant='contained'
              color='primary'
              onClick={() => handleToggleExpand(vacancy.vacancyId)}
            >
              {expandedVacancy === vacancy.vacancyId ? 'Свернуть' : 'Подробнее'}
            </Button>
          </Box>
        </Box>
      ))}
      {visibleCount < vacancies.length && (
        <div className={styles.showMoreButton}>
          <Button
            variant='contained'
            color='primary'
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
