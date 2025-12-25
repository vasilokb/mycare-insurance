import { Box, Button, Typography } from '@mui/material';
import { AviationForm } from 'pages/Aviation/types/TypesAviation';
import { useController, UseControllerProps, useFormContext } from 'react-hook-form';

type CommonProps = {
  label?: string;
  isDisabled?: boolean;
};

type Props = UseControllerProps<AviationForm> & CommonProps;

export const CounterAviation = (props: Props) => {
  const {
    fieldState: { error },
  } = useController(props as Props);
  const { setValue, getValues } = useFormContext();
  const value = getValues(`${props.name}`);
  const Change = (e: { target: { value: unknown } }) => {
    setValue(`${props.name}`, Number(e.target.value));
  };

  return (
    <Box sx={{ display: 'flex', flexDirection: 'column' }} className="inputCounter">
      <label>{props.label}</label>
      <Box component="div">
        <Button
          variant="contained"
          onClick={() => {
            if (Number(value) > 0) {
              setValue(`${props.name}`, Number(value) - 1);
            }
          }}
        >
          -
        </Button>
        <input aria-label="" placeholder="0" value={value} onChange={Change} />

        <Button
          variant="contained"
          onClick={() => {
            setValue(`${props.name}`, Number(value) + 1);
          }}
        >
          +
        </Button>
      </Box>
      <Typography color="error.main" variant="body2" component="p">
        {value ? null : error?.message}
      </Typography>
    </Box>
  );
};
