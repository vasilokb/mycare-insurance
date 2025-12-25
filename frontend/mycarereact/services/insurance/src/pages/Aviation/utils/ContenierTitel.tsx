import { Typography } from '@mui/material';
interface Props {
  title: string;
}
export const ContenierTitel = ({ ...props }: Props) => {
  return (
    <Typography
      color='text.secondary'
      fontWeight='bold'
      mt={3}
      mb={3}
      component='legend'
      variant='h6'
      sx={{
        display: 'grid',
        placeItems: 'center',
        textAlign: 'center',
        wordWrap: 'break-word',
      }}
    >
      {props.title}
    </Typography>
  );
};
