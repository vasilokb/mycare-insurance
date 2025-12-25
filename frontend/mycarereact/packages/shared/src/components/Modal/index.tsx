import { Dialog, DialogContent, DialogContentText } from '@mui/material';

type TModalApplication = {
  open: boolean;
  isError: boolean;
  handleClose?: () => void;
  onClose: () => void;
  BackdropProps?: {
    style?: React.CSSProperties;
  };
};

export const ModalResult = ({ open, onClose, isError, BackdropProps }: TModalApplication) => {
  return (
    <Dialog
      open={open}
      onClose={onClose}
      BackdropProps={BackdropProps}
      sx={{
        '& .MuiPaper-root': {
          backgroundColor: 'white',
        },
      }}
    >
      <DialogContent>
        <DialogContentText>
          {isError ? 'Что-то пошло не так, попробуйте позже' : 'Успешно отправлено'}
        </DialogContentText>
      </DialogContent>
    </Dialog>
  );
};
