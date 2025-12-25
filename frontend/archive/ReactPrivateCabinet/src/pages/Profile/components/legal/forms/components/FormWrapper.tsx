import { Box } from '@mui/material';
import s from '../styles/form.module.css';

export const FormWrapper = ({ children }: { children: React.ReactNode }) => (
  <Box
    component="section"
    className={s.wrapper}
    bgcolor="background.paper"
    boxShadow={2}
    padding={2}
    borderRadius={2}
  >
    {children}
  </Box>
);
