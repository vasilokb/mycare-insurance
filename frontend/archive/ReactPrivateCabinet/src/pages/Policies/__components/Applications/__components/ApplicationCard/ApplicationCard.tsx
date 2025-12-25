import { CardFooterPayments } from 'pages/Policies/__components/ProfilePayments/components/CardFooterPayments';
import { Box, Tooltip, Typography } from '@mui/material';
import { CYRILLIC_LABELS } from 'consts';
import { CardHeader } from './__components/CardHeader';
import { CardFooter } from './__components/CardFooter';
import type { ApplicationCardEntity } from '../../types';
import { useLocation } from 'react-router-dom';
import s from './ApplicationCard.module.css';

export const ApplicationCard = ({ application }: { application: ApplicationCardEntity }) => {
  const cyrillicType = CYRILLIC_LABELS[application.type as keyof typeof CYRILLIC_LABELS];
  const location = useLocation();
  return (
    <Box
      component="article"
      sx={{ bgcolor: 'background.paper', boxShadow: 2 }}
      className={s.article}
    >
      <CardHeader applicationId={application.applicationId}>{cyrillicType}</CardHeader>
      <ul className={s.info}>
        {Object.entries(application.payload).map(([label, value]) => (
          <ListItem key={label} label={label} value={value} />
        ))}
        <li>
          <Typography variant="body1">Номер заявки:</Typography>
          <Typography variant="body1">{application.applicationId}</Typography>
        </li>
        <li>
          <Typography variant="body1">Дата подачи:</Typography>{' '}
          <Typography variant="body1">{application.applicationDate}</Typography>
        </li>
      </ul>
      {location.search == '?tab=payments' ? (
        <CardFooterPayments status={application.status} />
      ) : (
        <CardFooter status={application.status} />
      )}
    </Box>
  );
};

const ListItem = ({ label, value }: { label: string; value: number | string | string[] }) => {
  const cyrillicLabel = CYRILLIC_LABELS[label as keyof typeof CYRILLIC_LABELS];

  return (
    <li>
      <Typography variant="body1">{cyrillicLabel}:</Typography>
      <Typography variant="body1">
        {Array.isArray(value) ? (
          <div className={s['text-container']}>
            <Typography variant="body1" className={s['long-text']}>
              {value[0]}
            </Typography>
            <Tooltip
              title={value.slice(1).map((v) => (
                <Typography sx={{ fontSize: '1rem' }} key={v}>
                  {v}
                </Typography>
              ))}
              placement="bottom-start"
              sx={{ cursor: 'pointer' }}
            >
              <Typography variant="body1"> еще {value.length - 1}</Typography>
            </Tooltip>
          </div>
        ) : (
          value
        )}
      </Typography>
    </li>
  );
};
