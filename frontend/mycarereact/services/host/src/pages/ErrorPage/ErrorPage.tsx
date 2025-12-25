import { Box, Typography } from '@mui/material';
import styles from './NotFound.module.scss';
import ContentPasteSearchIcon from '@mui/icons-material/ContentPasteSearch';
import { PageWithAnimation } from 'shared/components/PageWithAnimation/PageWithAnimation';

export const ErrorPage = () => {
  return (
    <PageWithAnimation>
      <Box bgcolor='background.default' component='div' className={styles.container}>
        <ContentPasteSearchIcon
          sx={{ width: 200, height: 200, mb: 4, color: 'text.secondary', fill: 'text.secondary' }}
        />
        <Typography mb={4} color='text.secondary' component='p' variant='h5'>
          Произошла непредвиденная ошибка...
        </Typography>
      </Box>
    </PageWithAnimation>
  );
};
