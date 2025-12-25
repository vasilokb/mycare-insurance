import { FC, memo, ReactNode } from 'react';
import s from './Card.module.scss';
import { Paper } from '@mui/material';

interface IProps {
  children: ReactNode;
  fixedWidth?: boolean;
  asBox?: boolean;
}

const Card: FC<IProps> = ({ children, fixedWidth = false, asBox = false }) => {
  return (
    <Paper
      sx={{ backgroundColor: `background.${asBox ? 'box' : 'paper'}` }}
      classes={{ root: `${s.container} ${fixedWidth ? s.fixedWidth : ''}` }}
    >
      {children}
    </Paper>
  );
};

export default memo(Card);
