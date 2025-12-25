import CheckCircleOutlineIcon from '@mui/icons-material/CheckCircleOutline';
import CloseIcon from '@mui/icons-material/Close';
import { Box, IconButton, Typography } from '@mui/material';
import { FC } from 'react';

const style = {
  position: 'absolute' as const,
  top: '50%',
  left: '50%',
  transform: 'translate(-50%, -50%)',
  width: 'fit-content',
  minWidth: '300px',
  maxWidth: '500px',
  bgcolor: 'background.paper',
  boxShadow: 24,
  borderRadius: 5,
  p: 4,
};

interface RequestSuccessProps {
  handleClose: () => void;
  insuranceName: string;
}

export const RequestSuccess: FC<RequestSuccessProps> = ({ handleClose, insuranceName }) => {
  return (
    <Box sx={style}>
      <Typography color='text.primary' id='transition-modal-title' variant='h6' component='h2'>
        Заявка на оформление {insuranceName} подана
      </Typography>

      <Box sx={{ marginTop: '30px', display: 'flex', justifyContent: 'center' }}>
        <CheckCircleOutlineIcon sx={{ width: '120px', height: '120px', color: 'secondary.main' }} />
      </Box>

      <Typography color='text.primary' id='transition-modal-description' sx={{ mt: 2 }}>
        В течение трёх дней ваша заявка будет рассмотрена, вы можете перейти в личный кабинет и
        отслеживать статус вашего заявления
      </Typography>

      <IconButton
        sx={{ position: 'absolute', top: 20, right: 20 }}
        onClick={handleClose}
        aria-label='close'
      >
        <CloseIcon />
      </IconButton>
    </Box>
  );
};
