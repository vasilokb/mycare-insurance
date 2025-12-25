import { FC, memo } from 'react';

import { Typography } from '@mui/material';
import styles from './ComercialPropertyInformation.module.scss';
import { Card } from '@packages/shared/src/components';

const ComercialPropertyInformation: FC = () => {
  return (
    <>
      <Card>
        <Typography variant='h4' gutterBottom>
          Что можно страховать?
        </Typography>
        <ul className={styles.bulletList}>
          <li>Здания, отделку, коммуникации (сети,инженерное оборудование)</li>
          <li>Различные видыстанков, машин, оборудования</li>
          <li>Компьютеры и оргтехнику</li>
          <li>Мебель</li>
          <li>Различные виды товарно-материальных ценностей(включая сырье и готовую продукцию)</li>
          <li>Землю и благоустройство</li>
        </ul>
      </Card>
      <br />
      <Card>
        <Typography variant='h4' gutterBottom>
          От чего может быть застраховано имущество?
        </Typography>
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
            Падение деревьев, опор, линий электропередач и др. объектов, включая падение летательных
            аппаратов
          </li>
          <li>Бой стекол, зеркал и витрин</li>
          <li>Террористические акты, диверсии</li>
        </ul>
      </Card>
    </>
  );
};

export default memo(ComercialPropertyInformation);
