import { Box, IconButton, Typography } from '@mui/material';
import CloseIcon from '@mui/icons-material/Close';
import ErrorIcon from '@mui/icons-material/Error';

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

export const RequestSuccess = (handleClose: () => void) =>
  // eslint-disable-next-line react/display-name
  function (): JSX.Element {
    return (
      <Box sx={style}>
        <Typography color="text.primary" id="transition-modal-title" variant="h6" component="h2">
          Произошла ошибка
        </Typography>
        <Box sx={{ marginTop: '30px', display: 'flex', justifyContent: 'center' }}>
          <ErrorIcon sx={{ width: '120px', height: '120px', color: 'error.main' }} />
        </Box>
        <Typography color="text.primary" id="transition-modal-description" sx={{ mt: 2 }}>
          Приносим Вам извинения, заявление не было создано, сервис выдал ошибку, попробуйте
          позже...
        </Typography>
        <IconButton
          sx={{ position: 'absolute', top: 20, right: 20 }}
          onClick={handleClose}
          aria-label="delete"
        >
          <CloseIcon />
        </IconButton>
      </Box>
    );
  };
