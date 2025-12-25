import { Box, Typography } from '@mui/material';
import type { ReactElement } from 'react';
import styles from './FormFillingPageContainer.module.scss';

type Props = {
  children: ReactElement | ReactElement[];
  title: string;
  subTitle: string;
};

export const FormFillingPageContainer = ({ children, title, subTitle }: Props) => {
  return (
    <Box bgcolor="background.default" color="text.primary" className={styles.container}>
      <Typography color="primary.main" mb={5} component="h3" variant="h4">
        {title}
      </Typography>

      <Typography
        sx={{ textIndent: '40px' }}
        textAlign="center"
        fontStyle="italic"
        maxWidth="500px"
        component="p"
        variant="body1"
      >
        {subTitle}
      </Typography>
      <Box bgcolor="background.paper" color="text.primary" className={styles.wrapper}>
        {children}
      </Box>
    </Box>
  );
};
