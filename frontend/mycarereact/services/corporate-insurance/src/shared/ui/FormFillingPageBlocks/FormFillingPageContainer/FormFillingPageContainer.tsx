import { Box, Typography } from '@mui/material';
import { FC, ReactElement } from 'react';

import { Link } from 'shared/ui';
import { Card, Breadcrumbs } from '@packages/shared/src/components';

import styles from './FormFillingPageContainer.module.scss';

interface IProps {
  children: ReactElement | ReactElement[];
  links: Link[];
  title: string;
  subTitle?: string;
}

export const FormFillingPageContainer: FC<IProps> = ({ children, links, title, subTitle }) => {
  return (
    <Box className={styles.root_container}>
      <Box className={styles.container}>
        <Breadcrumbs links={links} />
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
    </Box>
  );
};
