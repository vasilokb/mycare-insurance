import { useState } from 'react';
import { Button } from '@mui/material';
import style from './styles.module.css';
import { BlockModal } from '../BlockModal/BlockModal';

interface BlockReviewButtonProps {
  feedbackID: string;
  onBlockSuccess?: (blockedId: string) => void;
}

export const BlockReviewButon = ({ feedbackID, onBlockSuccess }: BlockReviewButtonProps) => {
  const [isModalOpen, setIsModalOpen] = useState(false);

  const handleOpenModal = () => setIsModalOpen(true);
  const handleCloseModal = () => setIsModalOpen(false);

  return (
    <>
      <Button
        variant='contained'
        color='error'
        size='small'
        onClick={handleOpenModal}
        className={style.btn}
      >
        Заблокировать
      </Button>
      <BlockModal
        open={isModalOpen}
        onClose={handleCloseModal}
        reviewId={feedbackID}
        onBlockSuccess={onBlockSuccess}
      />
    </>
  );
};
