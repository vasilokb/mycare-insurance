import { FC, memo, ReactNode } from 'react';
import { Grid, TextField } from '@mui/material';
import { useController } from 'react-hook-form';
import ReactInputMask from 'react-input-mask';

import { IFormFieldProps } from 'types/form.types';
import { FORM_FIELD_LABELS } from 'lib/utils';
import SuccessMark from './SuccessMark';
import { InfoPopover } from 'components';

interface IProps extends IFormFieldProps {
  info?: ReactNode;
}

const PhoneNumberField: FC<IProps> = ({ info, bg = 'default', ...props }) => {
  const isOptional = props.rules?.required === false;
  const {
    field,
    fieldState: { error, invalid },
  } = useController({ ...props, rules: { ...props.rules, pattern: /[0-9]*/ } });
  const label = FORM_FIELD_LABELS[field.name];

  return (
    <ReactInputMask {...field} value={field.value as string} mask="+7(999)999-99-99">
      <TextField
        error={invalid}
        helperText={error?.message}
        type="text"
        label={label + (isOptional ? '' : '*')}
        variant="outlined"
        sx={{ width: '100%' }}
        InputProps={{
          sx: error ? {} : { backgroundColor: `background.${bg}` },
          endAdornment: (
            <Grid container alignItems="center" xs={3} justifyContent="end">
              <SuccessMark isSuccess={!invalid && !!field.value} />
              {info && <InfoPopover info={info} />}
            </Grid>
          ),
        }}
      />
    </ReactInputMask>
  );
};

export default memo(PhoneNumberField);
