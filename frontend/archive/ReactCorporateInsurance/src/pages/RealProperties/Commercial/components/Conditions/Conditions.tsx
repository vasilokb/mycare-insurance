import { Box, List, ListItem, ListItemText, Typography } from '@mui/material';
import styles from './Conditions.module.scss';

export const Conditions = () => {
  return (
    <div className={styles.conditions}>
      <Typography
        component="div"
        className={styles.itemBackground}
        gutterBottom={true}
        sx={{ mb: 2 }}
      >
        Страхование дома в «MyCare» позволит защитить отделку, домашнее имущество в квартире на
        случай пожара, затопления, кражи со взломом, воздействия стихийных бедствий. Вы можете
        оформить полис страхования квартиры онлайн всего за несколько минут.
      </Typography>
      <Typography
        component="div"
        className={styles.itemBackground}
        gutterBottom={true}
        sx={{ mb: 5 }}
      >
        Вы можете оформить полис страхования коммерческой недвижимости онлайн всего за несколько
        минут.
      </Typography>
      <Box component="div" className={styles.itemBackground}>
        <Box>Для страхования коммерческой недвижимости Вашей компании достаточно:</Box>
        <List>
          <ListItem>
            <ListItemText>
              1. Выполнить расчет стоимости страхового полиса и покрытия, заполнив информацию о
              недвижимости и выбрав покрываемые риски.
            </ListItemText>
          </ListItem>
          <ListItem>
            <ListItemText>
              2. Заполнить свои данные и отправить заявку на страхование имущества.
            </ListItemText>
          </ListItem>
          <ListItem>
            <ListItemText>
              3. После подтверждения данных менеджером договор страхования будет отправлен на
              e-mail, указанный Вами при оформлении договора, для ознакомления и оплаты.
            </ListItemText>
          </ListItem>
        </List>
      </Box>
      <Box className={styles.boxContainer}>
        <Box component="div">
          <Typography variant="h6">Сумма страховой защиты:</Typography>
          <Typography variant="subtitle1">от 20 000 ₽ до 500 000 000 ₽</Typography>
        </Box>
        <Box>
          <Typography variant="h6">Срок страхования:</Typography>{' '}
          <Typography variant="subtitle1">от 1 месяца до года</Typography>
        </Box>
      </Box>
    </div>
  );
};
