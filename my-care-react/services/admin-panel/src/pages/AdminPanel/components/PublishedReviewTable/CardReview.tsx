import { Button, TableCell, TableRow, TextField, Typography } from '@mui/material';
import styles from './styles.module.css';
import { Review } from '../../mockReviews';
import { BlockModal } from '../BlockModal/BlockModal';
import { useState } from 'react';
type Props = {
  currentReviews: Review[];
};

export const CardReview = (props: Props) => {
  const [responseTexts, setResponseTexts] = useState<{ [key: number]: string }>({});
  const [errors, setErrors] = useState<{ [key: number]: string }>({});
  const [editMode, setEditMode] = useState<{ [key: number]: boolean }>({});
  const validateInput = (id: number, value: string) => {
    const regex = /^[а-яА-Яa-zA-Z0-9?!@$%*\-.,\s]+$/;
    if (value.length < 6) {
      setErrors((prev) => ({
        ...prev,
        [id]: 'Недостаточное количество символов',
      }));
    } else if (value.length > 500) {
      setErrors((prev) => ({
        ...prev,
        [id]: 'Количество символов больше 500',
      }));
    } else if (!regex.test(value)) {
      setErrors((prev) => ({
        ...prev,
        [id]: 'Недопустимые символы',
      }));
    } else {
      setErrors((prev) => ({
        ...prev,
        [id]: '',
      }));
    }
  };
  const handleInputChange = (id: number, value: string) => {
    validateInput(id, value);
    setResponseTexts((prev) => ({
      ...prev,
      [id]: value,
    }));
  };

  const [isModalOpen, setIsModalOpen] = useState(false);

  const handleOpenModal = () => {
    setIsModalOpen(true);
  };

  const handleCloseModal = () => {
    setIsModalOpen(false);
  };

  const handleEditClick = (id: number) => {
    setEditMode((prev) => ({
      ...prev,
      [id]: true,
    }));
  };

  const handleSaveClick = (id: number) => {
    if (!errors[id]) {
      setEditMode((prev) => ({
        ...prev,
        [id]: false,
      }));
    }
  };
  return (
    <>
      {props.currentReviews.map((review: Review) => (
        <TableRow key={review.feedback_id}>
          <TableCell
            className={styles.tableCell}
            sx={{ borderBottom: '1px solid rgb(196 195 195)' }}
          >
            {review.feedback_id}
          </TableCell>
          <TableCell
            className={styles.tableCell}
            sx={{ borderBottom: '1px solid rgb(196 195 195)' }}
          >
            {review.user_name}
          </TableCell>
          <TableCell
            className={styles.tableCell}
            sx={{ borderBottom: '1px solid rgb(196 195 195)' }}
          >
            {review.rating}
          </TableCell>
          <TableCell
            className={styles.tableCell}
            sx={{ borderBottom: '1px solid rgb(196 195 195)' }}
          >
            {review.publication_date}
          </TableCell>
          <TableCell
            className={styles.tableCell}
            sx={{ borderBottom: '1px solid rgb(196 195 195)' }}
          >
            <Typography>{review.text}</Typography>
            <Typography variant="subtitle2" style={{ marginTop: '10px' }}>
              Ответ компании:
            </Typography>
            {editMode[review.feedback_id] ? (
              <TextField
                label="Изменить ответ"
                variant="outlined"
                fullWidth={true}
                margin="normal"
                value={responseTexts[review.feedback_id] || ''}
                onChange={(e) => handleInputChange(review.feedback_id, e.target.value)}
                error={!!errors[review.feedback_id]}
                helperText={errors[review.feedback_id]}
              />
            ) : (
              <Typography>
                {review.ins_response ? review.ins_response : 'Без ответа компании'}
              </Typography>
            )}
          </TableCell>
          <TableCell
            className={styles.tableCell}
            sx={{ borderBottom: '1px solid rgb(196 195 195)' }}
          >
            {editMode[review.feedback_id] ? (
              <Button
                variant="contained"
                color="primary"
                size="small"
                className={styles.actionButton}
                onClick={() => handleSaveClick(review.feedback_id)}
                disabled={!!errors[review.feedback_id]}
                style={{ padding: '5px', fontSize: '11px' }}
              >
                Сохранить
              </Button>
            ) : (
              <Button
                variant="contained"
                color="primary"
                size="small"
                className={styles.actionButton}
                onClick={() => handleEditClick(review.feedback_id)}
                style={{ padding: '5px', fontSize: '11px' }}
              >
                Изменить ответ
              </Button>
            )}
            <Button
              variant="contained"
              color="error"
              size="small"
              className={styles.actionButton}
              onClick={handleOpenModal}
              style={{ padding: '5px', fontSize: '11px', marginTop: '5px' }}
            >
              Заблокировать
            </Button>
            <BlockModal open={isModalOpen} onClose={handleCloseModal} />
          </TableCell>
        </TableRow>
      ))}
    </>
  );
};
