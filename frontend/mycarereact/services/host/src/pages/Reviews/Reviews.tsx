import { Container, Typography } from '@mui/material';
import { Breads } from './components/Breads/Breads';
import { ReviewList } from './components/ReviewList/ReviewList';
import { PageWithAnimation } from 'shared/components/PageWithAnimation/PageWithAnimation';
import { ModalSendReview } from './components/ModalSendReview/ModalSendReview';

export const Review = () => {
  return (
    <PageWithAnimation>
      <Container>
        <Breads />
        <Typography variant='h4' sx={{ marginTop: 2, marginBottom: 1 }}>
          Отзывы клиентов
        </Typography>
        <ModalSendReview />
        <ReviewList />
      </Container>
    </PageWithAnimation>
  );
};
