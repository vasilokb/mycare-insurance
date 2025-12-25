import { Link } from 'react-router-dom';
import { Box, Button, Typography } from '@mui/material';
import { CYRILLIC_LABELS } from 'consts';
import { Wrapper } from 'components/UI/elements';
import type { ReactNode } from 'react';
import type { PolicyCardEntity } from '../../types';
import s from './PolicyCard.module.css';

export const PolicyCard = ({ policy }: { policy: PolicyCardEntity }) => {
  const cyrillicType = CYRILLIC_LABELS[policy.type as keyof typeof CYRILLIC_LABELS];
  return (
    <Wrapper component="article" className={s.article}>
      <Box component="header" sx={{ bgcolor: 'primary.main' }} className={s.header}>
        <Typography variant="h4" sx={{ color: '#f8f4f8' }}>
          {cyrillicType}
        </Typography>
      </Box>
      <ul className={s.info}>
        {Object.entries(policy.payload).map(([label, value]) => (
          <ListItem key={label} label={label} value={value} />
        ))}
        <li>
          <Typography variant="body1">Номер полиса:</Typography>
          <ListItemValue>{policy.policyId}</ListItemValue>
        </li>
        <li>
          <Typography variant="body1">Срок действия:</Typography>{' '}
          <ListItemValue>{policy.policyDuration}</ListItemValue>
        </li>
      </ul>
      <footer className={s.footer}>
        <Link to={policy.policyId}>
          <Button variant="outlined">Продлить</Button>
        </Link>
      </footer>
    </Wrapper>
  );
};

const ListItem = ({ label, value }: { label: string; value: number | string | string[] }) => {
  const cyrillicLabel = CYRILLIC_LABELS[label as keyof typeof CYRILLIC_LABELS];

  return (
    <li>
      <Typography variant="body1" className={s.label}>
        {cyrillicLabel}:
      </Typography>
      <ListItemValue>
        {Array.isArray(value) ? (
          <div className={s['text-container']}>
            <Typography variant="body1" className={s['long-text']}>
              {value[0]}
            </Typography>
            <ListItemValue> еще {value.length - 1}</ListItemValue>
          </div>
        ) : (
          value
        )}
      </ListItemValue>
    </li>
  );
};

const ListItemValue = ({ children }: { children: ReactNode }) => (
  <Typography variant="body1" sx={{ color: 'text.primary' }}>
    {children}
  </Typography>
);
