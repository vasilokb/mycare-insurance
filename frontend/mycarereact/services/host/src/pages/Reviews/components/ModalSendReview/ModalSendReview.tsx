import { Box, Button, Modal, Typography, TextField, Rating } from '@mui/material';
import SendIcon from '@mui/icons-material/Send';
import { useState } from 'react';
import { useReviews } from 'entities/info';
import { useForm, useController } from 'react-hook-form';
import { ReviewFormData } from 'pages/Reviews/reviewsData';
import { useNavigate } from 'react-router-dom';
import { zodResolver } from '@hookform/resolvers/zod';
import { reviewShema } from './reviewShema';

export const ModalSendReview: React.FC = () => {
  const { addReview } = useReviews();
  const [modalActive, setModalActive] = useState(false);
  const navigate = useNavigate();
  const [isAuthenticated] = useState(true); // пока что заглушка

  const { control, handleSubmit, reset } = useForm<ReviewFormData>({
    resolver: zodResolver(reviewShema),
    defaultValues: {
      comment: '',
      rating: 1,
    },
    mode: 'onChange',
  });

  const { field: commentField, fieldState: commentFieldState } = useController({
    control,
    name: 'comment',
  });

  const { field: ratingField } = useController({
    control,
    name: 'rating',
  });

  const handleOpenModal = () => {
    if (!isAuthenticated) {
      navigate('/auth');
      return;
    }
    setModalActive(!modalActive);
  };

  const handleCloseModal = () => {
    setModalActive(false);
    reset();
  };

  const onSubmit = async (data: ReviewFormData) => {
    try {
      await addReview({
        data: {
          userId: 'a378b139-5ec4-4684-8e0d-93a800aad558',
          firstName: 'Вася',
          lastName: 'Бочаров',
          shortName: 'ОАО "Rostic\'s"',
          isIndividual: true,
          text: data.comment,
          rating: `${data.rating}`,
        },
        method: 'POST',
        id: 'a378b139-5ec4-4684-8e0d-93a800aad558',
      });
      handleCloseModal();
    } catch (error) {
      console.log(error);
    }
  };

  return (
    <Box>
      <Box style={{ display: 'flex', justifyContent: 'flex-end' }}>
        <Button onClick={handleOpenModal} variant='contained'>
          Оставить отзыв
        </Button>
      </Box>
      <Modal open={modalActive} onClose={handleCloseModal}>
        <Box
          component='form'
          sx={{
            position: 'absolute',
            top: '50%',
            left: '50%',
            transform: 'translate(-50%, -50%)',
            width: 400,
            bgcolor: 'background.paper',
            boxShadow: 24,
            p: 4,
            borderRadius: 2,
          }}
          onSubmit={handleSubmit(onSubmit)}
        >
          <Typography variant='h6' component='h2'>
            Напишите свой отзыв
          </Typography>

          <TextField
            {...commentField}
            label='Отзыв'
            multiline
            rows={4}
            fullWidth
            variant='outlined'
            error={!!commentFieldState.error}
            helperText={commentFieldState.error?.message}
          />
          <Typography component='h2'>Рейтинг:</Typography>

          <Rating
            {...ratingField}
            value={Number(ratingField.value)}
            onChange={(event, newValue) => {
              ratingField.onChange(newValue || 1);
            }}
          />

          <Button type='submit' variant='contained' color='primary' sx={{ mt: 2 }}>
            Отправить <SendIcon sx={{ ml: '5px' }} />
          </Button>
        </Box>
      </Modal>
    </Box>
  );
};
