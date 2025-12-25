import React from 'react';
import {
  Box,
  Button,
  FormControl,
  InputLabel,
  MenuItem,
  Modal,
  Select,
  TextField,
  Typography,
  Switch,
  FormControlLabel,
  IconButton,
} from '@mui/material';
import Tooltip from '@mui/material/Tooltip';
import CloseIcon from '@mui/icons-material/Close';
import { Controller, useForm } from 'react-hook-form';
import { zodResolver } from '@hookform/resolvers/zod';
import { schema } from 'pages/AdminPanel/components/BlockModal/validationBlockModal';
import styles from './styles.module.css';
import { useAddReviewMutation } from '@packages/shared/src/entities/info';
import { ReviewStatus } from 'shared/constants/review.constants';

interface BlockModalProps {
  open: boolean;
  onClose: () => void;
  reviewId: string;
  onBlockSuccess?: (blockedId: string) => void;
}

export const BlockModal: React.FC<BlockModalProps> = ({
  open,
  onClose,
  reviewId,
  onBlockSuccess,
}) => {
  const [addReview] = useAddReviewMutation();
  const form = useForm({
    mode: 'all',
    resolver: zodResolver(schema),
  });

  const blockFlag = !form.watch('blockUserBool');

  const closeModal = () => {
    onClose();
    form.reset();
  };

  const submitModal = async () => {
    if (!blockFlag) {
      await form.trigger(['reason', 'selectBlock']);
      if (form.formState.isValid) {
        try {
          await addReview({
            id: reviewId,
            method: 'PATCH',
            data: {
              status: ReviewStatus.BLOCKED,
            },
          }).unwrap();
          onBlockSuccess?.(reviewId);
          closeModal();
        } catch (error) {
          console.log(error);
        }
      }
    } else {
      closeModal();
    }
  };
  return (
    <Modal open={open} onClose={closeModal}>
      <Box className={styles.modalBox}>
        <>
          <Box className={styles.modalHeader} component='form'>
            <Typography variant='h6'>Заблокировать отзыв</Typography>
            <IconButton onClick={closeModal}>
              <CloseIcon />
            </IconButton>
          </Box>
          <Box className={styles.marginTop}>
            <Controller
              control={form.control}
              name='blockUserBool'
              render={({ field: { onChange, value } }) => (
                <Tooltip title="Отзыв будет перемещен в 'Заблокированные'. Пользователю не будетдоступна отправка отзывов до окончания срока запрета.">
                  <FormControlLabel
                    control={<Switch checked={value ?? false} onChange={onChange} />}
                    label='Заблокировать пользователя'
                  />
                </Tooltip>
              )}
            />
          </Box>
          {blockFlag || (
            <Box component='div'>
              {' '}
              <Box className={styles.marginTop}>
                <Controller
                  control={form.control}
                  name='reason'
                  render={({ field: { onChange, value }, fieldState: { error, invalid } }) => (
                    <TextField
                      label='Укажите причину блокировки'
                      placeholder='Причина'
                      fullWidth={true}
                      multiline={true}
                      minRows={3}
                      value={value}
                      onChange={onChange} // send value to hook form
                      error={invalid}
                      helperText={error?.message}
                    />
                  )}
                />
              </Box>
              <Controller
                control={form.control}
                name='selectBlock'
                render={({ field: { onChange, value, name }, fieldState: { error, invalid } }) => (
                  <Box className={styles.marginTop}>
                    <FormControl fullWidth={true}>
                      <InputLabel id='select-block'>Срок блокировки</InputLabel>
                      <Select
                        labelId='select-block'
                        label='Срок блокировки'
                        value={value ?? ''}
                        onChange={onChange}
                        error={invalid}
                        name={name}
                      >
                        <MenuItem value='1 месяц'>1 месяц</MenuItem>
                        <MenuItem value='12 месяцев'>12 месяцев</MenuItem>
                        <MenuItem value='Бессрочно'>Бессрочно</MenuItem>
                      </Select>
                    </FormControl>
                    <Typography
                      color='error.main'
                      variant='body2'
                      component='p'
                      className={styles.errorMessage}
                    >
                      {error?.message}
                    </Typography>
                  </Box>
                )}
              />
            </Box>
          )}

          <Box className={`${styles.marginTop} ${styles.flexEnd}`}>
            <Button variant='contained' color='primary' onClick={submitModal}>
              Принять
            </Button>
          </Box>
        </>
      </Box>
    </Modal>
  );
};
