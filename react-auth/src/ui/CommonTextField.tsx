import { FC, memo, ReactNode } from 'react';
import { FilledInputProps, Grid, InputProps, OutlinedInputProps, TextField } from '@mui/material';
import { useController, useFormContext } from 'react-hook-form';

import { IFormFieldProps } from 'types/form.types';
import { FORM_FIELD_LABELS } from 'lib/utils';
import SuccessMark from './SuccessMark';
import { InfoPopover } from 'components';

interface IProps extends IFormFieldProps {
  InputProps?: Partial<FilledInputProps> | Partial<OutlinedInputProps> | Partial<InputProps>;
  info?: ReactNode;
}

const CommonTextField: FC<IProps> = ({ InputProps, info, bg = 'default', ...props }) => {
  const isOptional = props.rules?.required === false;
  const {
    field,
    fieldState: { error, invalid },
  } = useController(props);
  const formContext = useFormContext();

  if (isOptional && field.value === '' && formContext && invalid) {
    formContext.clearErrors(field.name);
  }

  const label = FORM_FIELD_LABELS[field.name];
  return (
    <TextField
      error={invalid}
      helperText={error?.message}
      {...field}
      sx={{ width: '100%' }}
      InputProps={{
        ...InputProps,
        sx: { backgroundColor: `background.${bg}` },
        endAdornment: (
          <Grid container alignItems="center" xs={3} justifyContent="end">
            <SuccessMark isSuccess={!invalid && !!field.value} />
            {info && <InfoPopover info={info} />}
            {InputProps?.endAdornment}
          </Grid>
        ),
      }}
      label={label + (isOptional ? '' : '*')}
      variant="outlined"
    />
  );
};

export default memo(CommonTextField);
