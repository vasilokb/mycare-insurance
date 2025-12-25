import { Box, Typography } from '@mui/material';
import styles from './Information.module.scss';

export const InformationAviation = () => {
  return (
    <div className={styles.information}>
      <Typography variant='h4' gutterBottom={true}>
        Вы можете оформить полис для авиации по России и за рубежом за 5 минут. Он будет отправлен
        на Вашу электронную почту.
      </Typography>
      <Typography variant='subtitle1' gutterBottom={true}>
        В каких случаях поможет полис:
        <ul className={styles.bulletList}>
          <li>Финансовая защита в случае непредвиденных ситуаций.</li>
          <li>Страхование экипажа от несчастного случая.</li>
          <li>Страхование гражданской ответственности перед лицами на борту.</li>
          <li>Дополнительная защита.</li>
        </ul>
      </Typography>
      <div className={styles.container}>
        <Box className={styles.boxContainer}>
          <Typography variant='subtitle1'>
            На стоимость влияет размер страхового покрытия, возраст застрахованного, тип воздушного
            судна,стаж,год выпуска и дополнительные риски.
          </Typography>
        </Box>
      </div>
    </div>
  );
};
