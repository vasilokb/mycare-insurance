import { Box, Typography, CircularProgress, Alert } from '@mui/material';
import styles from './CenteredMessage.module.scss';

interface CenteredMessageProps {
  isLoading?: boolean;
  isError?: boolean;
  error?: Error;
  message: string;
  actionButton?: React.ReactNode;
}

export const CenteredMessage = ({
  isLoading,
  isError,
  error,
  message,
  actionButton,
}: CenteredMessageProps) => {
  let content;

  if (isLoading) {
    content = (
      <>
        <Typography variant='h6'>{message}</Typography>
        <CircularProgress />
      </>
    );
  } else if (isError) {
    content = (
      <Alert severity='error'>
        {message}: {error ? JSON.stringify(error) : 'Неизвестная ошибка'}
      </Alert>
    );
  } else {
    content = (
      <>
        <Typography variant='h6'>{message}</Typography>
        {actionButton && <Box className={styles.buttonWrapper}>{actionButton}</Box>}
      </>
    );
  }

  return <Box className={styles.container}>{content}</Box>;
};
