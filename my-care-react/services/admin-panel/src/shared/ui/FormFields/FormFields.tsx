import {
  Box,
  Button,
  Checkbox,
  CircularProgress,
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
import { ChangeEvent, SyntheticEvent, useRef } from 'react';
import { UseControllerProps, useController, useFormContext } from 'react-hook-form';
import InputMask from 'react-input-mask';
// import ru from 'date-fns/locale/ru';
import { ru } from 'date-fns/locale/ru';
import styles from './FormFields.module.scss';
import { CustomSwitch } from './CustomUI/CustomSwitch';
import { getLabel } from './utils';
import { OfficesForm } from 'pages/Offices/types/TypesOffices';

type Props = UseControllerProps<OfficesForm> & {
  label?: string;
  multiline?: boolean;
  rows?: number;
};
type DataPickerProps = UseControllerProps<OfficesForm> & {
  minDate?: Date;
  label?: string;
  isDisabled?: boolean;
};
type PropsWithOptions = Props & { options: { label: string; value: string }[] };

export const CommonTextField = (props: Props) => {
  const isOptional = props.rules?.required === false;
  const {
    field,
    fieldState: { error, invalid },
  } = useController(props);

  const label = getLabel(field.name, props.label);
  return (
    <TextField
      error={invalid}
      sx={{ width: '100%' }}
      helperText={error?.message}
      multiline={props.multiline}
      rows={props.rows}
      {...field}
      value={field.value ? field.value : ''}
      label={label + (isOptional ? '' : '*')}
      variant="outlined"
    />
  );
};
export const CommonTimeField = (props: Props) => {
  const {
    field,
    fieldState: { invalid },
  } = useController(props);

  return (
    <TextField
      type="time"
      margin="normal"
      InputProps={{
        style: { padding: '7px', width: '100%' },
      }}
      inputProps={{
        style: { padding: '0px', textAlign: 'center' },
      }}
      error={invalid}
      sx={{ width: '100%' }}
      // helperText={error?.message}
      multiline={props.multiline}
      rows={props.rows}
      {...field}
      value={field.value ? field.value : ''}
      variant="outlined"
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

export const CommonNumberField = (props: Props) => {
  const isOptional = props.rules?.required === false;
  const {
    field,
    fieldState: { error, invalid },
  } = useController(props);

  const label = getLabel(field.name, props.label);
  return (
    <TextField
      error={invalid}
      type="number"
      helperText={error?.message}
      {...field}
      value={field.value ? field.value : ''}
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

export const CommonSelectField = (props: PropsWithOptions) => {
  const isOptional = props.rules?.required === false;
  const options = props.options;
  const {
    field,
    fieldState: { error, invalid },
  } = useController(props);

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

export const CommonRadioGroup = (props: PropsWithOptions) => {
  const { field } = useController(props);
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
          defaultValue={options[options.length - 1].value}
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
          minDate={props.minDate}
          value={field.value ? new Date(String(field.value)) : null}
          name={field.name}
          onChange={(value: Date) => {
            field.onChange(value);
          }}
          disabled={props.isDisabled}
          ref={field.ref}
          label={label + (isOptional ? '' : '*')}
          disableFuture={false}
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

type SubmitProps = {
  isLoading: boolean;
  className: string;
  children: string;
  onClick?: (e: SyntheticEvent) => void;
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

export const SubmitButton = ({ isLoading, className, onClick, children }: SubmitProps) => (
  <Button
    className={className ? className : ''}
    type="submit"
    variant="contained"
    disabled={isLoading}
    onClick={onClick}
  >
    {isLoading ? <CircularProgress size={25} /> : children}
  </Button>
);

export const CommonApplicationBlock = (props: Props) => {
  const form = useFormContext();
  const fileInput = useRef(null);

  const onChange = (e: ChangeEvent<HTMLInputElement>) => {
    if (e.target.files && e.target.files.length > 0) {
      form.setValue(props.name, e.target.files);
    }
  };
  return (
    <fieldset>
      <Typography mb={3}>
        <Box
          component="input"
          type="file"
          accept=".pdf,image/png,image/jpeg"
          name={props.name}
          ref={(e) => {
            form.register(props.name);
            fileInput.current = e;
          }}
          onChange={onChange}
          multiple={true}
          style={{ display: 'none' }}
        />
        <Typography mb={1}>
          <Button variant="contained" onClick={() => fileInput.current.click()}>
            Выбрать файл
          </Button>
        </Typography>
        {form.watch(props.name) &&
          [...form.getValues(props.name)].map((el) => (
            <Typography key={el.name} variant="body2" mb={1} component="p">
              {el.name}
            </Typography>
          ))}
        <Typography color="error.main" mb={1} variant="body2" component="p">
          {form.watch(props.name) ? null : form.getFieldState(props.name).error?.message}
        </Typography>
      </Typography>
    </fieldset>
  );
};
