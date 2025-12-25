import { Typography } from '@mui/material';
interface Props {
  title: string;
}
export const ContenierTitel = ({ ...props }: Props) => {
  return (
    <Typography
      color='text.secondary'
      fontWeight='bold'
      mb={3}
      component='legend'
      variant='h6'
      sx={{
        display: 'flex',
        justifyContent: 'center',
      }}
    >
      {props.title}
    </Typography>
  );
};
