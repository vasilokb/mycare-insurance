import React, { useState } from 'react';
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
import CloseIcon from '@mui/icons-material/Close';
import styles from './styles.module.css';

interface BlockModalProps {
  open: boolean;
  onClose: () => void;
}

export const BlockModal: React.FC<BlockModalProps> = ({ open, onClose }) => {
  const [blockUser, setBlockUser] = useState(false);
  const [reason, setReason] = useState('');
  const [blockDuration, setBlockDuration] = useState('');
  const [error, setError] = useState('');

  const handleReasonChange = (event: React.ChangeEvent<HTMLInputElement>) => {
    const value = event.target.value;
    if (value.length < 6) {
      setError('Недостаточное количество символов');
    } else if (value.length > 500) {
      setError('Количество символов больше 500');
    } else if (/[^a-zA-Zа-яА-Я0-9?!@$%*\- .]/.test(value)) {
      setError('Недопустимые символы');
    } else {
      setError('');
    }
    setReason(value);
  };

  const handleSubmit = () => {
    if (reason.length < 6 || reason.length > 500 || /[^a-zA-Zа-яА-Я0-9?!@$%*-]/.test(reason)) {
      setError('Пожалуйста, заполните необходимые поля');
    } else {
      setError('');
      onClose();
    }
  };

  return (
    <Modal open={open} onClose={onClose}>
      <Box className={styles.modalBox}>
        <Box className={styles.modalHeader}>
          <Typography variant="h6">Заблокировать</Typography>
          <IconButton onClick={onClose}>
            <CloseIcon />
          </IconButton>
        </Box>
        <Box className={styles.marginTop}>
          <FormControlLabel
            control={
              <Switch checked={blockUser} onChange={(e) => setBlockUser(e.target.checked)} />
            }
            label="Заблокировать пользователя"
          />
        </Box>
        <Box className={styles.marginTop}>
          <TextField
            label="Укажите причину блокировки"
            placeholder="Причина"
            fullWidth={true}
            multiline={true}
            minRows={3}
            value={reason}
            onChange={handleReasonChange}
            error={!!error}
            helperText={error}
          />
        </Box>
        <Box className={styles.marginTop}>
          <FormControl fullWidth={true}>
            <InputLabel>Срок блокировки</InputLabel>
            <Select
              value={blockDuration}
              onChange={(e) => setBlockDuration(e.target.value as string)}
            >
              <MenuItem value="">Без значения</MenuItem>
              <MenuItem value="1 месяц">1 месяц</MenuItem>
              <MenuItem value="12 месяцев">12 месяцев</MenuItem>
              <MenuItem value="Бессрочно">Бессрочно</MenuItem>
            </Select>
          </FormControl>
        </Box>
        <Box className={`${styles.marginTop} ${styles.flexEnd}`}>
          <Button variant="contained" color="primary" onClick={handleSubmit}>
            Заблокировать
          </Button>
        </Box>
      </Box>
    </Modal>
  );
};
