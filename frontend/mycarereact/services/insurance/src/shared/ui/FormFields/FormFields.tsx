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
import { AdapterDateFns } from '@mui/x-date-pickers/AdapterDateFnsV3';
import { ruRU } from '@mui/x-date-pickers/locales';
import { ru } from 'date-fns/locale/ru';
import { AviationForm } from 'pages/Aviation/types/TypesAviation';
import { DmsForm } from 'pages/DMS/types/formTypes';
import { FlatForm } from 'pages/Flat/types/TypesFlat';
import { HouseForm } from 'pages/House/types/TypesHouse';
import { AutoForm } from 'pages/Travel/AutoPage/types/AutoTypes';
import { OptionsForm, TravelFormType } from 'pages/Travel/types';
import { type UseControllerProps, useController, useFormContext } from 'react-hook-form';
import InputMask from 'react-input-mask';
import { CustomSwitch } from './CustomUI/CustomSwitch';
import styles from './FormFields.module.scss';
import { getLabel } from './utils';

type CommonProps = {
  label?: string;
  isDisabled?: boolean;
};

export type Props = UseControllerProps<DmsForm> & CommonProps;

type TravelProps = UseControllerProps<TravelFormType> &
  UseControllerProps<OptionsForm> &
  CommonProps;
type AutoProps = UseControllerProps<AutoForm> & CommonProps;
type FlatProps = UseControllerProps<FlatForm> & CommonProps;
export type AviationProps = UseControllerProps<AviationForm> & CommonProps;
type HouseProps = UseControllerProps<HouseForm> & CommonProps;
export type DataPickerProps = UseControllerProps<DmsForm> & {
  minDate?: Date;
  maxDate?: Date;
} & CommonProps;
export type AviationDataPickerProps = UseControllerProps<AviationForm> & {
  minDate?: Date;
  maxDate?: Date;
} & CommonProps;
type TravelDataPickerProps = UseControllerProps<TravelFormType> &
  UseControllerProps<OptionsForm> & {
    minDate?: Date;
    maxDate?: Date;
  } & CommonProps;
export type AutoDataPickerProps = UseControllerProps<AutoForm> & {
  minDate?: Date;
  maxDate?: Date;
} & CommonProps;
type HouseDataPickerProps = UseControllerProps<HouseForm> & {
  minDate?: Date;
  maxDate?: Date;
} & CommonProps;
type FlatDataPickerProps = UseControllerProps<FlatForm> & {
  minDate?: Date;
  maxDate?: Date;
} & CommonProps;
export type PropsWithOptions = Props & { options: { label: string; value: string }[] };
type FlatPropsWithOptions = FlatProps & { options: { label: string; value: string }[] };
type HousePropsWithOptions = HouseProps & { options: { label: string; value: string }[] };
type TravelPropsWithOptions = TravelProps & { options: { label: string; value: string }[] };
export type AutoPropsWithOptions = AutoProps & { options: { label: string; value: string }[] };
export type AviationPropsWithOptions = AviationProps & {
  options: { label: string; value: string }[];
};
export const CommonTextField = (props: Props | TravelProps | AutoProps | AviationProps) => {
  const isOptional = props.rules?.required === false;

  const {
    field,
    fieldState: { error, invalid },
  } = useController(props as Props);
  const formContext = useFormContext();

  if (isOptional && field.value === '' && formContext && invalid) {
    formContext.clearErrors(field.name);
  }
  const label = getLabel(field.name, props.label);
  return (
    <TextField
      error={invalid}
      sx={{ width: '100%' }}
      helperText={error?.message}
      {...field}
      value={field.value ? field.value : ''}
      label={label + (isOptional ? '' : '*')}
      variant='outlined'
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
      variant='outlined'
    />
  );
};

export const CommonNumberField = (props: Props | AutoProps | AviationProps | FlatProps) => {
  const isOptional = props.rules?.required === false;
  const {
    field,
    fieldState: { error, invalid },
  } = useController(props as Props);

  const label = getLabel(field.name, props.label);
  return (
    <TextField
      error={invalid}
      type='text'
      helperText={error?.message}
      {...field}
      value={field.value ? field.value : ''}
      label={label + (isOptional ? '' : '*')}
      variant='outlined'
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

export const CommonSelectField = (
  props:
    | PropsWithOptions
    | TravelPropsWithOptions
    | AutoPropsWithOptions
    | HousePropsWithOptions
    | FlatPropsWithOptions
    | AviationPropsWithOptions
) => {
  const isOptional = props.rules?.required === false;
  const options = props.options as [{ value: string; label: string }];
  const {
    field,
    fieldState: { error, invalid },
  } = useController(props as DataPickerProps);

  const label = getLabel(field.name, props.label);

  return (
    <Box sx={{ minWidth: 120 }}>
      <FormControl fullWidth={true}>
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
      <Typography color='error.main' variant='body2' component='p' className={styles.errorMessage}>
        {error?.message}
      </Typography>
    </Box>
  );
};

export const CommonRadioGroup = (
  props: PropsWithOptions | AutoPropsWithOptions | AviationPropsWithOptions
) => {
  const { field } = useController(props as Props);
  const options = props.options;

  if (Array.isArray(options)) {
    return (
      <FormControl>
        <RadioGroup
          className={styles.radioGroupFormControl}
          row={true}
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

export const CommonSwitchField = (props: Props | TravelProps | AutoProps) => {
  const {
    field,
    fieldState: { error },
  } = useController(props as Props);

  const labelText = getLabel(field.name, props.label);
  const isStatic = Boolean(props.rules?.required);

  const label = (
    <Typography fontSize='0.8rem' variant='body2'>
      {labelText}
    </Typography>
  );
  return (
    <div>
      <FormControlLabel
        {...field}
        onChange={!isStatic && field.onChange}
        control={<CustomSwitch disabled={isStatic} checked={Boolean(field.value)} />}
        label={label}
        disabled={props?.disabled || props?.isDisabled}
      />
      <Typography color='error.main' variant='body2' component='p' className={styles.errorMessage}>
        {error?.message}
      </Typography>
    </div>
  );
};

export const CommonDatePicker = (
  props: DataPickerProps | TravelDataPickerProps | HouseDataPickerProps | AviationDataPickerProps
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
          disableFuture={true}
          minDate={props.minDate}
          maxDate={new Date(props.maxDate)}
          defaultValue={field.value ? new Date(String(field.value)) : null}
          name={field.name}
          onChange={(value: Date) => {
            // field.onChange(format(value, 'MM-dd-yyyy'));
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

export const DatePickerOnlyYear = (
  props: DataPickerProps | AutoDataPickerProps | HouseDataPickerProps | FlatDataPickerProps
) => {
  const {
    field,
    fieldState: { error },
  } = useController(props as Props);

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

export const DatePickerFromCurrentDate = (
  props: DataPickerProps | TravelDataPickerProps | AutoDataPickerProps | AviationDataPickerProps
) => {
  const { field, fieldState } = useController(props as DataPickerProps);
  const { trigger } = useFormContext();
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
          slotProps={{
            textField: {
              error: !!fieldState.error?.message,
            },
          }}
          disablePast={true}
          minDate={new Date(props.minDate)}
          maxDate={new Date(props.maxDate)}
          defaultValue={field.value ? new Date(String(field.value)) : null}
          name={field.name}
          onChange={(value: Date) => {
            field.onChange(value);
            trigger(['policyDate.endDate', 'policyDate.startDate']);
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
          {fieldState.error?.message}
        </Typography>
      </LocalizationProvider>
    </div>
  );
};

export const DatePickerForReturnedDateCarInsurance = (
  props: DataPickerProps | AutoDataPickerProps | AviationDataPickerProps
) => {
  const {
    field,
    fieldState: { error },
  } = useController(props as Props);
  const form = useFormContext();
  const returnedDate = form.watch('dateReturn');
  const returnedDeprature = form.watch('dateDeparture');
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
          disablePast={true}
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
          {returnedDeprature >= returnedDate
            ? 'Дата возвращения не должна быть раньше отправления'
            : error?.message}
        </Typography>
      </LocalizationProvider>
    </div>
  );
};

export const DatePickerForReturnTravel = (props: DataPickerProps | TravelDataPickerProps) => {
  const {
    field,
    fieldState: { error },
  } = useController(props as DataPickerProps);

  const form = useFormContext();
  const endDate = form.watch('travelDate.visitEndDate');
  const startDate = form.watch('travelDate.visitStartDate');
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
          disablePast={true}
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
          {startDate && endDate < startDate
            ? 'Дата окончания поездки не может быть раньше даты начала поездки'
            : error?.message}
        </Typography>
      </LocalizationProvider>
    </div>
  );
};
export const DatePickerWithFuture = (props: DataPickerProps) => {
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

export const DatePickerForEndDateOfInsurance = (props: DataPickerProps) => {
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

export const CommonCheckboxField = (props: Props | AviationProps | FlatProps) => {
  const {
    field,
    fieldState: { error },
  } = useController(props as Props);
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
      <Typography color='error.main' variant='body2' component='p' className={styles.errorMessage}>
        {error?.message}
      </Typography>
    </div>
  );
};

export const SelectFieldWithCheckbox = (props: PropsWithOptions | FlatPropsWithOptions) => {
  const isOptional = props.rules?.required === false;
  const options = props.options;
  const {
    field,
    fieldState: { error, invalid },
  } = useController(props as DataPickerProps);

  const label = getLabel(field.name, props.label);
  return (
    <Box sx={{ minWidth: 120 }}>
      <FormControl fullWidth={true}>
        <InputLabel id='demo-simple-select-label'>{label + (isOptional ? '' : '*')}</InputLabel>
        <Select
          labelId='demo-simple-select-label'
          label={label + (isOptional ? '' : '*')}
          id='demo-simple-select'
          value={field.value ? field.value : []}
          onChange={field.onChange}
          ref={field.ref}
          error={invalid}
          MenuProps={MenuProps}
          name={field.name}
          multiple={true}
        >
          {options.map((option) => {
            return (
              <MenuItem key={option.label} value={option.value}>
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
