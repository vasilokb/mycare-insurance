import { Box, List, ListItem, ListItemText, Typography } from '@mui/material';
import styles from './Conditions.module.scss';

export const ConditionsAuto = () => {
  return (
    <div className={styles.conditions}>
      <Typography variant='h4' gutterBottom={true} sx={{ mb: 5 }}>
        Автострахование в «MyCare» позволит защитить авто, здоровье, документы при любых инцидентах.
      </Typography>
      <Box component='div' className={styles.itemBackground}>
        <Box>Для оформления страхового полиса авто необходимо:</Box>
        <List>
          <ListItem>
            <ListItemText>
              1. Указать данные страхуемого авто, даты начала и окончания действия полиса, и вид и
              программу страхования
            </ListItemText>
          </ListItem>
          <ListItem>
            <ListItemText>2. Заполнить свои личные данные и отправить заявку.</ListItemText>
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
          <Box component='div'>
            <Typography variant='h6'>Лимит возмещения:</Typography>
            <Typography variant='subtitle1'>До 5 000 000 ₽</Typography>
          </Box>
          <Box>
            <Typography variant='h6'>Оформление полиса:</Typography>{' '}
            <Typography variant='subtitle1'>5 минут</Typography>
          </Box>
          <Box>
            <Typography variant='h6'>Минимальный период страхования:</Typography>{' '}
            <Typography variant='subtitle1'>1 день</Typography>
          </Box>
        </Box>
      </Box>
    </div>
  );
};
