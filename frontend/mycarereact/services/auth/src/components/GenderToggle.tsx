import { FC, memo } from 'react';
import { useController, useFormContext } from 'react-hook-form';
import { Typography } from '@mui/material';

import { IFormFieldProps } from 'types/form.types';
import { Toggle } from 'ui';

const options = [
  { label: 'Мужской', value: 'MALE' },
  { label: 'Женский', value: 'FEMALE' },
];

const GenderToggle: FC<IFormFieldProps> = ({ ...props }) => {
  const isOptional = props.rules?.required === false;
  const {
    field,
    fieldState: { invalid, error },
  } = useController(props);
  const formContext = useFormContext();

  if (isOptional && field.value === '' && formContext && invalid) {
    formContext.clearErrors(field.name);
  }

  return (
    <div>
      <Typography
        color={error ? 'error' : 'text.primary'}
        textAlign='left'
        fontSize={12}
        sx={{ mb: 0 }}
      >
        Ваш пол
      </Typography>
      <Toggle
        sx={{ width: '50%' }}
        options={options}
        value={'' + field.value}
        setValue={(v) => field?.onChange(v)}
        error={error}
      />
    </div>
  );
};

export default memo(GenderToggle);
