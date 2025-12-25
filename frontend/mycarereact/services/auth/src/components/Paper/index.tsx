import { FC, memo, ReactNode } from 'react';
import s from './Paper.module.scss';
import { Paper as MuiPaper } from '@mui/material';

interface IProps {
  children: ReactNode;
  fixedWidth?: boolean;
  asBox?: boolean;
}

const Paper: FC<IProps> = ({ children, fixedWidth = false, asBox = true }) => {
  return (
    <MuiPaper
      sx={{ backgroundColor: `background.${asBox ? 'box' : 'paper'}`, position: 'relative' }}
      classes={{ root: `${s.container} ${fixedWidth ? s.fixedWidth : ''}` }}
    >
      {children}
    </MuiPaper>
  );
};

export default memo(Paper);
