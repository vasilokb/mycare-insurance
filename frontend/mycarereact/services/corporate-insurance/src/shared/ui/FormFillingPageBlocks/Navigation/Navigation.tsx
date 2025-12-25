import { createContext, FC, memo, useContext } from 'react';
import LoadingButton from '@mui/lab/LoadingButton';
import { Box, Button } from '@mui/material';

import styles from './Navigation.module.scss';

const FormStateContext = createContext(false);

interface Props {
  handleBackward: () => void;
  handleSubmit?: () => void;
}

export const Navigation: FC<Props> = memo(({ handleBackward, handleSubmit }) => {
  const isLoading = useContext(FormStateContext);

  return (
    <nav className={styles.nav}>
      <Button
        className={styles.backButton}
        type='button'
        onClick={handleBackward}
        variant='outlined'
      >
        Назад
      </Button>
      <Box sx={{ flex: '1 1 auto' }} />
      <LoadingButton
        className={styles.sendButton}
        loading={isLoading}
        disabled={isLoading}
        onClick={handleSubmit}
        type='submit'
        variant='contained'
      >
        Отправить
      </LoadingButton>
    </nav>
  );
});

Navigation.displayName = 'Navigation';
