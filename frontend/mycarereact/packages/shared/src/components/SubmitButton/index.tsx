import { FC, memo, SyntheticEvent } from 'react';
import { Button, CircularProgress } from '@mui/material';

export interface ISubmitBtnProps {
  isLoading: boolean;
  className: string;
  children: string;
  onClick?: (e: SyntheticEvent) => void;
}

const SubmitButton: FC<ISubmitBtnProps> = ({ isLoading, className, onClick, children }) => (
  <Button
    className={className ? className : ''}
    type='submit'
    variant='contained'
    disabled={isLoading}
    onClick={onClick}
  >
    {isLoading ? <CircularProgress size={25} /> : children}
  </Button>
);

export default memo(SubmitButton);
