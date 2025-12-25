import { FC, ReactElement } from 'react';
import styles from './InputWrapper.module.scss';
import { Box } from '@mui/material';

type Props = {
  LeftInput: ReactElement;
  RightInput?: ReactElement;
};

export const InputWrapper: FC<Props> = ({ LeftInput, RightInput }) => {
  return (
    <Box component='div' className={styles.inputWrapper}>
      {LeftInput}
      {RightInput}
    </Box>
  );
};
