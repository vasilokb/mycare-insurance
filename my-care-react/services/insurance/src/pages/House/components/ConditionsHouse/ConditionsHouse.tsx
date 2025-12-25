import { Box, List, ListItem, ListItemText, Typography } from '@mui/material';
import styles from './Conditions.module.scss';
import { HowApply } from 'shared/ui/PromoPageBlocks/HowApply/HowApply';

export const ConditionsHouse = () => {
  return (
    <div className={styles.conditions}>
      <Typography variant="h4" gutterBottom={true} sx={{ mb: 5 }}>
        Страхование дома в «MyCare» позволит защитить отделку, домашнее имущество в квартире на
        случай пожара, затопления, кражи со взломом, воздействия стихийных бедствий. Вы можете
        оформить полис страхования квартиры онлайн всего за несколько минут.
      </Typography>
      <Box component="div" className={styles.itemBackground}>
        <Box>Для добровольного страхования Вашей квартиры достаточно:</Box>
        <List>
          <ListItem>
            <ListItemText>
              1. Выполнить расчет стоимости страхового полиса и покрытия, заполнив информацию о доме
              и выбрав программу страхования.
            </ListItemText>
          </ListItem>
          <ListItem>
            <ListItemText>
              2. Заполнить свои личные данные и отправить заявку на страхование дома.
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
      <HowApply />
      <Box className={styles.boxContainer}>
        <Box component="div">
          <Typography variant="h6">Лимит возмещения:</Typography>
          <Typography variant="subtitle1">До 5 000 000 ₽</Typography>
        </Box>
        <Box>
          <Typography variant="h6">Оформление полиса:</Typography>{' '}
          <Typography variant="subtitle1">5 минут</Typography>
        </Box>
        <Box>
          <Typography variant="h6">Минимальный период страхования:</Typography>{' '}
          <Typography variant="subtitle1">1 день</Typography>
        </Box>
      </Box>
    </div>
  );
};
