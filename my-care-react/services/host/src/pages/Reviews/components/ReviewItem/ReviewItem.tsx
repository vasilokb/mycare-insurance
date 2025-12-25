import { useState } from 'react';
import { Box, Button, Modal, TextField, Typography, Rating } from '@mui/material';
import { useTheme } from '@mui/material/styles';
import { useAddReviewMutation } from 'redux/service/GetInfoService';

export const AddReview: React.FC = () => {
  const [addReview] = useAddReviewMutation();
  const theme = useTheme();
  const [open, setOpen] = useState(false);
  const [reviewText, setReviewText] = useState('');
  const [error, setError] = useState('');
  const [rating, setRating] = useState<number | null>(null);
  const [submitted, setSubmitted] = useState(false);
  // const [loading, setLoading] = useState(false);
  const [submitError, setSubmitError] = useState('');

  const handleOpen = () => setOpen(true);
  const handleClose = () => {
    setOpen(false);
    setReviewText('');
    setRating(null);
    // setError('');
    setSubmitError('');
  };

  const handleChange = (event: React.ChangeEvent<HTMLInputElement>) => {
    const value = event.target.value;
    if (/[^a-zA-Z0-9А-Яа-яёЁ\s.,?!]/.test(value)) {
      // setError('Недопустимые символы');
    } else if (value.length > 500) {
      // setError('Количество символов больше 500');
    } else {
      // setError('');
    }
    setReviewText(value);
  };

  const handleSubmit = async () => {
    try {
      await addReview({
        id: '755a6a92-e97f-41a5-abe5-3c8f9e5e2f6a',
        user_id: '23630d76-5bed-4186-b1fc-7e0ac5aab55a',
        is_individual: true,
        first_name: 'Иван',
        last_name: 'Иванов',
        short_name: 'ООО Ракета',
        text: 'Тестовый текст',
        rating: '4',
        start_datetime: '2024-12-12 10:45:03+00',
      }).unwrap();
    } catch (error) {
      setSubmitted(false);
      setError(error);
      // console.error('Ошибка при добавлении отзыва:', error);
    }

    // if (!error && reviewText.length <= 500 && reviewText.length > 0 && rating !== null) {
    //   setLoading(true); // Установить состояние загрузки
    //   setSubmitError(''); // Очистить предыдущие ошибки

    //   try {
    //     await sendReview({
    //       // user_id: '579e7951-7424-40dc-a9d5-364f885bf22e',
    //       is_individual: true,
    //       text: reviewText,
    //       rating: rating.toString(),
    //     }); // Используйте соответствующие значения для user_id и is_individual
    //     setSubmitted(true);
    //     setTimeout(() => {
    //       setSubmitted(false);
    //       setReviewText('');
    //       setRating(null);
    //       handleClose();
    //     }, 2000);
    //   } catch (err) {
    //     setSubmitError('Ошибка при отправке отзыва. Пожалуйста, попробуйте еще раз.'); // Установить сообщение об ошибке
    //   } finally {
    //     setLoading(false); // Сбросить состояние загрузки
    //   }
    // }
  };

  return (
    <Box>
      <Box style={{ display: 'flex', justifyContent: 'flex-end' }} component="div">
        <Button
          variant="contained"
          onClick={handleOpen}
          sx={{ bgcolor: theme.palette.primary.main }}
        >
          Оставить отзыв
        </Button>
      </Box>
      <Modal open={open} onClose={handleClose}>
        <Box
          sx={{
            position: 'absolute',
            top: '50%',
            left: '50%',
            transform: 'translate(-50%, -50%)',
            maxHeight: '600px',
            maxWidth: '800px',
            bgcolor: theme.palette.background.paper,
            border: `2px solid ${theme.palette.primary.main}`,
            boxShadow: 24,
            padding: 2,
          }}
        >
          {submitted ? (
            <Typography variant="h6" color="textPrimary">
              Спасибо! Отзыв появится после проверки.
            </Typography>
          ) : (
            <>
              <Typography variant="h6" color="textPrimary">
                Напишите свой отзыв
              </Typography>
              <TextField
                fullWidth={true}
                multiline={true}
                rows={4}
                variant="outlined"
                margin="normal"
                placeholder="Напишите свой отзыв подробнее"
                value={reviewText}
                onChange={handleChange}
                error={!!error}
                // helperText={error}
              />
              <Typography component="legend" color="textPrimary">
                Оценка:
              </Typography>
              <Rating
                name="review-rating"
                value={rating}
                onChange={(event, newValue) => setRating(newValue)}
                sx={{ marginBottom: 2 }}
              />
              {submitError && (
                <Typography variant="body2" color="error">
                  {submitError}
                </Typography>
              )}
              <Button
                variant="contained"
                onClick={handleSubmit}
                disabled={true}
                // disabled={!!error || reviewText.length === 0 || rating === null || loading}
              >
                {/* {loading ? 'Отправка...' : 'Отправить отзыв'} */}
              </Button>
            </>
          )}
        </Box>
      </Modal>
    </Box>
  );
};
