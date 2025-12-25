import { Box, List, ListItem, ListItemText, Typography } from '@mui/material';
import styles from '../../../components/RiskTabs/TabElem.module.scss';

export const ConditionalCargo = () => {
  return (
    <Box component="div" sx={{ mt: 7 }}>
      <Box component="div" className={styles.itemBackground} sx={{ mb: 2 }}>
        <Box sx={{ mb: 2 }}>
          Страхование квартиры в «MyCare» позволит защитить отделку, домашнее имущество в квартире
          на случай пожара, затопления, кражи со взломом, воздействия стихийных бедствий. Вы можете
          оформить полис страхования квартиры онлайн всего за несколько минут.
        </Box>
        <Typography variant="h6" component="h6">
          Для добровольного страхования Вашей квартиры достаточно:
        </Typography>{' '}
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
        </List>
      </Box>
      <Box component="div" className={styles.itemBackground}>
        <Box sx={{ mb: 2 }}>
          <Typography variant="h6" component="h6">
            Лимит возмещения:
          </Typography>
          До 1 500 000 ₽
        </Box>
        <Box sx={{ mb: 2 }}>
          <Typography variant="h6" component="h6">
            Оформить полис:
          </Typography>{' '}
          За 3 минуты
        </Box>
        <Box sx={{ mb: 2 }}>
          <Typography variant="h6" component="h6">
            Минимальный период:
          </Typography>{' '}
          1 день
        </Box>
      </Box>
    </Box>
  );
};
