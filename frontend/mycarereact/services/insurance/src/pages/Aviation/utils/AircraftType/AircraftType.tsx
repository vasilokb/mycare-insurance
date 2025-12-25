import { Box, Button, Typography } from '@mui/material';
import s from './AircraftType.module.css';
import { useController, useFormContext } from 'react-hook-form';
import { SyntheticEvent } from 'react';
import { AviationProps } from 'shared/ui/FormFields/FormFields';

export const AircraftType = (props: AviationProps) => {
  const {
    fieldState: { error },
  } = useController(props);
  const { setValue, getValues } = useFormContext();
  const program = getValues(props.name);
  const handleClick = ({ target }: SyntheticEvent<HTMLFieldSetElement>) => {
    if (!(target instanceof HTMLButtonElement)) return;
    setValue(props.name, target.value);
  };

  return (
    <Box component='section' sx={{ marginTop: '15px', marginBottom: '15px' }}>
      <fieldset
        className={s.program}
        onClick={handleClick}
        onKeyDown={handleClick}
        role='radiogroup'
      >
        <Button role='radio' variant={program === 'SLA' ? 'contained' : 'outlined'} value='SLA'>
          сверхлёгкое ВС
        </Button>
        <Button role='radio' variant={program === 'LA' ? 'contained' : 'outlined'} value='LA'>
          лёгкое ВС
        </Button>
        <Button role='radio' variant={program === 'OTHER' ? 'contained' : 'outlined'} value='OTHER'>
          другое ВС
        </Button>
      </fieldset>
      <Typography color='error.main' variant='body2' component='p' sx={{ textAlign: 'center' }}>
        {program ? null : error?.message}
      </Typography>
    </Box>
  );
};
