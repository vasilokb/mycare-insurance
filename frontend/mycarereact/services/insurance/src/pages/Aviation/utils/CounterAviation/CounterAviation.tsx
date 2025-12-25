import { Box, Button, Typography } from '@mui/material';
import { TCounterAviationProps } from 'pages/Aviation/types/TypesAviation';
import { useController, useFormContext } from 'react-hook-form';

export const CounterAviation = (props: TCounterAviationProps) => {
  const {
    fieldState: { error },
  } = useController(props as TCounterAviationProps);
  const { setValue, getValues } = useFormContext();
  const value = getValues(`${props.name}`);

  const handleInputChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    const newValue = Number(e.target.value);
    if (newValue <= 300) {
      setValue(`${props.name}`, newValue);
    }
  };

  const onClickMinus = () => {
    if (Number(value) > 0) {
      setValue(`${props.name}`, Number(value) - 1);
    }
  };

  const onClickPlus = () => {
    if (Number(value) < 300) {
      setValue(`${props.name}`, Number(value) + 1);
    }
  };

  return (
    <Box sx={{ display: 'flex', flexDirection: 'column' }} className='inputCounter'>
      <label>{props.label}</label>
      <Box component='div'>
        <Button variant='contained' onClick={onClickMinus}>
          -
        </Button>
        <input
          onKeyPress={(event) => {
            if (!/[0-9]/.test(event.key)) {
              event.preventDefault();
            }
          }}
          aria-label=''
          placeholder='0'
          value={value}
          onChange={handleInputChange}
        />
        <Button variant='contained' onClick={onClickPlus} disabled={Number(value) >= 300}>
          +
        </Button>
      </Box>
      <Typography color='error.main' variant='body2' component='p'>
        {value ? null : error?.message}
      </Typography>
    </Box>
  );
};
