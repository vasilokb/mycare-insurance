import { FC } from 'react';
import { Button, Typography } from '@mui/material';
import { useNavigate } from 'react-router-dom';

const PropertyItem: FC = () => {
  const navigate = useNavigate();

  return (
    <div>
      <Button onClick={() => navigate(-1)}>Назад</Button>
      <Typography>PropertyItem</Typography>
    </div>
  );
};

export default PropertyItem;
