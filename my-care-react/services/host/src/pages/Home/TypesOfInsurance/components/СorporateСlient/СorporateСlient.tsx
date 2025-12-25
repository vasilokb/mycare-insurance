import { Box, Button, Typography } from '@mui/material';
import classNames from 'classnames';
import styles from './СorporateСlient.module.scss';
import propertyImage from '/public/images/property.png';

export const СorporateСlient = () => {
  return (
    <div className={styles.container}>
      <Box
        bgcolor="background.paper"
        boxShadow={2}
        className={classNames(styles.item, styles.item1)}
      >
        <Typography variant="h4" gutterBottom={true}>
          Имущество юридических лиц
        </Typography>
        <Typography sx={{ mt: 2 }} variant="body2" gutterBottom={true}>
          от 500 000 ₽
        </Typography>
        <Typography sx={{ mt: 2 }} variant="body1" gutterBottom={true}>
          Эффективная защита имущества для вашего успеха и безопасности
        </Typography>
        <img
          className={styles.imageWrapper}
          src={propertyImage}
          alt="Изображение 'символ здоровья'"
        />
        <Button sx={{ mt: 3 }} variant="outlined">
          Подробнее
        </Button>
      </Box>
      <Box
        bgcolor="background.paper"
        boxShadow={2}
        className={classNames(styles.item, styles.item2)}
      >
        <div>
          <Typography variant="h4" gutterBottom={true}>
            Страхование специальной техники
          </Typography>
          <Typography sx={{ mt: 2 }} variant="body2" gutterBottom={true}>
            от 600 000 ₽
          </Typography>
          <Typography sx={{ mt: 2 }} variant="body1" gutterBottom={true}>
            Специальное страхование для специальной техники - ваше спокойствие
          </Typography>
          <Button sx={{ mt: 3 }} variant="outlined">
            Подробнее
          </Button>
        </div>
      </Box>
      <Box
        bgcolor="background.paper"
        boxShadow={2}
        className={classNames(styles.item, styles.item3)}
      >
        <div>
          <Typography variant="h4" gutterBottom={true}>
            Киберстрахование
          </Typography>
          <Typography sx={{ mt: 2 }} variant="body2" gutterBottom={true}>
            от 800 000 ₽
          </Typography>
          <Typography sx={{ mt: 2 }} variant="body1" gutterBottom={true}>
            Мы обеспечим безопасность вашей компании в цифровом мире!
          </Typography>
          <Button sx={{ mt: 3 }} variant="outlined">
            Подробнее
          </Button>
        </div>
      </Box>
    </div>
  );
};
