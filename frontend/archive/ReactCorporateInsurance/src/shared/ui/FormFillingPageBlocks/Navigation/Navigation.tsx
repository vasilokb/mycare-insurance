import { Button, Box } from '@mui/material';
import styles from './Navigation.module.scss';
import { FC, useContext } from 'react';
import LoadingButton from '@mui/lab/LoadingButton';
import { useFormContext } from 'react-hook-form';
import { FormStateContext } from 'pages/FinancialRisks/ApplicationFilling/FinancialRisksApplicationFilling';

type Props = {
  handleBackward: () => void;
};

export const Navigation: FC<Props> = ({ handleBackward }) => {
  const isLoading = useContext(FormStateContext);

  const { getValues, formState } = useFormContext();

  const handleClick = () => {
    // eslint-disable-next-line no-console
    console.log(getValues(), formState.errors);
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
        onClick={handleClick}
        type="submit"
        variant="contained"
      >
        Отправить
      </LoadingButton>
    </nav>
  );
};
