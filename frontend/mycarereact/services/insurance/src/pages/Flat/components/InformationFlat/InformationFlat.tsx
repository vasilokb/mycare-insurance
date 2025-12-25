import { Box, Typography } from '@mui/material';
import styles from './Information.module.scss';

export const InformationFlat = () => {
  return (
    <div className={styles.information}>
      <Typography variant='h6' gutterBottom={true}>
        Добровольное страхование защищает от распространенных рисков, среди которых:
        <Typography variant='subtitle1' gutterBottom={true}>
          <ul className={styles.bulletList}>
            <li>пожар, взрыв;</li>
            <li>залив (затопление) квартиры;</li>
            <li>стихийные бедствия;</li>
            <li>кража со взломом (противоправные действия третьих лиц)</li>
          </ul>
        </Typography>
      </Typography>
      <Typography variant='h6' gutterBottom={true}>
        Исключения из страхового покрытия:
        <Typography variant='subtitle1' gutterBottom={true}>
          <ul className={styles.bulletList}>
            <li>Жилье, расположенное за пределами Российской Федерации.</li>
            <li>Деревянные бараки с отдельно расположенным туалетом и строения барачного типа.</li>
            <li>Квартиры в домах, признанных аварийными и подлежащими сносу.</li>
            <li>Движимое имущество в неработоспособном состоянии.</li>
            <li>Наличные денежные средства в любой валюте.</li>
            <li>Документы различного типа.</li>

            <li>Драгоценные металлы, ценные бумаги.</li>
            <li>Имущество, на которое наложен арест, взыскания и другие ограничения.</li>
            <li>Продукты питания.</li>
            <li>Легковоспламеняющиеся и взрывчатые вещества.</li>
            <li>Домашние и сельскохозяйственные животные.</li>
            <li>
              Предметы ежедневного обихода: лекарства, косметика, бытовая химия, прочие расходные
              материалы.
            </li>
          </ul>
        </Typography>
      </Typography>
      <div className={styles.container}>
        <Box className={styles.boxContainer}>
          <Typography variant='subtitle1'>Какие документы нужны для оформления полиса?</Typography>
          <Typography variant='subtitle1'>
            Для оформления полиса необходимо всего два документа: паспорт, а также документ,
            подтверждающий право собственности на квартиру (свидетельство о регистрации права
            собственности или выписка из ЕГРН)
          </Typography>
        </Box>
      </div>
    </div>
  );
};
