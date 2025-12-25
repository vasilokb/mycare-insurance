import { FC } from 'react';
import { Button, Grid, Typography } from '@mui/material';
import { useNavigate } from 'react-router-dom';

const PropertyList: FC = () => {
  const navigate = useNavigate();

  return (
    <Grid container gap={2}>
      <Button onClick={() => navigate(-1)}>Назад</Button>
      <Typography variant='h4'>Мои полисы по недвижимости</Typography>
    </Grid>
  );
};

export default PropertyList;
