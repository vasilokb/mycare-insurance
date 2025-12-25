import { Button, Typography } from '@mui/material';
import type { ApplicationStatus } from 'pages/Policies/__components/Applications/types';

type Props = {
  onClose: () => void;
  status: ApplicationStatus;
};
export const ApplicationResponse = ({ status, onClose }: Props) => {
  if (status === 'pending') {
    return (
      <>
        <Typography variant="body1" marginBottom={1}>
          Вы действительно хотите отозвать заявка на оформление страхового полиса?
        </Typography>
        <footer style={{ textAlign: 'center' }}>
          <Button onClick={onClose} sx={{ marginRight: '10px' }} variant="outlined">
            Отозвать
          </Button>
          <Button onClick={onClose} variant="outlined">
            Отмена
          </Button>
        </footer>
      </>
    );
  }
  return (
    <>
      <Typography variant="body1" marginBottom={1}>
        Ваша заявка на оформление страхового полиса была отклонена по причине ...
      </Typography>
      <footer style={{ textAlign: 'center' }}>
        <Button onClick={onClose} variant="outlined">
          Понятно
        </Button>
      </footer>
    </>
  );
};
