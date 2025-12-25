import { Container, Typography } from '@mui/material';
import { Breads } from './components/Breads/Breads';
import { ReviewList } from './components/ReviewList/ReviewList';
import { AddReview } from './components/ReviewItem/ReviewItem';
import { PageWithAnimation } from 'shared/components/PageWithAnimation/PageWithAnimation';

export const Review = () => {
  return (
    <PageWithAnimation>
      <Container>
        <Breads />
        <Typography variant="h4" sx={{ marginTop: 2, marginBottom: 1 }}>
          Отзывы клиентов
        </Typography>
        <AddReview />
        <ReviewList />
      </Container>
    </PageWithAnimation>
  );
};
