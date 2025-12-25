import { Button, TableBody, TableCell, TableRow, TextField, Typography } from '@mui/material';
import styles from './styles.module.css';
import { useState } from 'react';
import { TReview, TReviewProps } from 'pages/Contracts/types/types';
import { dateUtils } from '@packages/shared/src/utils';
import { useAddReviewMutation } from '@packages/shared/src/entities/info';
import { ModalResult } from '@packages/shared/src/components/Modal/index';
import { BlockReviewButon } from '../BlockReviewButton/BlockReviewButton';
import { ReviewStatus } from 'shared/constants/review.constants';

const cellProps = {
  className: styles.tableCell,
  sx: {
    borderBottom: '1px solid rgb(196 195 195)',
    textAlign: 'center',
    verticalAlign: 'middle',
  },
};

export const CardReview = ({ currentReviews }: TReviewProps) => {
  const [responseTexts, setResponseTexts] = useState<{ [key: string]: string }>({});
  const [errors, setErrors] = useState<{ [key: string]: string }>({});
  const [editMode, setEditMode] = useState<{ [key: string]: boolean }>({});
  const [isOpen, setIsOpen] = useState<boolean>(false);
  const [addReview, { isLoading, isError }] = useAddReviewMutation();

  const validateInput = (id: string, value: string) => {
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
  const handleInputChange = (id: string, value: string) => {
    validateInput(id, value);
    setResponseTexts((prev) => ({
      ...prev,
      [id]: value,
    }));
  };

  const handleClose = () => {
    setIsOpen(false);
  };

  const handleEditClick = (id: string) => {
    setEditMode((prev) => ({
      ...prev,
      [id]: true,
    }));
  };

  const handleSaveClick = async (id: string) => {
    if (!errors[id]) {
      setEditMode((prev) => ({
        ...prev,
        [id]: false,
      }));
    }
    if (responseTexts[id]) {
      try {
        //TODO id моковый, так как пока не реализовано получение отзывов, исправить, когда будет реализовано
        await addReview({
          id: id,
          method: 'PATCH',
          data: { status: ReviewStatus.PUBLISHED, insResponse: responseTexts[id] },
        }).unwrap();
        setIsOpen(true);
      } catch (err) {
        setIsOpen(true);
      }
    }
  };
  const handleCancelClick = (id: string, currentResponse?: string) => {
    setEditMode((prev) => ({
      ...prev,
      [id]: false,
    }));
    setErrors((prev) => ({
      ...prev,
      [id]: '',
    }));
    setResponseTexts((prev) => ({
      ...prev,
      [id]: currentResponse || '',
    }));
  };

  return (
    <TableBody>
      {currentReviews?.length === 0 ? (
        <TableRow>
          <TableCell colSpan={6} align='center'>
            Нет опубликованных отзывов
          </TableCell>
        </TableRow>
      ) : (
        currentReviews?.map((review: TReview) => (
          <TableRow key={review.feedbackId}>
            <TableCell {...cellProps}>{review.feedbackId}</TableCell>
            <TableCell {...cellProps}>{review.shortName || 'Аноним'}</TableCell>
            <TableCell {...cellProps}>{review.rating}</TableCell>
            <TableCell {...cellProps}>
              {dateUtils.getDate(dateUtils.parseDate(review.startDatetime, 'date'))}
            </TableCell>
            <TableCell {...cellProps}>
              <Typography>{review.text}</Typography>
              <Typography variant='subtitle2' style={{ marginTop: '10px' }}>
                Ответ компании:
              </Typography>
              {editMode[review.feedbackId] ? (
                <TextField
                  label='Изменить ответ'
                  variant='outlined'
                  fullWidth={true}
                  margin='normal'
                  value={responseTexts[review.feedbackId] || ''}
                  onChange={(e) => handleInputChange(review.feedbackId, e.target.value)}
                  error={!!errors[review.feedbackId]}
                  helperText={errors[review.feedbackId]}
                />
              ) : (
                <Typography>
                  {review.insResponse ? review.insResponse : 'Без ответа компании'}
                </Typography>
              )}
            </TableCell>
            <TableCell {...cellProps}>
              {editMode[review.feedbackId] ? (
                <div style={{ display: 'flex', gap: '8px' }}>
                  <Button
                    variant='contained'
                    color='primary'
                    size='small'
                    onClick={() => handleSaveClick(review.feedbackId)}
                    disabled={!!errors[review.feedbackId]}
                    sx={{ padding: '5px', fontSize: '11px' }}
                  >
                    Сохранить
                  </Button>
                  <Button
                    variant='outlined'
                    color='secondary'
                    size='small'
                    onClick={() => handleCancelClick(review.feedbackId, review.insResponse)}
                    sx={{ padding: '5px', fontSize: '11px' }}
                  >
                    Отмена
                  </Button>
                </div>
              ) : (
                <>
                  <ModalResult
                    open={isOpen}
                    onClose={handleClose}
                    isError={isError}
                    BackdropProps={{
                      style: { backgroundColor: 'rgba(0,0,0,0.2)' },
                    }}
                  />
                  <Button
                    variant='contained'
                    color='primary'
                    size='small'
                    className={styles.actionButton}
                    onClick={() => handleEditClick(review.feedbackId)}
                    sx={{ padding: '5px', fontSize: '11px' }}
                  >
                    Изменить ответ
                  </Button>
                </>
              )}
              <div>
                <BlockReviewButon feedbackID={review.feedbackId} />
              </div>
            </TableCell>
          </TableRow>
        ))
      )}
    </TableBody>
  );
};
