import { Box, Typography } from '@mui/material';
import styles from './Information.module.scss';
import { HowApply } from 'shared/ui/PromoPageBlocks/HowApply/HowApply';

export const InformationHouse = () => {
  return (
    <div className={styles.information}>
      <Typography variant="h4" gutterBottom={true}>
        Добровольное страхование защищает от распространенных рисков, среди которых:
      </Typography>
      <Typography variant="subtitle1" gutterBottom={true}>
        <ul className={styles.bulletList}>
          <li>Пожар, (включая поджог или удар молнией);</li>
          <li>Взрыв газа;</li>
          <li>
            Затопление водой или жидкостью из водопроводных, канализационных, отопительных систем и
            систем пожаротушения;
          </li>
          <li>Стихийные бедствия;</li>
          <li>Кража со взломом (противоправные действия третьих лиц);</li>
        </ul>
      </Typography>
      <HowApply />
      <Box className={styles.boxContainer}>
        <Typography variant="h4" gutterBottom={true}>
          Исключения из страхового покрытия:
        </Typography>
        <Typography variant="subtitle1" gutterBottom={true}>
          <ul className={styles.bulletList}>
            <li>Жилье, расположенное за пределами Российской Федерации.</li>
            <li>Деревянные бараки с отдельно расположенным туалетом и строения барачного типа.</li>
            <li>Имущество, на которое наложен арест, взыскания и другие ограничения.</li>
            <li>Легковоспламеняющиеся и взрывчатые вещества.</li>
            <li>Домашние и сельскохозяйственные животные.</li>
            <li>
              Предметы ежедневного обихода: лекарства, косметика, бытовая химия, прочие расходные
              материалы.
            </li>
            <li> Продукты питания.</li>
          </ul>
        </Typography>
      </Box>
      <Box className={styles.boxContainer}>
        <Typography variant="subtitle1">Какие документы нужны для оформления полиса?</Typography>
        <Typography variant="subtitle1">
          Для оформления полиса необходимо всего два документа: паспорт, а также документ,
          подтверждающий право собственности на квартиру (свидетельство о регистрации права
          собственности или выписка из ЕГРН)
        </Typography>
      </Box>
    </div>
  );
};
