import Backdrop from '@mui/material/Backdrop';
import Modal from '@mui/material/Modal';
import Fade from '@mui/material/Fade';
import { FC, ReactElement, createContext, useState } from 'react';

type ModalContext = {
  handleOpen: () => void;
  handleClose: () => void;
  setContent: React.Dispatch<React.SetStateAction<JSX.Element>>;
};

export const ModalContext = createContext<ModalContext | null>(null);

type Props = {
  children: ReactElement;
};

export const ModalProvider: FC<Props> = ({ children }) => {
  const [open, setOpen] = useState(false);
  const [Content, setContent] = useState<JSX.Element>(<p>Пусто</p>);
  const handleOpen = () => setOpen(true);
  const handleClose = () => setOpen(false);

  const state = {
    handleOpen,
    handleClose,
    setContent,
  };

  return (
    <ModalContext.Provider value={state}>
      <div>
        {children}
        <Modal
          aria-labelledby='transition-modal-title'
          aria-describedby='transition-modal-description'
          open={open}
          onClose={handleClose}
          closeAfterTransition={true}
          slots={{ backdrop: Backdrop }}
          slotProps={{
            backdrop: {
              timeout: 500,
            },
          }}
        >
          <Fade in={open}>{Content}</Fade>
        </Modal>
      </div>
    </ModalContext.Provider>
  );
};
