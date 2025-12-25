import type { ApplicationStatus } from 'pages/Policies/__components/Applications/types';
import { Button, Typography } from '@mui/material';
import { Modal } from 'components/modal/Modal';
import type { ModalRef } from 'components/modal/types';
import { useRef } from 'react';

const STATUS_CONTENT = {
  pending: {
    contentText: 'Отозвать',
    statusText: 'На расмотрении',
  },
  rejected: {
    contentText: 'Посмотреть ответ',
    statusText: 'Отклонено',
  },
  accepted: {
    contentText: 'Оплатить',
    statusText: 'Одобрено',
  },
};

type Props = {
  status: ApplicationStatus;
};
export const CardFooterPayments = ({ status }: Props) => {
  const { contentText, statusText } = STATUS_CONTENT[status];
  const modalRef = useRef<ModalRef>(null);

  const handleOpen = () => {
    modalRef.current?.openModal();
  };
  const handleClose = () => {
    modalRef.current?.closeModal();
  };
  return (
    <footer
      style={{
        textAlign: 'right',
        padding: '10px',
        flexGrow: 1,
        justifyContent: 'flex-end',
        height: 'auto',
        display: 'flex',
        flexDirection: 'column',
      }}
    >
      <Typography variant="body1" marginBottom={1}>
        {statusText}
      </Typography>
      {status == 'rejected' && (
        <>
          <Button variant="outlined" onClick={handleOpen}>
            {contentText}
          </Button>
          <Modal outerRef={modalRef}>
            <Response status={status} onClose={handleClose} />
          </Modal>
        </>
      )}
    </footer>
  );
};

type DetailsProps = {
  onClose: () => void;
  status: ApplicationStatus;
};
const Response = ({ status, onClose }: DetailsProps) => {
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
