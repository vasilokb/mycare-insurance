import LoadingButton from '@mui/lab/LoadingButton';
import { Box, Button } from '@mui/material';
import { FormStateContext } from 'pages/DMS/ApplicationFilling/DMSApplicationFilling';
import { FC, useContext } from 'react';
import { useFormContext } from 'react-hook-form';
import styles from './Navigation.module.scss';

type Props = {
  handleBackward: () => void;
  handleSubmit?: () => void;
};

export const Navigation: FC<Props> = ({ handleBackward, handleSubmit }) => {
  const isLoading = useContext(FormStateContext);

  const { getValues, formState, trigger } = useFormContext();

  const handleClick = async () => {
    const isValidated = await trigger();
    if (isValidated) {
    } else {
    }
  };

  return (
    <div>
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
          onClick={handleSubmit}
          type="submit"
          variant="contained"
        >
          Отправить
        </LoadingButton>
      </nav>
    </div>
  );
};
