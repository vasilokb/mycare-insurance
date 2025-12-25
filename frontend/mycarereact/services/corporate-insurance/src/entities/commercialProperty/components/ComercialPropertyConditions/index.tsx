import { FC, memo } from 'react';
import { Box, Grid, List, ListItem, ListItemText, Typography } from '@mui/material';

import { Card } from '@packages/shared/src/components';

const ComercialPropertyConditions: FC = () => {
  return (
    <div>
      <Card>
        <Typography gutterBottom sx={{ mb: 2 }}>
          Страхование дома в «MyCare» позволит защитить отделку, домашнее имущество в квартире на
          случай пожара, затопления, кражи со взломом, воздействия стихийных бедствий. Вы можете
          оформить полис страхования квартиры онлайн всего за несколько минут.
        </Typography>
        <Typography gutterBottom sx={{ mb: 5 }}>
          Вы можете оформить полис страхования коммерческой недвижимости онлайн всего за несколько
          минут.
        </Typography>
      </Card>
      <br />
      <Card>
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
      </Card>
      <br />
      <Card>
        <Grid container justifyContent='space-evenly'>
          <Box>
            <Typography variant='h6'>Сумма страховой защиты:</Typography>
            <Typography variant='subtitle1'>от 20 000 ₽ до 500 000 000 ₽</Typography>
          </Box>
          <Box>
            <Typography variant='h6'>Срок страхования:</Typography>{' '}
            <Typography variant='subtitle1'>от 1 месяца до года</Typography>
          </Box>
        </Grid>
      </Card>
    </div>
  );
};

export default memo(ComercialPropertyConditions);
