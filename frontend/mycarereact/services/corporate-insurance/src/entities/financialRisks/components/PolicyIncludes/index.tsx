import { FC, memo } from 'react';
import { Box, Typography } from '@mui/material';

import styles from './PolicyIncludes.module.scss';

const PolicyIncludes: FC = () => {
  return (
    <Box component='section' className={styles.container}>
      <Box className={styles.textBox}>
        <Typography variant='h4' gutterBottom>
          Что входит в полис
        </Typography>
        <Typography variant='subtitle1' gutterBottom>
          Объем медицинских услуг зависит от выбранного варианта программы:
        </Typography>

        <Typography variant='h5' gutterBottom>
          Поликлиника и помощь на дому:
        </Typography>

        <ul className={styles.list}>
          <li className={styles.listElement}>консультации врачей-специалистов</li>
          <li className={styles.listElement}>лабораторные исследования</li>
          <li className={styles.listElement}>инструментальные методы исследования</li>
          <li className={styles.listElement}>вызов врача на дом</li>
          <li className={styles.listElement}>скорая медицинская помощь</li>
          <li className={styles.listElement}>экстренный и неотложный стационар</li>
        </ul>

        <Typography variant='h5' gutterBottom>
          Дополнительно:
        </Typography>

        <ul className={styles.list}>
          <li className={styles.listElement}>стоматология</li>
        </ul>
      </Box>

      <Box className={styles.imageBox}>
        <div className={styles.imageWrapper}>
          <div className={styles.image}> </div>
        </div>
        <div className={styles.imageDecor}> </div>
      </Box>
    </Box>
  );
};
export default memo(PolicyIncludes);
