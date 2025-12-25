import { FC } from 'react';
import { Typography } from '@mui/material';
import { useController, UseControllerProps, useFormContext } from 'react-hook-form';

import { Toggle } from '../../shared/ui';

const options = [
  { label: 'Прокси', value: 'proxy' },
  { label: 'Диаграмма', value: 'chart' },
];

const BasisDocumentTypeToggle: FC<UseControllerProps> = (props) => {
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
    <>
      <Typography
        color={error ? 'error' : 'text.primary'}
        textAlign='left'
        fontSize={12}
        sx={{ mb: 0 }}
      >
        Тип документа
      </Typography>
      <Toggle
        sx={{ width: '50%' }}
        options={options}
        value={'' + field.value}
        setValue={(v) => field?.onChange(v)}
        error={error}
      />
    </>
  );
};

export default BasisDocumentTypeToggle;
