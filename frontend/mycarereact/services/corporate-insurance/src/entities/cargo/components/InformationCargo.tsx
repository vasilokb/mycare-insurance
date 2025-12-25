import { FC, memo } from 'react';
import { Box, Typography, Grid } from '@mui/material';

import { BulletList } from 'shared/ui';
import { Card } from '@packages/shared/src/components';

const InformationCargo: FC = () => {
  return (
    <Box sx={{ mt: 7 }}>
      <Card sx={{ mb: 2 }}>
        <Typography variant='body1' sx={{ fontWeight: 'medium', mb: 2 }}>
          Добровольное страхование защищает от распространенных рисков, среди которых:
        </Typography>
        <Typography variant='body1' component='div'>
          <BulletList
            list={[
              'Пожар, взрыв.',
              'Залив (затопление) квартиры.',
              'Стихийные бедствия.',
              'Кража со взломом (противоправные действия третьих лиц).',
            ]}
          />
        </Typography>
      </Card>
      <Card sx={{ mb: 2 }}>
        <Typography variant='body1' sx={{ fontWeight: 'medium', mb: 2 }}>
          Исключения из страхового покрытия:
        </Typography>
        <Grid container spacing={2}>
          <Grid item xs={6}>
            <BulletList
              list={[
                'Жилье, расположенное за пределами Российской Федерации.',
                'Деревянные бараки с отдельно расположенным туалетом и строения барачного типа.',
                'Квартиры в домах, признанных аварийными и подлежащими сносу.',
                'Движимое имущество в неработоспособном состоянии.',
                'Наличные денежные средства в любой валюте.',
                'Документы различного типа.',
              ]}
            />
          </Grid>
          <Grid item xs={6}>
            <BulletList
              list={[
                'Драгоценные металлы, ценные бумаги.',
                'Имущество, на которое наложен арест, взыскания и другие ограничения.',
                'Продукты питания.',
                'Легковоспламеняющиеся и взрывчатые вещества.',
                'Домашние и сельскохозяйственные животные.',
                'Предметы ежедневного обихода: лекарства, косметика, бытовая химия, прочие расходные материалы.',
              ]}
            />
          </Grid>
        </Grid>
      </Card>
      <Card>
        <Typography variant='h5'>Какие документы нужны для оформления полиса?</Typography>
        <Typography variant='body1'>
          Для оформления полиса необходимо всего два документа: паспорт, а также документ,
          подтверждающий право собственности на квартиру (свидетельство о регистрации права
          собственности или выписка из ЕГРН)
        </Typography>
      </Card>
    </Box>
  );
};

export default memo(InformationCargo);
