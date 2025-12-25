import { Footer } from 'widgets/Footer/Footer';
import styles from './NotFound.module.scss';
// eslint-disable-next-line @typescript-eslint/ban-ts-comment
// @ts-expect-error
import Header from 'header/Header';
import { Box, Typography } from '@mui/material';
import ContentPasteSearchIcon from '@mui/icons-material/ContentPasteSearch';
import { PageWithAnimation } from 'shared/components/PageWithAnimation/PageWithAnimation';

export const NotFound = () => {
  return (
    <PageWithAnimation>
      <Box component="div" className={styles.layout}>
        <Header />
        <Box bgcolor="background.default" component="div" className={styles.container}>
          <ContentPasteSearchIcon
            sx={{ width: 200, height: 200, mb: 4, color: 'text.secondary', fill: 'text.secondary' }}
          />
          <Typography mb={4} color="text.secondary" component="p" variant="h5">
            Запрашиваемая страница не найдена...
          </Typography>
        </Box>
        <Footer />
      </Box>
    </PageWithAnimation>
  );
};
