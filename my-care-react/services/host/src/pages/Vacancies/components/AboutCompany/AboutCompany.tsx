import { Container, Typography, Box } from '@mui/material';
import styles from './styles.module.css';

export const AboutCompany = () => {
  return (
    <Container maxWidth="md" className={styles.container}>
      <Box>
        <Typography variant="h4" component="h1" gutterBottom={true} className={styles.title}>
          Вакансии
        </Typography>
        <Typography variant="body1" paragraph={true} className={styles.paragraph}>
          Откройте мир возможностей с нашей молодой и современной страховой компанией «My Care»!
          Присоединяйтесь к команде профессионалов, стремящихся обеспечить надёжную защиту вашим
          интересам. Мы предлагаем уникальные страховые продукты, разработанные с учетом последних
          тенденций и потребностей рынка.
        </Typography>
        <Typography variant="body1" paragraph={true} className={styles.paragraph}>
          Не упустите свой шанс присоединиться к команде мечты и стать частью истории успеха нашей
          молодой и современной страховой компании!
        </Typography>
      </Box>
    </Container>
  );
};
