import { Box, Typography } from '@mui/material';
import s from './DetailsBlock.module.css';

type DetailsBlockProps = {
  header: string;
  entries: [string, string][];
};

export const DetailsBlock = ({ header, entries }: DetailsBlockProps) => (
  <Box component="article" sx={{ bgcolor: 'background.paper' }} boxShadow={1} className={s.article}>
    <Box component="header" sx={{ bgcolor: 'primary.main' }} boxShadow={1} className={s.header}>
      <Typography variant="h4" sx={{ color: '#fff' }}>
        {header}
      </Typography>
    </Box>
    <main className={s.main}>
      <ul className={s.list}>
        {entries.map(([label, value]) => (
          <li key={label} className={s.field}>
            <Typography variant="body1" sx={{ color: 'text.secondary' }}>
              {label}
            </Typography>
            <Typography variant="body1" sx={{ color: 'text.primary' }}>
              {value}
            </Typography>
          </li>
        ))}
      </ul>
    </main>
  </Box>
);
