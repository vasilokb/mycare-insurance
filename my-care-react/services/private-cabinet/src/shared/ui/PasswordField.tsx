import { FC, memo, ReactNode, useState } from 'react';
import { VisibilityOff, Visibility } from '@mui/icons-material';
import { TextField, IconButton, Grid } from '@mui/material';
import { useController, UseControllerProps } from 'react-hook-form';

import { FORM_FIELD_LABELS, TFormFieldLabel } from 'shared/utils/consts';

interface IProps extends UseControllerProps {
  info?: ReactNode;
}

const PasswordField: FC<IProps> = (props) => {
  const [isShow, setIsShow] = useState(false);
  const {
    field,
    fieldState: { error, invalid },
  } = useController(props);
  const label = FORM_FIELD_LABELS[field.name as TFormFieldLabel];
  const toggleVisibility = () => {
    setIsShow(!isShow);
  };

  return (
    <TextField
      {...field}
      error={invalid}
      sx={{ width: '100%' }}
      helperText={error?.message}
      label={`${label}*`}
      type={isShow ? 'text' : 'password'}
      variant="outlined"
      InputProps={{
        endAdornment: (
          <Grid container alignItems="center" xs={5} justifyContent="end">
            <IconButton
              onClick={toggleVisibility}
              role="switch"
              aria-label={isShow ? 'Спрятать пароль' : 'Отобразить пароль'}
              aria-checked={isShow}
            >
              {isShow ? <VisibilityOff /> : <Visibility />}
            </IconButton>
          </Grid>
        ),
      }}
    />
  );
};

export default memo(PasswordField);
