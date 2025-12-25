import { FC, memo } from 'react';
import { Box, Typography } from '@mui/material';

import { HowApplyItem } from 'shared/ui';

import styles from './HowApply.module.scss';

const HowApply: FC = () => {
  return (
    <Box component='section' className={styles.container}>
      <Typography className={styles.title} variant='h4' gutterBottom>
        Как оформить полис
      </Typography>
      <div className={styles.wrapper}>
        <HowApplyItem order={1} text='Заполните заявление на сайте' />
        <HowApplyItem order={2} text='Оплатите полис банковской картой' />
        <HowApplyItem order={3} text='Полис приходит на вашу электронную почту. Проверьте данные' />
      </div>
    </Box>
  );
};

export default memo(HowApply);
