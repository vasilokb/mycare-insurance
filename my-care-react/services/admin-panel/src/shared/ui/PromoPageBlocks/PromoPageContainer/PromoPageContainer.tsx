import Box from '@mui/material/Box/Box';
import styles from './PromoPageContainer.module.scss';
import { FC, ReactElement } from 'react';

type Props = {
  children: ReactElement | ReactElement[];
};

export const PromoPageContainer: FC<Props> = ({ children }) => {
  return (
    <Box
      bgcolor="background.default"
      color="text.primary"
      component="div"
      className={styles.container}
    >
      {children}
    </Box>
  );
};
