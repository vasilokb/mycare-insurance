import {
  Button,
  Checkbox,
  CircularProgress,
  FormControlLabel,
  TextField,
  Typography,
  FormControl,
  InputLabel,
  Select,
  MenuItem,
  Container,
  ButtonBase,
} from '@mui/material';

import { DatePicker, LocalizationProvider } from '@mui/x-date-pickers';
import { FORM_FIELD_LABELS } from 'consts';
import {
  Controller,
  type UseControllerProps,
  UseFieldArrayRemove,
  useController,
  useFormContext,
  FieldValues,
} from 'react-hook-form';
import InputMask from 'react-input-mask';
import { AdapterDateFns } from '@mui/x-date-pickers/AdapterDateFnsV3';
import { ruRU } from '@mui/x-date-pickers/locales';
import { ru } from 'date-fns/locale/ru';
import { parseDate } from 'utils/dateUtils';
import s from './styles/UI.module.css';
import { SyntheticEvent } from 'react';
import DeleteIcon from '@mui/icons-material/Delete';
import { TypePhone } from 'validation/commonFormSchemas';

interface Props<T extends FieldValues = FieldValues> extends UseControllerProps<T> {}

export const CommonTextField = <T extends FieldValues = FieldValues>({
  disabled,
  ...rest
}: Props<T>) => {
  const isOptional = rest.rules?.required === false;
  const {
    field,
    fieldState: { error, invalid },
  } = useController<T>(rest);
  const formContext = useFormContext();

  if (isOptional && field.value === '' && formContext && invalid) {
    formContext.clearErrors(field.name);
  }
  const label = FORM_FIELD_LABELS[field.name];

  return (
    <TextField
      error={invalid}
      helperText={error?.message}
      {...field}
      disabled={disabled}
      label={label + (isOptional ? '' : '*')}
      variant="outlined"
    />
  );
};

export const PhoneNumberField = <T extends FieldValues = FieldValues>(props: Props<T>) => {
  const isOptional = props.rules?.required === false;
  const {
    field,
    fieldState: { error, invalid },
  } = useController(props);

  return (
    <InputMask
      {...field}
      disabled={props.disabled}
      value={field.value as string}
      mask="+7(999)999-99-99"
    >
      <TextField
        error={invalid}
        helperText={error?.message}
        type="text"
        label={`Телефон${isOptional ? '' : '*'}`}
        variant="outlined"
      />
    </InputMask>
  );
};

export const CommonDatePicker = <T extends FieldValues = FieldValues>(props: Props<T>) => {
  const {
    field,
    fieldState: { error },
  } = useController(props);
  const label = FORM_FIELD_LABELS[field.name];
  const onChange = (value: Date | null) => {
    if (!value) {
      return;
    }
    field.onChange(value.toLocaleDateString?.());
  };

  return (
    <div className={s.datepicker}>
      <LocalizationProvider
        dateAdapter={AdapterDateFns}
        adapterLocale={ru}
        localeText={ruRU.components.MuiLocalizationProvider.defaultProps.localeText}
      >
        <DatePicker
          name={field.name}
          onChange={onChange}
          value={field.value && parseDate(field.value)}
          disabled={props.disabled}
          ref={field.ref}
          label={label}
          disableFuture={field.name === 'issuedDate'}
        />
        <Typography variant="caption" color="error.main">
          {error?.message}
        </Typography>
      </LocalizationProvider>
    </div>
  );
};

type SubmitProps = {
  disabled: boolean;
  isLoading: boolean;
  children: string;
  onClick?: (e: SyntheticEvent) => void;
};

export const SubmitButton = ({ disabled, onClick, isLoading, children }: SubmitProps) => (
  <Button
    className={s.submit}
    type="submit"
    variant="contained"
    disabled={disabled}
    onClick={onClick}
  >
    {isLoading ? <CircularProgress size={25} /> : children}
  </Button>
);

export const CommonCheckboxField = <T extends FieldValues = FieldValues>(props: Props<T>) => {
  const {
    field,
    fieldState: { error },
  } = useController(props);

  const label = FORM_FIELD_LABELS[field.name];

  return (
    <div>
      <FormControlLabel
        {...field}
        className={s.checkbox}
        control={<Checkbox value="agreement" />}
        label={label}
      />
      <Typography variant="body1" className={s.error}>
        {error?.message}
      </Typography>
    </div>
  );
};

export const PhoneProfileInput = ({
  disabled,
  handleDelete,
  index,
}: {
  disabled: boolean;
  handleDelete: UseFieldArrayRemove;
  index: number;
}) => {
  const form = useFormContext();
  return (
    <Container
      disableGutters={true}
      sx={{ display: 'flex', justifyContent: 'space-between', mb: 1 }}
    >
      <FormControl variant="outlined" sx={{ width: 150, mr: 2 }} disabled={disabled}>
        <InputLabel id="phone-profile-label">Тип</InputLabel>
        <Controller
          render={({ field }) => (
            <Select
              label="Тип"
              value={field.value}
              onChange={field.onChange}
              onBlur={field.onBlur}
              disabled={field.disabled}
              inputRef={field.ref}
              name={field.name}
            >
              {Object.entries(TypePhone).map(([key, value]) => (
                <MenuItem key={key} value={key}>
                  {value}
                </MenuItem>
              ))}
            </Select>
          )}
          name={`phones.${index}.type`}
          control={form.control}
        />
      </FormControl>
      <FormControl sx={{ flexGrow: 1 }}>
        <Controller
          render={({ field }) => (
            <InputMask mask="+7(999)999-99-99" {...field} disabled={disabled}>
              <TextField id="phone-profile-input" label="Телефон" variant="outlined" />
            </InputMask>
          )}
          name={`phones.${index}.phone`}
          control={form.control}
        />
      </FormControl>
      <ButtonBase sx={{ ml: 2 }} onClick={() => handleDelete(index)} disabled={disabled}>
        <DeleteIcon />
      </ButtonBase>
    </Container>
  );
};
