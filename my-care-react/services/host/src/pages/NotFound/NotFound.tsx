import { Box, Button, Typography } from '@mui/material';
import ContentPasteSearchIcon from '@mui/icons-material/ContentPasteSearch';

import { Footer } from 'widgets/Footer/Footer';
import { PageWithAnimation } from 'shared/components/PageWithAnimation/PageWithAnimation';

import styles from './NotFound.module.scss';
import { FC } from 'react';
import { useNavigate } from 'react-router-dom';

export const NotFound: FC = () => {
  const navigate = useNavigate();

  return (
    <PageWithAnimation>
      <Box component="div" className={styles.layout}>
        {/* <Header /> */}
        <Box bgcolor="background.default" component="div" className={styles.container}>
          <ContentPasteSearchIcon
            sx={{ width: 200, height: 200, mb: 4, color: 'text.secondary', fill: 'text.secondary' }}
          />
          <Typography mb={4} color="text.secondary" component="p" variant="h5">
            Запрашиваемая страница не найдена...
          </Typography>
          <Button variant="contained" onClick={() => navigate('/')}>
            <Typography>На главную</Typography>
          </Button>
        </Box>
        <Footer />
      </Box>
    </PageWithAnimation>
  );
};
