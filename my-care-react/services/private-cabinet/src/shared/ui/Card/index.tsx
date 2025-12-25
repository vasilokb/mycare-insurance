import { FC, memo } from 'react';
import { Box, BoxProps } from '@mui/material';
import { motion } from 'framer-motion';

import s from './Card.module.scss';

interface IProps extends BoxProps {
  withScale?: boolean;
}

const Card: FC<IProps> = ({ withScale = true, sx = {}, ...props }) => {
  return (
    <Box
      {...props}
      component={motion.div}
      sx={{ backgroundColor: 'background.paper', py: 2, px: 3, ...sx }}
      whileHover={withScale ? { scale: 1.05 } : undefined}
      className={`${s.card} ${withScale ? '' : s.common} ${props?.className ?? ''}`}
    />
  );
};

export default memo(Card);
