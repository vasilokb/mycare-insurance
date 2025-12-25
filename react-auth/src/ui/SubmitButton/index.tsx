import { FC, memo, ReactNode, SyntheticEvent } from 'react';

import { CircularProgress, useTheme } from '@mui/material';
import { motion } from 'framer-motion';

import s from './SubmitButton.module.scss';

interface IProps {
  isLoading?: boolean;
  children: ReactNode;
  onClick?: (e: SyntheticEvent) => void;
  full?: boolean;
  type?: 'button' | 'reset' | 'submit';
}

const SubmitButton: FC<IProps> = ({
  type = 'submit',
  isLoading,
  onClick,
  children,
  full = false,
}) => {
  const theme = useTheme();

  return (
    <motion.button
      whileHover={{ scale: 1.02 }}
      whileTap={{ scale: 0.95 }}
      transition={{ type: 'spring' }}
      className={s.btn}
      type={type}
      style={{
        backgroundColor: theme.palette.primary.main,
        fontFamily: theme.typography.fontFamily,
        fontSize: theme.typography.fontSize,
        width: full ? '100%' : 'auth',
      }}
      disabled={isLoading}
      onClick={onClick}
    >
      {isLoading ? <CircularProgress size={25} /> : children}
    </motion.button>
  );
};

export default memo(SubmitButton);
