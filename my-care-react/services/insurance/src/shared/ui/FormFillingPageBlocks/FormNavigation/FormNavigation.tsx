import LoadingButton from '@mui/lab/LoadingButton';
import { Box, Button } from '@mui/material';
import { Props } from 'pages/Flat/types/TypesFlat';
import { FC, useState } from 'react';
import { TFormNavigation } from 'shared/types';
import { ModalResult } from 'shared/ui/ModalContent/ModalApplication/ModalResult';
import styles from './FormNavigation.module.scss';

export const FormNavigation: FC<Props> = ({ handleBackward, handleClick }: TFormNavigation) => {
  const [isOpen, setIsOpen] = useState<boolean>(false);
  const [isLoading, setIsLoading] = useState<boolean>(false);
  const [isError, setIsError] = useState<boolean>(false);

  const handleClose = () => {
    setIsOpen(false);
    setIsError(false);
  };

  const handleClickSend = () => {
    setIsLoading(true);
    handleClick()
      .catch(() => {
        setIsError(true);
      })
      .finally(() => {
        setIsLoading(false);
        setIsOpen(true);
      });
  };

  return (
    <nav className={styles.nav}>
      <Button
        className={styles.backButton}
        type="button"
        onClick={handleBackward}
        variant="outlined"
      >
        Назад
      </Button>
      <Box sx={{ flex: '1 1 auto' }} />
      <LoadingButton
        className={styles.sendButton}
        loading={isLoading}
        disabled={isLoading}
        onClick={handleClickSend}
        type="submit"
        variant="contained"
      >
        Отправить
      </LoadingButton>
      <ModalResult open={isOpen} onClose={handleClose} isError={isError} />
    </nav>
  );
};
