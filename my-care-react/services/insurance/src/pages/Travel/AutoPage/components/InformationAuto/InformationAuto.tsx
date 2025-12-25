import { Box, Typography } from '@mui/material';
import styles from './Information.module.scss';

export const InformationAuto = () => {
  return (
    <div className={styles.information}>
      <Typography variant="h4" gutterBottom={true}>
        Вы можете оформить полис для путешествий по России и за рубежом за 5 минут. Он будет
        отправлен на Вашу электронную почту.
      </Typography>
      <Typography variant="subtitle1" gutterBottom={true}>
        В каких случаях поможет полис:
        <ul className={styles.bulletList}>
          <li>Во время активного отдыха произошла травма</li>
          <li>Из-за болезни нужно досрочно вернуться домой</li>
          <li>Противоправные (умышленные, неосторожные) действия третьих лиц</li>
          <li>Пожар, возгорание, взрыв</li>
          <li>Просадка грунта, провал дорог или мостов, обвал тоннелей</li>
          <li>Стихийные бедствия и опасные природные явления</li>
          <li>Падения на транспортное средство каких-либо инородных предметов</li>
        </ul>
      </Typography>
      <div className={styles.container}>
        <Box className={styles.boxContainer}>
          <Typography variant="subtitle1">
            На стоимость влияет размер страхового покрытия, год выпуска авто, программа и вид
            страхования.
          </Typography>
          <Typography variant="subtitle1">Для оформления полиса необходим паспорт, ПТС.</Typography>
        </Box>
      </div>
    </div>
  );
};
