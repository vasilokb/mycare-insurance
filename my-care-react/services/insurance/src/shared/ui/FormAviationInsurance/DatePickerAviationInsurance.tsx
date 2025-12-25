import { Typography } from '@mui/material';
import { LocalizationProvider, DatePicker } from '@mui/x-date-pickers';
import { AdapterDateFns } from '@mui/x-date-pickers/AdapterDateFnsV3';
import { ruRU } from '@mui/x-date-pickers/locales';
import { ru } from 'date-fns/locale/ru';
import { useController, useFormContext } from 'react-hook-form';
import {
  AutoDataPickerProps,
  AviationDataPickerProps,
  DataPickerProps,
  Props,
} from '../FormFields/FormFields';
import styles from '../FormFields/FormFields.module.scss';
import { getLabel } from '../FormFields/utils';

export const DatePickerAviationInsurance = (
  props: DataPickerProps | AutoDataPickerProps | AviationDataPickerProps
) => {
  const {
    field,
    fieldState: { error },
  } = useController(props as Props);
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
              error: !!error?.message,
            },
          }}
          disablePast={true}
          minDate={props.minDate}
          maxDate={props.maxDate}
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
