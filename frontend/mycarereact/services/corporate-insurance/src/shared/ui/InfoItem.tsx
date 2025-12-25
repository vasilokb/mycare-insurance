import { FC, memo } from 'react';
import Typography from '@mui/material/Typography';

interface IProps {
  label: string;
  value: string | number;
  className?: string;
}

const InfoItem: FC<IProps> = ({ label, value, className }) => {
  return (
    <Typography variant='body2' className={className}>
      {label}: <br />
      <Typography ml={1} fontWeight='bold' variant='subtitle1' component='span'>
        {value}
      </Typography>
    </Typography>
  );
};

export default memo(InfoItem);
