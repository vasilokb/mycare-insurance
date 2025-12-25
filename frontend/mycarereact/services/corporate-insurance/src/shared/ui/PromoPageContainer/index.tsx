import { FC, memo, ReactElement } from 'react';
import Box from '@mui/material/Box/Box';

import styles from './PromoPageContainer.module.scss';

interface IProps {
  children: ReactElement | ReactElement[];
}

const PromoPageContainer: FC<IProps> = ({ children }) => {
  return <Box className={styles.container}>{children}</Box>;
};

export default memo(PromoPageContainer);
