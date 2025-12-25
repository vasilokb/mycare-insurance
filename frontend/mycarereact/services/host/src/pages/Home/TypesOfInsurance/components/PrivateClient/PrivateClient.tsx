import { Box, Typography } from '@mui/material';
import classNames from 'classnames';
import styles from './PrivateClient.module.scss';
import dmsImage from '/public/images/dms.png';
import icon from '/public/icons/rightArrow.png';

export const PrivateClient = () => {
  return (
    <div className={styles.container}>
      <Box className={classNames(styles.grid_container, styles.main_card)}>
        <Typography component='h4' mb={7} fontSize={32} fontWeight={600} color='#272A2F'>
          Мой ДМС
        </Typography>
        <Typography component='p' fontSize={20} mb={7} color='#272A2F'>
          Страхование здоровья - ваш надежный
          <br /> щит от непредвиденных обстоятельств
        </Typography>
        <img className={styles.imageWrapper} src={dmsImage} alt="Изображение 'символ здоровья'" />
      </Box>
      <Box className={classNames(styles.grid_container, styles.purple_card)}>
        <div>
          <Typography component='h4' mb={7} fontSize={32} fontWeight={600} color='#272A2F'>
            Путешествие
          </Typography>
          <Typography component='p' fontSize={20} mb={7} color='#272A2F'>
            Безопасность на
            <br /> каждом шагу – ваше
            <br /> путешествие в<br /> надежных руках
          </Typography>
        </div>
      </Box>
      <Box className={classNames(styles.grid_container, styles.lavender_card)}>
        <div>
          <Typography component='h4' mb={7} fontSize={32} fontWeight={600} color='#272A2F'>
            Квартира
          </Typography>
          <Typography component='p' fontSize={20} mb={7} color='#272A2F'>
            Мы гарантируем
            <br /> безопасность вашей
            <br /> квартиры в любое
            <br /> время!
          </Typography>
        </div>
      </Box>
      <Box
        component='a'
        href='/'
        className={classNames(styles.grid_container, styles.gradient_card)}
      >
        <Typography component='h4' fontSize={32} fontWeight={600} color='#272A2F'>
          Узнать больше
        </Typography>
        <img src={icon} alt='rigth icon arrow' />
      </Box>
    </div>
  );
};
