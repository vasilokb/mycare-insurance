import { useState, type MutableRefObject } from 'react';
import type { ModalRef } from './types';
import { ModalHeader } from './components/ModalHeader';
import { Modal as MaterialModal } from '@mui/material';

type Props = {
  outerRef: MutableRefObject<ModalRef>;
  children: React.ReactNode;
};

export const Modal = ({ outerRef, children }: Props) => {
  const [isOpen, setIsOpen] = useState(false);

  outerRef.current = {
    openModal: () => setIsOpen(true),
    closeModal: () => setIsOpen(false),
    isOpen,
  };

  return (
    <MaterialModal open={isOpen} onClose={() => setIsOpen(false)}>
      <ModalHeader onClose={() => setIsOpen(false)}>{children}</ModalHeader>
    </MaterialModal>
  );
};
