import { Typography } from '@mui/material';

type Props = {
  children: string;
};

export const Legend = ({ children }: Props) => (
  <Typography color="text.secondary" fontWeight="bold" mb={3} component="legend" variant="h6">
    {children}
  </Typography>
);
