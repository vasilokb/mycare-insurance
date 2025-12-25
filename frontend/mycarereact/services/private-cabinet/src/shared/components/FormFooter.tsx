import { Button, Grid, Typography } from '@mui/material';
import { FC, memo, SyntheticEvent } from 'react';

interface IProps {
  onCancel: (e: SyntheticEvent) => void;
  disabled?: boolean;
}

const FormFooter: FC<IProps> = ({ onCancel, disabled }) => {
  return (
    <Grid container sx={{ width: '100%' }}>
      <Grid item xs={6}>
        <Button sx={{ width: '100%' }} onClick={onCancel}>
          Отменить
        </Button>
      </Grid>
      <Grid item xs={6}>
        <Button
          sx={{
            width: '100%',
          }}
          disabled={disabled}
          type='submit'
          variant='contained'
        >
          <Typography>Сохранить</Typography>
        </Button>
      </Grid>
    </Grid>
  );
};

export default memo(FormFooter);
