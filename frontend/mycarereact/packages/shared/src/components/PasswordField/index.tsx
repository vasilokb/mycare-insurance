import { FC, memo, ReactNode, useState } from 'react';
import { VisibilityOff, Visibility } from '@mui/icons-material';
import { TextField, IconButton, Grid2, Typography } from '@mui/material';
import { useController, UseControllerProps } from 'react-hook-form';

import { FORM_FIELD_LABELS } from '../../consts';
import InfoPopover from '../InfoPopover';
import SuccessMark from '../SuccessMark';

export interface IPasswordFieldProps extends UseControllerProps {
  info?: ReactNode;
  bg?: 'box' | 'default' | 'paper';
}

const defaultInfo = (
  <>
    <Typography>Пароль должен содержать не менее 8 символов</Typography>
    <Typography>латинского алфавита, включая верхний и нижний регистр,</Typography>
    <Typography>минимум одну цифру и специальный символ</Typography>
  </>
);

const PasswordField: FC<IPasswordFieldProps> = ({ info = defaultInfo, bg = 'box', ...props }) => {
  const [isShow, setIsShow] = useState(false);
  const {
    field,
    fieldState: { error, invalid },
  } = useController(props);
  const label = FORM_FIELD_LABELS[props.name];

  const toggleVisibility = () => {
    setIsShow(!isShow);
  };

  return (
    <TextField
      {...field}
      error={invalid}
      sx={{ width: '100%' }}
      helperText={error?.message}
      label={label ?? 'Пароль'}
      type={isShow ? 'text' : 'password'}
      variant='outlined'
      slotProps={{
        htmlInput: {
          maxLength: props?.rules?.maxLength,
        },
        input: {
          sx: { backgroundColor: `background.${bg}` },
          endAdornment: (
            <Grid2 flexWrap='nowrap' container alignItems='center' justifyContent='end'>
              <SuccessMark isSuccess={!invalid && !!field.value} />
              {info && <InfoPopover info={info} />}
              <IconButton
                onClick={toggleVisibility}
                role='switch'
                aria-label={isShow ? 'Спрятать пароль' : 'Отобразить пароль'}
                aria-checked={isShow}
              >
                {isShow ? <VisibilityOff /> : <Visibility />}
              </IconButton>
            </Grid2>
          ),
        },
      }}
    />
  );
};

export default memo(PasswordField);
