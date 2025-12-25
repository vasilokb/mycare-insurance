import { Typography } from '@mui/material';
import s from '../styles/form.module.css';
export const FormHeader = ({ children }: { children: React.ReactNode }) => (
  <header>
    <Typography className={s.header} color="text.primary" variant="h4">
      {children}
    </Typography>
  </header>
);
