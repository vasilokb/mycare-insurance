import type { ReactElement } from 'react';
import { Box, Typography } from '@mui/material';

import { Card } from '@packages/shared/src/components';

import styles from './FormFillingPageContainer.module.scss';

type Props = {
  children: ReactElement | ReactElement[];
  title: string;
  subTitle: string;
};

export const FormFillingPageContainer = ({ children, title, subTitle }: Props) => {
  return (
    <Box className={styles.container}>
      <Typography color='primary.main' mb={5} component='h3' variant='h4'>
        {title}
      </Typography>

      <Typography
        sx={{ textIndent: '40px' }}
        textAlign='center'
        fontStyle='italic'
        maxWidth='500px'
        component='p'
        variant='body1'
      >
        {subTitle}
      </Typography>
      <Card className={styles.wrapper}>{children}</Card>
    </Box>
  );
};
