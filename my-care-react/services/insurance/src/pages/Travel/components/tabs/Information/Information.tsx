import { Box, Typography } from '@mui/material';
import styles from './Information.module.scss';

export const Information = () => {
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
          <li> Нужна срочная медицинская помощь из-за несчастного случая или болезни</li>
          <li> Необходимо экстренное стоматологическое лечение</li>
          <li> Поездку пришлось отменить из-за отказа в визе</li>
          <li> Необходимо сообщить об инциденте родственникам и коллегам</li>
          <li> Потеря и хищение документов</li>
          <li> Юридическая ответственность перед третьими лицами</li>
          <li> Необходимость карантина и обсервации</li>
        </ul>
      </Typography>
      <div className={styles.container}>
        <Box className={styles.boxContainer}>
          <Typography variant="subtitle1">
            На стоимость влияет размер страхового покрытия, возраст застрахованного, тип отдыха,
            дополнительные риски.
          </Typography>
          <Typography variant="subtitle1">Для оформления полиса необходим паспорт.</Typography>
        </Box>
      </div>
    </div>
  );
};
