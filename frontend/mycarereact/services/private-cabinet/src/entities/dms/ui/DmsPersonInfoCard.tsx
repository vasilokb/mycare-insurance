import { Divider, Typography } from '@mui/material';
import { FC } from 'react';
import { Card } from 'shared/ui';

interface IProps {
  title: string;
  fullName: string;
  birthDate: string;
  gender: string;
  passport: string;
}

export const DmsPersonInfoCard: FC<IProps> = ({ title, fullName, birthDate, gender, passport }) => {
  return (
    <Card withScale={false}>
      <Typography variant='h5' textAlign='center'>
        {title}
      </Typography>
      <Divider sx={{ my: 1 }} />
      <Typography>
        ФИО:
        <Typography component='span' sx={{ fontWeight: 'bold', marginLeft: '5px' }}>
          {fullName}
        </Typography>
      </Typography>
      <Typography>
        Дата рождения:
        <Typography component='span' sx={{ fontWeight: 'bold', marginLeft: '5px' }}>
          {birthDate}
        </Typography>
      </Typography>
      <Typography>
        Пол:
        <Typography component='span' sx={{ fontWeight: 'bold', marginLeft: '5px' }}>
          {gender}
        </Typography>
      </Typography>
      <Typography>
        Серия и номер паспорта:
        <Typography component='span' sx={{ fontWeight: 'bold', marginLeft: '5px' }}>
          {passport}
        </Typography>
      </Typography>
    </Card>
  );
};
