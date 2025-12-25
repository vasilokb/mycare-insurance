import {
  Box,
  Checkbox,
  FormControl,
  FormControlLabel,
  InputLabel,
  MenuItem,
  Radio,
  RadioGroup,
  Select,
  TextField,
  Typography,
} from '@mui/material';
import { DatePicker, LocalizationProvider } from '@mui/x-date-pickers';
import { ruRU } from '@mui/x-date-pickers/locales';
import { AdapterDateFns } from '@mui/x-date-pickers/AdapterDateFnsV3';
import { UseControllerProps, useController } from 'react-hook-form';
import InputMask from 'react-input-mask';
import { ru } from 'date-fns/locale/ru';
import styles from './FormFields.module.scss';
import { DmsForm } from 'pages/FinancialRisks/ApplicationFilling/types/formTypes';
import { ConstructionForm } from 'pages/CorporateRisks/ConstructionInstallationWorks/Form/types';
import { CustomSwitch } from './CustomUI/CustomSwitch';
import { getLabel } from './utils';
import { CargoForm } from 'pages/CorporateRisks/InsuranceCargo/Form/types';
import { CommercialForm } from 'pages/RealProperties/Commercial/Form/validation/CommercialForm';

type Props = UseControllerProps<DmsForm> & { label?: string };
type ConstructionProps = UseControllerProps<ConstructionForm> & { label?: string };
type CargoProps = UseControllerProps<CargoForm> & { label?: string };
type CommercialProps = UseControllerProps<CommercialForm> & { label?: string };

type DataPickerProps = UseControllerProps<DmsForm> & {
  minDate?: Date;
  maxDate?: Date;
  label?: string;
  isDisabled?: boolean;
};
type DataPickerPropsCommerical = UseControllerProps<CommercialForm> & {
  minDateStart?: Date;
  minDate?: Date;
  maxDate?: Date;
  label?: string;
  isDisabled?: boolean;
};
type PropsWithOptions = Props & {
  options: { label: string; value: string; disabled?: boolean; defaultValue?: string }[];
};
type ConstructionPropsWithOptions = ConstructionProps & {
  options: { label: string; value: string }[];
};
type CargoPropsWithOptions = CargoProps & {
  options: { label: string; value: string }[];
};

export const CommonTextField = (
  props: Props | ConstructionProps | CargoProps | CommercialProps
) => {
  const isOptional = props.rules?.required === false;
  const {
    field,
    fieldState: { error, invalid },
  } = useController(props as Props);

  const label = getLabel(field.name, props.label);
  return (
    <TextField
      error={invalid}
      sx={{ width: '100%' }}
      helperText={error?.message}
      {...field}
      value={field.value ? field.value : ''}
      label={label + (isOptional ? '' : '*')}
      variant="outlined"
      disabled={props.disabled}
      defaultValue={props.defaultValue}
    />
  );
};

export const UppercaseTextField = (props: Props) => {
  const isOptional = props.rules?.required === false;
  const {
    field,
    fieldState: { error, invalid },
  } = useController(props);

  const label = getLabel(field.name, props.label);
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
      label={label + (isOptional ? '' : '*')}
      variant="outlined"
    />
  );
};

export const CommonNumberField = (props: Props | ConstructionProps | CargoProps) => {
  const isOptional = props.rules?.required === false;
  const {
    field,
    fieldState: { error, invalid },
  } = useController(props as Props);
  const label = getLabel(field.name, props.label);
  return (
    <TextField
      error={invalid}
      type="number"
      helperText={error?.message}
      {...field}
      disabled={props.disabled}
      value={props.defaultValue ? props.defaultValue : field.value ? field.value : ''}
      label={label + (isOptional ? '' : '*')}
      variant="outlined"
    />
  );
};

export const PhoneNumberField = (props: Props) => {
  const isOptional = props.rules?.required === false;
  const {
    field,
    fieldState: { error, invalid },
  } = useController(props);
  const label = getLabel(field.name, props.label);

  return (
    <InputMask {...field} value={field.value as string} mask="+7(999)999-99-99">
      <TextField
        error={invalid}
        helperText={error?.message}
        type="text"
        label={label + (isOptional ? '' : '*')}
        variant="outlined"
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

export const CommonSelectField = (
  props: PropsWithOptions | CargoPropsWithOptions | ConstructionPropsWithOptions
) => {
  const isOptional = props.rules?.required === false;
  const options = props.options;
  const {
    field,
    fieldState: { error, invalid },
  } = useController(props as Props);

  const label = getLabel(field.name, props.label);

  return (
    <Box sx={{ minWidth: 120 }}>
      <FormControl fullWidth={true}>
        <InputLabel id="demo-simple-select-label">{label + (isOptional ? '' : '*')}</InputLabel>
        <Select
          labelId="demo-simple-select-label"
          label={label + (isOptional ? '' : '*')}
          id="demo-simple-select"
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
      <Typography color="error.main" variant="body2" component="p" className={styles.errorMessage}>
        {error?.message}
      </Typography>
    </Box>
  );
};

export const CommonRadioGroup = (props: PropsWithOptions | ConstructionPropsWithOptions) => {
  const { field } = useController(props as Props);
  const options = props.options;
  if (Array.isArray(options)) {
    return (
      <FormControl>
        <RadioGroup
          className={styles.radioGroupFormControl}
          row={true}
          aria-labelledby="demo-row-radio-buttons-group-label"
          name={field.name}
          value={field.value ?? '12'}
          defaultValue={props.defaultValue || options[options.length - 1].value}
          onChange={field.onChange}
        >
          {options.map(({ label, value }) => (
            <FormControlLabel
              key={value}
              value={value}
              control={<Radio color="secondary" />}
              label={label}
            />
          ))}
        </RadioGroup>
      </FormControl>
    );
  }

  return null;
};

export const CommonSwitchField = (props: Props) => {
  const {
    field,
    fieldState: { error },
  } = useController(props);

  const labelText = getLabel(field.name, props.label);

  const label = (
    <Typography fontSize="0.8rem" variant="body2">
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
      <Typography color="error.main" variant="body2" component="p" className={styles.errorMessage}>
        {error?.message}
      </Typography>
    </div>
  );
};

export const CheckedSwitchField = (props: Props) => {
  const {
    field,
    fieldState: { error },
  } = useController(props);

  const labelText = getLabel(field.name, props.label);

  const label = (
    <Typography fontSize="0.8rem" variant="body2">
      {labelText}
    </Typography>
  );

  return (
    <div>
      <FormControlLabel
        {...field}
        control={<CustomSwitch disabled={true} defaultChecked={true} value={true} />}
        label={label}
      />
      <Typography color="error.main" variant="body2" component="p" className={styles.errorMessage}>
        {error?.message}
      </Typography>
    </div>
  );
};

export const CommonDatePicker = (props: DataPickerProps) => {
  const {
    field,
    fieldState: { error },
  } = useController(props);

  const label = getLabel(field.name, props.label);
  const isOptional = props.rules?.required ? !props.rules?.required : true;
  return (
    <div className={styles.fieldWrapper}>
      <LocalizationProvider
        dateAdapter={AdapterDateFns}
        adapterLocale={ru}
        localeText={ruRU.components.MuiLocalizationProvider.defaultProps.localeText}
      >
        <DatePicker
          disableFuture={true}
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
          color="error.main"
          variant="body2"
          component="p"
          className={styles.errorMessage}
        >
          {error?.message}
        </Typography>
      </LocalizationProvider>
    </div>
  );
};

export const DatePickerWithFuture = (props: DataPickerProps | DataPickerPropsCommerical) => {
  const {
    field,
    fieldState: { error },
  } = useController(props as DataPickerProps);

  const label = getLabel(field.name, props.label);
  const isOptional = props.rules?.required ? !props.rules?.required : true;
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
          color="error.main"
          variant="body2"
          component="p"
          className={styles.errorMessage}
        >
          {error?.message}
        </Typography>
      </LocalizationProvider>
    </div>
  );
};

export const DatePickerForEndDateOfInsurance = (
  props: DataPickerProps | DataPickerPropsCommerical
) => {
  const {
    field,
    fieldState: { error },
  } = useController(props as DataPickerProps);

  const label = getLabel(field.name, props.label);
  const isOptional = props.rules?.required ? !props.rules?.required : true;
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
          color="error.main"
          variant="body2"
          component="p"
          className={styles.errorMessage}
        >
          {error?.message}
        </Typography>
      </LocalizationProvider>
    </div>
  );
};

export const DatePickerOnlyYear = (props: DataPickerProps) => {
  const {
    field,
    fieldState: { error },
  } = useController(props);

  const label = getLabel(field.name, props.label);
  const isOptional = props.rules?.required ? !props.rules?.required : true;
  return (
    <div className={styles.fieldWrapper}>
      <LocalizationProvider
        dateAdapter={AdapterDateFns}
        adapterLocale={ru}
        localeText={ruRU.components.MuiLocalizationProvider.defaultProps.localeText}
      >
        <DatePicker
          views={['year']}
          disableFuture={true}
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
          color="error.main"
          variant="body2"
          component="p"
          className={styles.errorMessage}
        >
          {error?.message}
        </Typography>
      </LocalizationProvider>
    </div>
  );
};

export const CommonCheckboxField = (props: Props) => {
  const {
    field,
    fieldState: { error },
  } = useController(props);
  const label = getLabel(field.name, props.label);
  const isOptional = props.rules?.required ? !props.rules?.required : true;

  return (
    <div>
      <FormControlLabel
        {...field}
        className={styles.checkbox}
        control={<Checkbox checked={Boolean(field.value)} value={field.value} />}
        label={label + (isOptional ? '' : '*')}
      />
      <Typography color="error.main" variant="body2" component="p" className={styles.errorMessage}>
        {error?.message}
      </Typography>
    </div>
  );
};
