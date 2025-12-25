import { Dialog, DialogContent, DialogContentText } from '@mui/material';
import { TModalApplication } from 'pages/Property/Flat/types/TypesFlat';

export const ModalResult = ({ open, onClose, isError }: TModalApplication) => {
  return (
    <Dialog open={open} onClose={onClose}>
      <DialogContent>
        <DialogContentText>
          {isError ? 'Что-то пошло не так, попробуйте позже' : 'Успешно отправлено'}
        </DialogContentText>
      </DialogContent>
    </Dialog>
  );
};
