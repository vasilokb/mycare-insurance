import { Box, Button, Typography } from '@mui/material';
import classNames from 'classnames';
import styles from './PrivateClient.module.scss';
import dmsImage from '/public/images/dms.png';

export const PrivateClient = () => {
  return (
    <div className={styles.container}>
      <Box
        bgcolor="background.paper"
        boxShadow={2}
        className={classNames(styles.item, styles.item1)}
      >
        <Typography variant="h4" gutterBottom={true}>
          Мой ДМС
        </Typography>
        <Typography sx={{ mt: 2 }} variant="body1" gutterBottom={true}>
          Страхование здоровья - ваш надежный щит от неожиданностей
        </Typography>
        <img className={styles.imageWrapper} src={dmsImage} alt="Изображение 'символ здоровья'" />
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
            Путешествие
          </Typography>
          <Typography sx={{ mt: 2 }} variant="body1" gutterBottom={true}>
            Безопасность в каждом шаге – ваше путешествие в надежных руках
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
            Квартира
          </Typography>
          <Typography sx={{ mt: 2 }} variant="body1" gutterBottom={true}>
            Мы гарантируем безопасность вашей квартиры в любое время!
          </Typography>
          <Button sx={{ mt: 3 }} variant="outlined">
            Подробнее
          </Button>
        </div>
      </Box>
    </div>
  );
};
