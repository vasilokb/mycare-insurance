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
  disabled?: boolean;
}

const SubmitButton: FC<IProps> = ({
  type = 'submit',
  isLoading,
  onClick,
  children,
  full = false,
  disabled = false,
}) => {
  const theme = useTheme();
  const notAvailable = isLoading || disabled;

  return (
    <motion.button
      {...(notAvailable
        ? {}
        : {
            whileTap: { scale: 0.95 },
            whileHover: { scale: 1.02 },
            transition: { type: 'spring' },
          })}
      className={s.btn}
      type={type}
      style={{
        backgroundColor: theme.palette.primary.main,
        fontFamily: theme.typography.fontFamily,
        fontSize: theme.typography.fontSize,
        width: full ? '100%' : 'auth',
        opacity: notAvailable ? 0.7 : 1,
      }}
      disabled={notAvailable}
      onClick={onClick}
    >
      {isLoading ? <CircularProgress size={25} /> : children}
    </motion.button>
  );
};

export default memo(SubmitButton);
