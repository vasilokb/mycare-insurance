import { FC, memo } from 'react';
import { FilledInputProps, Grid, InputProps, OutlinedInputProps, TextField } from '@mui/material';
import { useController, UseControllerProps, useFormContext } from 'react-hook-form';

import { FORM_FIELD_LABELS, TFormFieldLabel } from '../../shared/utils/consts';

interface IProps extends UseControllerProps {
  InputProps?: Partial<FilledInputProps> | Partial<OutlinedInputProps> | Partial<InputProps>;
}

const CommonTextField: FC<IProps> = ({ InputProps, ...props }) => {
  const isOptional = props.rules?.required === false;
  const {
    field,
    fieldState: { error, invalid },
  } = useController(props);
  const formContext = useFormContext();

  if (isOptional && field.value === '' && formContext && invalid) {
    formContext.clearErrors(field.name);
  }

  const label = FORM_FIELD_LABELS[field.name as TFormFieldLabel];
  return (
    <TextField
      error={invalid}
      helperText={error?.message}
      {...field}
      sx={{ width: '100%' }}
      InputProps={{
        ...InputProps,
        endAdornment: (
          <Grid container alignItems='center' xs={3} justifyContent='end'>
            {InputProps?.endAdornment}
          </Grid>
        ),
      }}
      label={label + (isOptional ? '' : '*')}
      variant='outlined'
    />
  );
};

export default memo(CommonTextField);
