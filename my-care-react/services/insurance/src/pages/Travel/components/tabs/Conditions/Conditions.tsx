import { Box, List, ListItem, ListItemText, Typography } from '@mui/material';
import styles from './Conditions.module.scss';

export const Conditions = () => {
  return (
    <div className={styles.conditions}>
      <Typography variant="h4" gutterBottom={true} sx={{ mb: 5 }}>
        Туристическое страхование в «MyCare» позволит защитить здоровье, документы и деньги при
        любых проблемах во время путешествия.
      </Typography>
      <Box component="div" className={styles.itemBackground}>
        <Box>Для оформления туристического полиса необходимо:</Box>
        <List>
          <ListItem>
            <ListItemText>
              1. Указать возраст, страну посещения, даты поездки и виды спорта
            </ListItemText>
          </ListItem>
          <ListItem>
            <ListItemText>2. Заполнить свои личные данные и отправить заявку</ListItemText>
          </ListItem>
          <ListItem>
            <ListItemText>
              3. После подтверждения данных менеджером договор страхования будет отправлен на
              e-mail, указанный Вами при оформлении договора, для ознакомления и оплаты
            </ListItemText>
          </ListItem>
          <ListItem>
            <ListItemText>
              4. После согласования и оплаты полис будет отправлен на указанный при оформлении
              e-mail и отображаться в личном кабинете
            </ListItemText>
          </ListItem>
        </List>
        <Box className={styles.boxContainer}>
          <Box component="div">
            <Typography variant="h6">Лимит возмещения:</Typography>
            <Typography variant="subtitle1">
              На стоимость влияет размер страхового покрытия, возраст застрахованного, тип отдыха,
              дополнительные риски.
            </Typography>
          </Box>
          <Box>
            <Typography variant="h6">Оформление полиса:</Typography>{' '}
            <Typography variant="subtitle1">
              На стоимость влияет размер страхового покрытия, возраст застрахованного, тип отдыха,
              дополнительные риски.
            </Typography>
          </Box>
          <Box>
            <Typography variant="h6">Минимальный период страхования:</Typography>{' '}
            <Typography variant="subtitle1">
              На стоимость влияет размер страхового покрытия, возраст застрахованного, тип отдыха,
              дополнительные риски.
            </Typography>
          </Box>
        </Box>
      </Box>
    </div>
  );
};
