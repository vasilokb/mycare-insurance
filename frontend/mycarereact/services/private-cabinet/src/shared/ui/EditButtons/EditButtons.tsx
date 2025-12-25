import { FC } from 'react';
import { Button } from '@mui/material';
import SaveOutlinedIcon from '@mui/icons-material/SaveOutlined';
import ModeEditOutlineOutlinedIcon from '@mui/icons-material/ModeEditOutlineOutlined';

interface EditButtonsProps {
  isEditMode: boolean;
  onEdit: () => void;
  onCancel: () => void;
  onSave: () => void;
}

const EditButtons: FC<EditButtonsProps> = ({ isEditMode, onEdit, onCancel, onSave }) =>
  isEditMode ? (
    <>
      <Button
        variant='outlined'
        onClick={onCancel}
        sx={{
          minWidth: 120,
          color: 'oklch(.145 0 0)',
          borderColor: 'oklch(.708 0 0)',
          backgroundColor: 'transparent',
          '&:hover': { backgroundColor: '#e9ebef' },
        }}
      >
        Отменить
      </Button>
      <Button
        variant='contained'
        color='primary'
        onClick={onSave}
        disableElevation
        startIcon={<SaveOutlinedIcon />}
        sx={{
          minWidth: 120,
          opacity: 0.5,
          backgroundColor: 'oklch(0.546 0.245 262.881)',
          boxShadow: 'none',
          '&:hover': {
            backgroundColor: 'oklch(0.546 0.245 262.881)',
            boxShadow: 'none',
            cursor: 'default',
          },
        }}
      >
        Сохранить
      </Button>
    </>
  ) : (
    <Button
      variant='contained'
      color='primary'
      onClick={onEdit}
      startIcon={<ModeEditOutlineOutlinedIcon />}
      sx={{
        minWidth: 120,
        backgroundColor: 'oklch(0.546 0.245 262.881)',
        boxShadow: 'none',
        '&:hover': {
          backgroundColor: 'oklch(0.546 0.245 262.881)',
          boxShadow: 'none',
        },
      }}
    >
      Редактировать
    </Button>
  );

export default EditButtons;
