import { FC, ReactElement } from 'react';

import styles from './InputWrapper.module.scss';
import { Box } from '@mui/material';

type Props = {
  LeftInput: ReactElement;
  RightInput?: ReactElement;
};

export const InputTimeWrapper: FC<Props> = ({ LeftInput, RightInput }) => {
  return (
    <div className={styles.inputWrapper}>
      <Box mr={2}>С</Box>
      <Box sx={{ width: '100px' }}>{LeftInput}</Box>
      <Box ml={1} mr={1}>
        По
      </Box>
      <Box sx={{ width: '100px' }}>{RightInput}</Box>
    </div>
  );
};
