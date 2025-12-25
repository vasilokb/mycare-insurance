import { Box, Typography } from '@mui/material';
import styles from './HowUsePolicy.module.scss';
import ShieldIcon from '/public/icons/shield.svg';

export const HowUsePolicy = () => {
  return (
    <Box component="section" className={styles.container}>
      <Typography className={styles.title} variant="h4" gutterBottom={true}>
        Как воспользоваться полисом
      </Typography>
      <div className={styles.contentWrapper}>
        <Box component="div" className={styles.imageBox}>
          <div className={styles.imageWrapper}>
            <div className={styles.image}> </div>
          </div>
          <div className={styles.imageDecor}> </div>
        </Box>

        <Box component="div" className={styles.textBox}>
          <ol className={styles.list}>
            <Box bgcolor="background.paper" component="li" className={styles.listElement}>
              <Typography className={styles.listElementTitle} variant="body1" gutterBottom={true}>
                Зарегистрируйтесь в личном кабинете на сайте MyCare.com
              </Typography>
              <Typography className={styles.listElementText} variant="body1" gutterBottom={true}>
                Понадобится паспорт, электронная почта и банковская карта для оплаты франшизы
              </Typography>
              <span className={styles.iconWrapper}>
                1
                <ShieldIcon className={styles.icon} />
              </span>
            </Box>
            <Box bgcolor="background.paper" component="li" className={styles.listElement}>
              <Typography className={styles.listElementTitle} variant="body1" gutterBottom={true}>
                Выберите клинику в Личном кабинете
              </Typography>
              <Typography className={styles.listElementText} variant="body1" gutterBottom={true}>
                Позвоните по номеру +7 (495) 177-37-37 или в регистратуру клиники и запишитесь на
                удобное время
              </Typography>
              <span className={styles.iconWrapper}>
                2
                <ShieldIcon className={styles.icon} />
              </span>
            </Box>
            <Box bgcolor="background.paper" component="li" className={styles.listElement}>
              <Typography className={styles.listElementTitle} variant="body1" gutterBottom={true}>
                Для вызова скорой или экстренной госпитализации
              </Typography>
              <Typography className={styles.listElementText} variant="body1" gutterBottom={true}>
                Позвоните по телефону +7 (495) 177-37-37, назовите ФИО и номер полиса и опишите
                проблему
              </Typography>
              <span className={styles.iconWrapper}>
                3
                <ShieldIcon className={styles.icon} />
              </span>
            </Box>
          </ol>
        </Box>
      </div>
    </Box>
  );
};
