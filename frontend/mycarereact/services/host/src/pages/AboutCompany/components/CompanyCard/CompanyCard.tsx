import { Box, Container, Typography } from '@mui/material';
import styles from './styles.module.css';

export const CompanyCard: React.FC = () => {
  return (
    <Container maxWidth='md' className={styles.container}>
      <Box>
        <Typography variant='body2' paragraph={true} className={styles.cardDescription}>
          ООО СК «Му Care» - молодая и инновационная страховая компания, которая работает на
          международном и внутреннем рынках и предоставляет защиту для физических и юридических лиц.
        </Typography>
      </Box>
    </Container>
  );
};
