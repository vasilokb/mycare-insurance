import { FC, memo } from 'react';
import { Box } from '@mui/material';

import ShieldIcon from '/public/icons/shield.svg';
import styles from './HowApplyItem.module.scss';

interface IProps {
  order: number;
  text: string;
}

const HowApplyItem: FC<IProps> = ({ order, text }) => {
  return (
    <Box bgcolor='background.paper' component='p' className={styles.elem}>
      {text}
      <span className={styles.elemIconWrapper}>
        <span className={styles.elemIconNumber}>{order}</span>
        <ShieldIcon className={styles.elemIcon} />
      </span>
    </Box>
  );
};

export default memo(HowApplyItem);
