import { FC, memo, ReactNode, useState } from 'react';
import { VisibilityOff, Visibility } from '@mui/icons-material';
import { TextField, IconButton, Typography, Grid } from '@mui/material';
import { useController } from 'react-hook-form';

import { IFormFieldProps } from 'types/form.types';
import { FORM_FIELD_LABELS } from 'lib/utils';
import SuccessMark from './SuccessMark';
import { InfoPopover } from 'components';

interface IProps extends IFormFieldProps {
  info?: ReactNode;
}

const PasswordInfo: ReactNode = (
  <>
    <Typography>Пароль должен содержать не менее 8 символов</Typography>
    <Typography>латинского алфавита, включая верхний и нижний регистр,</Typography>
    <Typography>минимум одну цифру и специальный символ</Typography>
  </>
);

const PasswordField: FC<IProps> = ({ info = PasswordInfo, bg = 'default', ...props }) => {
  const [isShow, setIsShow] = useState(false);
  const {
    field,
    fieldState: { error, invalid },
  } = useController(props);
  const label = FORM_FIELD_LABELS[field.name];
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
        sx: { backgroundColor: `background.${bg}` },
        endAdornment: (
          <Grid container alignItems="center" xs={5} justifyContent="end">
            <SuccessMark isSuccess={!invalid && !!field.value} />
            {info && <InfoPopover info={info} />}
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
