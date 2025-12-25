import { FC, ReactElement } from 'react';

import styles from './InputWrapper.module.scss';

type Props = {
  LeftInput: ReactElement;
  RightInput?: ReactElement;
};

export const InputWrapper: FC<Props> = ({ LeftInput, RightInput }) => {
  return (
    <div className={styles.inputWrapper}>
      {LeftInput}
      {RightInput}
    </div>
  );
};
