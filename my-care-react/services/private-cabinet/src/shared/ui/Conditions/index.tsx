import { Typography } from '@mui/material';

import CircleIcon from '@mui/icons-material/Circle';
import DoneIcon from '@mui/icons-material/Done';
import CloseIcon from '@mui/icons-material/Close';
import { FC } from 'react';

export interface ICondition {
  condition: boolean;
  label: string;
}

interface IProps {
  conditions: ICondition[];
  title: string;
}

const ListCondition: FC<IProps> = ({ conditions, title }) => {
  return (
    <>
      <Typography>{title}</Typography>

      {conditions.map(({ condition, label }) => (
        <Typography key={label}>
          <CircleIcon color="primary" sx={{ ml: 2, fontSize: 10 }} /> {label}
          {condition ? (
            <DoneIcon color="success" sx={{ fontSize: 24, translate: '0 6px' }} />
          ) : (
            <CloseIcon color="error" sx={{ fontSize: 24, translate: '0 6px' }} />
          )}
        </Typography>
      ))}
    </>
  );
};

export default ListCondition;
