import { FC, memo } from 'react';
import { useController, UseControllerProps } from 'react-hook-form';
import { FORM_FIELD_LABELS } from '../../consts';
import { Box, FormControl, InputLabel, MenuItem, Select, Typography } from '@mui/material';

interface IOption {
  label: string;
  value: string;
}

export interface ISelectProps extends UseControllerProps {
  label?: string;
  multiline?: boolean;
  rows?: number;
  options: IOption[];
}

const ITEM_HEIGHT = 48;
const ITEM_WIDTH = 48;
const ITEM_PADDING_TOP = 8;

const MenuProps = {
  PaperProps: {
    style: {
      maxHeight: ITEM_HEIGHT * 4.5 + ITEM_PADDING_TOP,
      width: ITEM_WIDTH,
    },
  },
};
const CommonSelectField: FC<ISelectProps> = (props) => {
  const options = props.options;
  const isOptional = props.rules?.required === false;
  const {
    field,
    fieldState: { error, invalid },
  } = useController(props);

  const label = FORM_FIELD_LABELS[field.name] ?? props.label;

  return (
    <Box sx={{ minWidth: 120 }}>
      <FormControl fullWidth>
        <InputLabel id='demo-simple-select-label'>{label + (isOptional ? '' : '*')}</InputLabel>
        <Select
          labelId='demo-simple-select-label'
          label={label + (isOptional ? '' : '*')}
          id='demo-simple-select'
          value={field.value ? field.value : ''}
          onChange={field.onChange}
          ref={field.ref}
          error={invalid}
          MenuProps={MenuProps}
          name={field.name}
        >
          {options.map((option) => {
            return (
              <MenuItem key={option.value} value={option.value}>
                {option.label}
              </MenuItem>
            );
          })}
        </Select>
      </FormControl>
      <Typography color='error.main' variant='body2' component='p' fontSize={14} mx={2}>
        {error?.message}
      </Typography>
    </Box>
  );
};

export default memo(CommonSelectField);
