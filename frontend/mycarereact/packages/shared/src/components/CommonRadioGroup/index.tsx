import { FC, memo } from 'react';
import { FormControl, FormControlLabel, Radio, RadioGroup } from '@mui/material';
import { UseControllerProps, useController } from 'react-hook-form';

import './CommonRadioGroup.css';

interface IOption {
  label: string;
  value: string;
}

export interface IRadioGroupProps extends UseControllerProps {
  label?: string;
  options: IOption[];
}

const CommonRadioGroup: FC<IRadioGroupProps> = (props) => {
  const { field } = useController(props);
  const options = props.options;

  if (Array.isArray(options)) {
    return (
      <FormControl>
        <RadioGroup
          className='ui-components-radioGroupFormControl'
          row
          aria-labelledby='demo-row-radio-buttons-group-label'
          name={field.name}
          value={field.value ?? '12'}
          defaultValue={options[options.length - 1].value}
          onChange={field.onChange}
        >
          {options.map(({ label, value }) => (
            <FormControlLabel
              key={value}
              value={value}
              control={<Radio color='secondary' />}
              label={label}
            />
          ))}
        </RadioGroup>
      </FormControl>
    );
  }

  return null;
};

export default memo(CommonRadioGroup);
