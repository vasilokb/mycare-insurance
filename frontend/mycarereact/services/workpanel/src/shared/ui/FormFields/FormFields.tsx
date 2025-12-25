import {
  Box,
  Checkbox,
  FormControl,
  FormControlLabel,
  Input,
  InputLabel,
  MenuItem,
  Radio,
  RadioGroup,
  Select,
  TextField,
  Typography,
} from '@mui/material';
import { DatePicker, LocalizationProvider } from '@mui/x-date-pickers';
import { AdapterDateFns } from '@mui/x-date-pickers/AdapterDateFnsV3';
import { ruRU } from '@mui/x-date-pickers/locales';
import { ru } from 'date-fns/locale/ru';
import { FC, useMemo } from 'react';
import { useController } from 'react-hook-form';
import InputMask from 'react-input-mask';

import { CustomSwitch } from './CustomUI/CustomSwitch';
import styles from './FormFields.module.scss';
import {
  CargoProps,
  CargoPropsWithOptions,
  CommercialProps,
  ConstructionProps,
  ConstructionPropsWithOptions,
  DataPickerProps,
  DataPickerPropsCommerical,
  Props,
  PropsWithOptions,
} from './types';
import { getLabel } from './utils';
export const CommonTextField: FC<
  (Props | ConstructionProps | CargoProps | CommercialProps) & {
    width?: string | number;
    height?: string | number;
  }
> = (props) => {
  const isOptional = props.rules?.required === false;

  const {
    field,
    fieldState: { error, invalid },
  } = useController(props as Props);

  const label = getLabel(field.name, props.label);

  return (
    <TextField
      error={invalid}
      sx={{
        width: props.width || undefined,
        '& .MuiOutlinedInput-root': {
          height: 'auto',
          alignItems: 'start',
        },
        '& .MuiOutlinedInput-input': {
          minHeight: props.height || '100px',
          maxHeight: '300px',
          overflow: 'hidden',
          textOverflow: 'ellipsis',
          display: 'block',
          whiteSpace: 'pre-wrap',
        },
      }}
      helperText={error?.message}
      {...field}
      multiline
      value={field.value || ''}
      onInput={(e) => {
        const input = e.target as HTMLTextAreaElement;
        input.style.height = 'auto';
        input.style.height = `${input.scrollHeight}px`;
      }}
      label={label + (isOptional ? '' : '*')}
      variant='outlined'
      disabled={props.disabled}
      defaultValue={props.defaultValue}
    />
  );
};

export const UppercaseTextField: FC<Props> = (props) => {
  const isOptional = props.rules?.required === false;

  const {
    field,
    fieldState: { error, invalid },
  } = useController(props);

  const label = useMemo(() => {
    return getLabel(field.name, props.label) + isOptional ? '' : '*';
  }, [field.name, isOptional, props.label]);

  return (
    <TextField
      error={invalid}
      helperText={error?.message}
      {...field}
      onChange={(e) => {
        const uppercaseValue =
          typeof e.target.value === 'string' ? e.target.value.toUpperCase() : e.target.value;
        field.onChange(uppercaseValue);
      }}
      value={field.value ? field.value : ''}
      label={label}
      variant='outlined'
    />
  );
};

export const CommonNumberField: FC<
  (Props | ConstructionProps | CargoProps) & { width?: string | number }
> = (props) => {
  const isOptional = props.rules?.required === false;
  const {
    field,
    fieldState: { error, invalid },
  } = useController(props as Props);
  const label = getLabel(field.name, props.label);

  return (
    <TextField
      error={invalid}
      type='number'
      helperText={error?.message}
      {...field}
      disabled={props.disabled}
      value={props.defaultValue ? props.defaultValue : field.value ? field.value : ''}
      label={label + (isOptional ? '' : '*')}
      variant='outlined'
      sx={props.width ? { width: props.width } : undefined}
    />
  );
};

export const PhoneNumberField: FC<Props> = (props) => {
  const isOptional = props.rules?.required === false;
  const {
    field,
    fieldState: { error, invalid },
  } = useController(props);
  const label = getLabel(field.name, props.label);

  return (
    <InputMask {...field} value={field.value as string} mask='+7(999)999-99-99'>
      <TextField
        error={invalid}
        helperText={error?.message}
        type='text'
        label={label + (isOptional ? '' : '*')}
        variant='outlined'
      />
    </InputMask>
  );
};

const ITEM_HEIGHT = 48;
const ITEM_PADDING_TOP = 8;
const MenuProps = {
  PaperProps: {
    style: {
      maxHeight: ITEM_HEIGHT * 4.5 + ITEM_PADDING_TOP,
      width: 250,
    },
  },
};

export const CommonSelectField: FC<
  (PropsWithOptions | CargoPropsWithOptions | ConstructionPropsWithOptions) & {
    width?: string | number;
  }
> = (props) => {
  const isOptional = props.rules?.required === false;

  const {
    field,
    fieldState: { error, invalid },
  } = useController(props as Props);

  const label = getLabel(field.name, props.label);

  return (
    <Box sx={{ minWidth: 120, width: props.width || undefined }}>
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
          {props.options.map((option) => {
            return (
              <MenuItem key={option.value} value={option.value}>
                {option.label}
              </MenuItem>
            );
          })}
        </Select>
      </FormControl>
      <Typography color='error.main' variant='body2' component='p' className={styles.errorMessage}>
        {error?.message}
      </Typography>
    </Box>
  );
};

export const CommonRadioGroup: FC<PropsWithOptions | ConstructionPropsWithOptions> = ({
  options,
  ...props
}) => {
  const { field } = useController(props as Props);

  if (Array.isArray(options)) {
    return (
      <FormControl>
        <RadioGroup
          className={styles.radioGroupFormControl}
          row
          aria-labelledby='demo-row-radio-buttons-group-label'
          name={field.name}
          value={field.value ?? '12'}
          defaultValue={props.defaultValue || options[options.length - 1].value}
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

export const CommonSwitchField: FC<Props> = (props) => {
  const {
    field,
    fieldState: { error },
  } = useController(props);

  const labelText = getLabel(field.name, props.label);

  const label = (
    <Typography fontSize='0.8rem' variant='body2'>
      {labelText}
    </Typography>
  );

  return (
    <div>
      <FormControlLabel
        {...field}
        control={<CustomSwitch checked={Boolean(field.value)} />}
        label={label}
      />
      <Typography color='error.main' variant='body2' component='p' className={styles.errorMessage}>
        {error?.message}
      </Typography>
    </div>
  );
};

export const CheckedSwitchField: FC<Props> = (props) => {
  const {
    field,
    fieldState: { error },
  } = useController(props);

  const labelText = getLabel(field.name, props.label);

  const label = (
    <Typography fontSize='0.8rem' variant='body2'>
      {labelText}
    </Typography>
  );

  return (
    <div>
      <FormControlLabel
        {...field}
        control={<CustomSwitch disabled defaultChecked value />}
        label={label}
      />
      <Typography color='error.main' variant='body2' component='p' className={styles.errorMessage}>
        {error?.message}
      </Typography>
    </div>
  );
};
export const CommonAllDatePicker: FC<DataPickerProps | DataPickerPropsCommerical> = (props) => {
  const {
    field,
    fieldState: { error },
  } = useController(props as DataPickerProps);

  const label = getLabel(field.name, props.label);
  const isOptional = props.rules?.required === false;

  return (
    <div className={styles.fieldWrapper}>
      <LocalizationProvider
        dateAdapter={AdapterDateFns}
        adapterLocale={ru}
        localeText={ruRU.components.MuiLocalizationProvider.defaultProps.localeText}
      >
        <DatePicker
          name={field.name}
          onChange={(value: Date) => {
            field.onChange(value);
          }}
          disabled={props.isDisabled}
          ref={field.ref}
          label={label + (isOptional ? '' : '*')}
        />
        <Typography
          color='error.main'
          variant='body2'
          component='p'
          className={styles.errorMessage}
        >
          {error?.message}
        </Typography>
      </LocalizationProvider>
    </div>
  );
};

export const CommonDatePicker: FC<
  (DataPickerProps | DataPickerPropsCommerical) & { width?: string | number }
> = (props) => {
  const {
    field,
    fieldState: { error },
  } = useController(props as DataPickerProps);

  const label = getLabel(field.name, props.label);
  const isOptional = props.rules?.required === false;

  return (
    <div className={styles.fieldWrapper} style={{ width: props.width || 'auto' }}>
      <LocalizationProvider
        dateAdapter={AdapterDateFns}
        adapterLocale={ru}
        localeText={ruRU.components.MuiLocalizationProvider.defaultProps.localeText}
      >
        <DatePicker
          disableFuture
          minDate={props.minDate}
          maxDate={props.maxDate}
          defaultValue={field.value ? new Date(String(field.value)) : null}
          name={field.name}
          onChange={(value: Date) => {
            field.onChange(value);
          }}
          disabled={props.isDisabled}
          ref={field.ref}
          label={label + (isOptional ? '' : '*')}
          slotProps={{
            textField: {
              sx: { width: props.width || undefined },
              error: !!error,
              helperText: error?.message,
            },
          }}
        />
      </LocalizationProvider>
    </div>
  );
};

export const DatePickerWithFuture: FC<DataPickerProps | DataPickerPropsCommerical> = (props) => {
  const {
    field,
    fieldState: { error },
  } = useController(props as DataPickerProps);

  const label = getLabel(field.name, props.label);
  const isOptional = props.rules?.required === false;

  return (
    <div className={styles.fieldWrapper}>
      <LocalizationProvider
        dateAdapter={AdapterDateFns}
        adapterLocale={ru}
        localeText={ruRU.components.MuiLocalizationProvider.defaultProps.localeText}
      >
        <DatePicker
          minDate={props.minDate}
          defaultValue={field.value ? new Date(String(field.value)) : null}
          name={field.name}
          onChange={(value: Date) => {
            field.onChange(value);
          }}
          disabled={props.isDisabled}
          ref={field.ref}
          label={label + (isOptional ? '' : '*')}
        />
        <Typography
          color='error.main'
          variant='body2'
          component='p'
          className={styles.errorMessage}
        >
          {error?.message}
        </Typography>
      </LocalizationProvider>
    </div>
  );
};

export const DatePickerForEndDateOfInsurance: FC<DataPickerProps | DataPickerPropsCommerical> = (
  props
) => {
  const {
    field,
    fieldState: { error },
  } = useController(props as DataPickerProps);

  const label = getLabel(field.name, props.label);
  const isOptional = props.rules?.required === false;

  return (
    <div className={styles.fieldWrapper}>
      <LocalizationProvider
        dateAdapter={AdapterDateFns}
        adapterLocale={ru}
        localeText={ruRU.components.MuiLocalizationProvider.defaultProps.localeText}
      >
        <DatePicker
          minDate={props.minDate}
          value={field.value ? new Date(String(field.value)) : null}
          defaultValue={field.value ? new Date(String(field.value)) : null}
          name={field.name}
          onChange={(value: Date) => {
            field.onChange(value);
          }}
          disabled={props.isDisabled}
          ref={field.ref}
          label={label + (isOptional ? '' : '*')}
        />
        <Typography
          color='error.main'
          variant='body2'
          component='p'
          className={styles.errorMessage}
        >
          {error?.message}
        </Typography>
      </LocalizationProvider>
    </div>
  );
};

export const DatePickerOnlyYear: FC<DataPickerProps> = (props) => {
  const {
    field,
    fieldState: { error },
  } = useController(props);

  const label = getLabel(field.name, props.label);
  const isOptional = props.rules?.required === false;

  return (
    <div className={styles.fieldWrapper}>
      <LocalizationProvider
        dateAdapter={AdapterDateFns}
        adapterLocale={ru}
        localeText={ruRU.components.MuiLocalizationProvider.defaultProps.localeText}
      >
        <DatePicker
          views={['year']}
          disableFuture
          minDate={props.minDate}
          maxDate={props.maxDate}
          defaultValue={field.value ? new Date(String(field.value)) : null}
          name={field.name}
          onChange={(value: Date) => {
            field.onChange(value);
          }}
          disabled={props.isDisabled}
          ref={field.ref}
          label={label + (isOptional ? '' : '*')}
        />
        <Typography
          color='error.main'
          variant='body2'
          component='p'
          className={styles.errorMessage}
        >
          {error?.message}
        </Typography>
      </LocalizationProvider>
    </div>
  );
};

export const CommonCheckboxField: FC<Props> = (props) => {
  const {
    field,
    fieldState: { error },
  } = useController(props);
  const label = getLabel(field.name, props.label);
  const isOptional = props.rules?.required === false;

  return (
    <div>
      <FormControlLabel
        {...field}
        className={styles.checkbox}
        control={<Checkbox checked={Boolean(field.value)} value={field.value} />}
        label={label + (isOptional ? '' : '*')}
      />
      <Typography color='error.main' variant='body2' component='p' className={styles.errorMessage}>
        {error?.message}
      </Typography>
    </div>
  );
};

export const CommonFileField: FC<Props & { width?: string | number; height?: string | number }> = (
  props
) => {
  const isOptional = props.rules?.required === false;

  const {
    field,
    fieldState: { error, invalid },
  } = useController(props as Props);

  const label = getLabel(field.name, props.label);

  const handleFileChange = (event: React.ChangeEvent<HTMLInputElement>) => {
    const file = event.target.files ? event.target.files[0] : null;
    field.onChange(file);
  };

  return (
    <Box sx={{ minWidth: 120, width: props.width || undefined }}>
      <FormControl fullWidth>
        <InputLabel htmlFor={field.name}>{label + (isOptional ? '' : '*')}</InputLabel>
        <Input
          {...field}
          id={field.name}
          type='file'
          onChange={handleFileChange}
          error={invalid}
          inputRef={field.ref}
          fullWidth
        />
      </FormControl>
      {error && (
        <Typography
          color='error.main'
          variant='body2'
          component='p'
          className={styles.errorMessage}
        >
          {error?.message}
        </Typography>
      )}
    </Box>
  );
};
