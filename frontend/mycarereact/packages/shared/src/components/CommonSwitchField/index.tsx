import { FC, memo } from 'react';
import { FormControlLabel, Typography } from '@mui/material';

import { UseControllerProps, useController } from 'react-hook-form';

import CustomSwitch from '../CustomSwitch';
import { FORM_FIELD_LABELS } from '../../consts';

export interface ISwitchProps extends UseControllerProps {
  label?: string;
  onAfterChange?: (v: boolean) => void;
}

const CommonSwitchField: FC<ISwitchProps> = (props) => {
  const {
    field,
    fieldState: { error },
  } = useController(props);

  return (
    <div>
      <FormControlLabel
        {...field}
        control={<CustomSwitch checked={Boolean(field.value)} />}
        onChange={(e, checked) => {
          field?.onChange(e);
          props?.onAfterChange?.(checked);
        }}
        label={
          <Typography fontSize='0.8rem' variant='body2'>
            {FORM_FIELD_LABELS[field.name] ?? props.label}
          </Typography>
        }
      />
      <Typography color='error.main' variant='body2' component='p' fontSize={14}>
        {error?.message}
      </Typography>
    </div>
  );
};

export default memo(CommonSwitchField);
