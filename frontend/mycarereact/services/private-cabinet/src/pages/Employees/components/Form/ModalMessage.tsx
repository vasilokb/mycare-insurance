import { Box, Button, Modal, Typography } from '@mui/material';
import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
const style = {
  position: 'absolute',
  top: '50%',
  left: '50%',
  transform: 'translate(-50%, -50%)',
  width: 400,
  bgcolor: 'background.paper',
  border: '2px solid #000',
  boxShadow: 24,
  p: 4,
};
interface Prop {
  text: string;
  titel: string;
}
export const ModalMessage = ({ text, titel }: Prop) => {
  const [open, setOpen] = useState(false);
  const nav = useNavigate();
  const handleOpen = () => setOpen(true);
  const handleClose = () => {
    nav(-1);
  };
  const ModalCustom = () => {
    return (
      <Box>
        <Modal
          open={open}
          onClose={handleClose}
          aria-labelledby='modal-title'
          aria-describedby='modal-description'
        >
          <Box sx={style}>
            <Typography id='modal-title' variant='h6' component='h2'>
              {titel}
            </Typography>
            <Typography id='modal-description' sx={{ mt: 2 }}>
              {text}
            </Typography>
            <Button onClick={handleClose}>Закрыть</Button>
          </Box>
        </Modal>
      </Box>
    );
  };
  return { ModalCustom, handleOpen, open, handleClose };
};
