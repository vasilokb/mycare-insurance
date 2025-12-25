import { Box } from '@mui/material';
import Typography from '@mui/material/Typography';
import styles from './Information.module.scss';

export const Information = () => {
  return (
    <div className={styles.information}>
      <Typography variant="h4" gutterBottom={true}>
        Что можно страховать?
      </Typography>
      <Typography variant="subtitle1" gutterBottom={true}>
        <ul className={styles.bulletList}>
          <li>Здания, отделку, коммуникации (сети,инженерное оборудование)</li>
          <li>Различные видыстанков, машин, оборудования</li>
          <li>Компьютеры и оргтехнику</li>
          <li>Мебель</li>
          <li>Различные виды товарно-материальных ценностей(включая сырье и готовую продукцию)</li>
          <li>Землю и благоустройство</li>
        </ul>
      </Typography>
      <Box className={styles.boxContainer}>
        <Typography variant="h4" gutterBottom={true}>
          От чего может быть застраховано имущество?
        </Typography>
        <Typography variant="subtitle1" gutterBottom={true}>
          <ul className={styles.bulletList}>
            <li>
              Огонь,пожар,удар молнии,взрыва газа, употребляемого для бытовых и промышленных нужд
            </li>
            <li>
              Опасных природных явлений (наводнение, землетрясение, оползень, ураган и др. стихийные
              опасности)
            </li>
            <li>Прорыв труб</li>
            <li>Наезд автомобилей</li>
            <li>
              Падение деревьев, опор, линий электропередач и др. объектов, включая падение
              летательных аппаратов
            </li>
            <li>Бой стекол, зеркал и витрин</li>
            <li>Террористические акты, диверсии</li>
          </ul>
        </Typography>
      </Box>
    </div>
  );
};
