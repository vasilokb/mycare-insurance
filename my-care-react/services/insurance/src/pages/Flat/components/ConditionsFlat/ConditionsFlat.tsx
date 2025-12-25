import { Box, List, ListItem, ListItemText, Typography } from '@mui/material';
import styles from './Conditions.module.scss';

export const ConditionsFlat = () => {
  return (
    <div className={styles.conditions}>
      <Typography variant="h6" gutterBottom={true} sx={{ mb: 5 }}>
        Страхование квартиры в «MyCare» позволит защитить отделку, домашнее имущество в квартире на
        случай пожара, затопления, кражи со взломом, воздействия стихийных бедствий. Вы можете
        оформить полис страхования квартиры онлайн всего за несколько минут.
      </Typography>
      <Box component="div" className={styles.itemBackground}>
        <Box>Для добровольного страхования Вашей квартиры достаточно:</Box>
        <List>
          <ListItem>
            <ListItemText>
              1. Выполнить расчет стоимости страхового полиса и покрытия, заполнив информацию о
              квартире и выбрав покрываемые риски.
            </ListItemText>
          </ListItem>
          <ListItem>
            <ListItemText>
              2. Заполнить свои личные данные и отправить заявку на страхование квартиры.
            </ListItemText>
          </ListItem>
          <ListItem>
            <ListItemText>
              3. После подтверждения данных менеджером договор страхования будет отправлен на
              e-mail, указанный Вами при оформлении договора, для ознакомления и оплаты.
            </ListItemText>
          </ListItem>
          <ListItem>
            <ListItemText>
              4. После согласования и оплаты полис будет отправлен на указанный при оформлении
              e-mail и отображаться в личном кабинете.
            </ListItemText>
          </ListItem>
        </List>
        <Box className={styles.boxContainer}>
          <Box component="div">
            <Typography variant="h6">Лимит возмещения:</Typography>
            <Typography variant="subtitle1">До 1 500 000 ₽</Typography>
          </Box>
          <Box>
            <Typography variant="h6">Оформление полиса:</Typography>{' '}
            <Typography variant="subtitle1">За 3 минуты</Typography>
          </Box>
          <Box>
            <Typography variant="h6">Минимальный период:</Typography>{' '}
            <Typography variant="subtitle1">1 день</Typography>
          </Box>
        </Box>
      </Box>
    </div>
  );
};
