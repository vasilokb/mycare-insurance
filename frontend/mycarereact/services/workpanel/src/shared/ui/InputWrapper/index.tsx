import { FC, memo, ReactElement } from 'react';

import styles from './InputWrapper.module.scss';

interface Props {
  LeftInput: ReactElement;
  RightInput?: ReactElement;
}

const InputWrapper: FC<Props> = ({ LeftInput, RightInput }) => {
  return (
    <div className={styles.inputWrapper}>
      {LeftInput}
      {RightInput}
    </div>
  );
};

export default memo(InputWrapper);
