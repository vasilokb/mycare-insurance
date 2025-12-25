import { Box } from '@mui/material';
import Typography from '@mui/material/Typography';
import styles from '../../../components/RiskTabs/TabElem.module.scss';
import Grid from '@mui/material/Grid';

export const InformationCargo = () => {
  return (
    <Box component="div" sx={{ mt: 7 }}>
      <Box component="div" className={styles.itemBackground} sx={{ mb: 2 }}>
        <Typography variant="body1" sx={{ fontWeight: 'medium', mb: 2 }}>
          Добровольное страхование защищает от распространенных рисков, среди которых:
        </Typography>
        <Typography variant="body1" component="div">
          <ul className={styles.bulletList}>
            <li>Пожар, взрыв</li>
            <li>Залив (затопление) квартиры</li>
            <li>Стихийные бедствия</li>
            <li>Кража со взломом (противоправные действия третьих лиц)</li>
          </ul>
        </Typography>
      </Box>
      <Box component="div" className={styles.itemBackground} sx={{ mb: 2 }}>
        <Typography variant="body1" sx={{ fontWeight: 'medium', mb: 2 }}>
          Исключения из страхового покрытия:
        </Typography>
        <Grid container={true} spacing={2}>
          <Grid item={true} xs={6}>
            <ul className={styles.bulletList}>
              <li>Жилье, расположенное за пределами Российской Федерации.</li>
              <li>
                Деревянные бараки с отдельно расположенным туалетом и строения барачного типа.
              </li>
              <li>Квартиры в домах, признанных аварийными и подлежащими сносу.</li>
              <li>Движимое имущество в неработоспособном состоянии.</li>
              <li> Наличные денежные средства в любой валюте.</li>
              <li> Документы различного типа.</li>
            </ul>
          </Grid>
          <Grid item={true} xs={6}>
            <ul className={styles.bulletList}>
              <li>Драгоценные металлы, ценные бумаги.</li>
              <li> Имущество, на которое наложен арест, взыскания и другие ограничения.</li>
              <li> Продукты питания.</li>
              <li> Легковоспламеняющиеся и взрывчатые вещества.</li>
              <li> Домашние и сельскохозяйственные животные.</li>
              <li>
                Предметы ежедневного обихода: лекарства, косметика, бытовая химия, прочие расходные
                материалы.
              </li>
            </ul>
          </Grid>
        </Grid>
      </Box>
      <Box component="div" className={styles.itemBackground}>
        <Typography variant="body1" sx={{ fontWeight: 'medium', mb: 2 }}>
          Какие документы нужны для оформления полиса?
        </Typography>
        <Typography variant="body1">
          Для оформления полиса необходимо всего два документа: паспорт, а также документ,
          подтверждающий право собственности на квартиру (свидетельство о регистрации права
          собственности или выписка из ЕГРН)
        </Typography>
      </Box>
    </Box>
  );
};
