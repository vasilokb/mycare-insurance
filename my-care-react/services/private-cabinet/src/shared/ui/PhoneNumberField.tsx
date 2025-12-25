import { FC, memo } from 'react';
import { TextField } from '@mui/material';
import { useController, UseControllerProps } from 'react-hook-form';
import ReactInputMask from 'react-input-mask';

import { FORM_FIELD_LABELS, TFormFieldLabel } from 'shared/utils/consts';

const PhoneNumberField: FC<UseControllerProps> = (props) => {
  const isOptional = props.rules?.required === false;
  const {
    field,
    fieldState: { error, invalid },
  } = useController({ ...props, rules: { ...props.rules, pattern: /[0-9]*/ } });
  const label = FORM_FIELD_LABELS[field.name as TFormFieldLabel] ?? FORM_FIELD_LABELS.phoneNumber;

  return (
    <ReactInputMask {...field} value={field.value as string} mask="+7(999)999-99-99">
      <TextField
        error={invalid}
        helperText={error?.message}
        type="text"
        label={label + (isOptional ? '' : '*')}
        variant="outlined"
        sx={{ width: '100%' }}
      />
    </ReactInputMask>
  );
};

export default memo(PhoneNumberField);
