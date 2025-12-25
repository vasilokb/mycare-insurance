import { Box, Button, Typography } from '@mui/material';
import s from './ActionBlock.module.css';
import { DetailsContext } from '../../Details';
import { useContext, useRef } from 'react';
import { Modal } from 'components/modal/Modal';
import type { ModalRef } from 'components/modal/types';
import { ApplicationResponse } from 'components/modal/components/ApplicationResponse';

export const ActionBlock = () => {
  const { status } = useContext(DetailsContext);
  const statusLabel =
    status === 'pending' ? 'Отозвать' : status === 'accepted' ? 'Продлить' : 'Отказ';

  const modalRef = useRef<ModalRef>(null);

  const handleOpen = () => {
    modalRef.current?.openModal();
  };
  const handleClose = () => {
    modalRef.current?.closeModal();
  };

  return (
    <Box
      component="section"
      sx={{ bgcolor: 'background.paper' }}
      boxShadow={1}
      className={s.additional}
    >
      <section>
        <Typography variant="body1" sx={{ color: 'text.secondary' }}>
          Статус
        </Typography>
        <Typography variant="body1" sx={{ color: 'text.primary' }}>
          {status === 'pending' ? 'В обработке' : status === 'accepted' ? 'Активно' : 'Закрыто'}
        </Typography>
      </section>
      <Button disabled={status === 'accepted'} variant="contained" onClick={handleOpen}>
        {statusLabel}
      </Button>
      <Modal outerRef={modalRef}>
        <ApplicationResponse status={status} onClose={handleClose} />
      </Modal>
    </Box>
  );
};
