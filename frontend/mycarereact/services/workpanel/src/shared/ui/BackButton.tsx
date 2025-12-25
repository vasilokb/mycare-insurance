import { FC } from 'react';
import { Button } from '@mui/material';
import ArrowBackIcon from '@mui/icons-material/ArrowBack';

interface BackButtonProps {
  onClick: () => void;
}

const BackButton: FC<BackButtonProps> = ({ onClick }) => (
  <Button
    variant='text'
    size='small'
    onClick={onClick}
    startIcon={<ArrowBackIcon />}
    sx={{
      color: 'black',
      textTransform: 'none',
      '&:hover': { backgroundColor: 'rgba(0,0,0,0.08)' },
    }}
  >
    Назад
  </Button>
);

export default BackButton;
