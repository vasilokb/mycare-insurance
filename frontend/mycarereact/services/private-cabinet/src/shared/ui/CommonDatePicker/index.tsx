import { FC, memo } from 'react';
import { FormControl, Typography } from '@mui/material';
import { LocalizationProvider, DatePicker, DatePickerProps } from '@mui/x-date-pickers';
import { AdapterDateFns } from '@mui/x-date-pickers/AdapterDateFnsV3';
import { ruRU } from '@mui/x-date-pickers/locales';
import { ru } from 'date-fns/locale/ru';
import { useController, UseControllerProps } from 'react-hook-form';

import { FORM_FIELD_LABELS, TFormFieldLabel } from 'shared/utils/consts';

import s from './CommonDatePicker.module.scss';

interface IProps {
  controller: UseControllerProps;
  picker?: DatePickerProps<Date>;
  minDate?: Date;
}

const CommonDatePicker: FC<IProps> = (props) => {
  const isOptional = props?.controller.rules?.required === false;
  const {
    field,
    fieldState: { error },
  } = useController(props?.controller);
  const label = FORM_FIELD_LABELS[field.name as TFormFieldLabel];

  return (
    <FormControl className={s.datepicker}>
      <LocalizationProvider
        dateAdapter={AdapterDateFns}
        adapterLocale={ru}
        localeText={ruRU.components.MuiLocalizationProvider.defaultProps.localeText}
      >
        <DatePicker
          name={field.name}
          value={field.value}
          onChange={field.onChange}
          disabled={field.disabled}
          ref={field.ref}
          label={label + (isOptional ? '' : '*')}
          shouldDisableDate={(date) => (props.minDate ? date < props.minDate : false)}
          sx={
            error
              ? {
                  '&  fieldSet, label': {
                    borderColor: 'var(--error-color) !important',
                    color: 'var(--error-color) !important',
                    borderRadius: '8px',
                  },
                }
              : { borderRadius: '8px' }
          }
          {...props?.picker}
        />
        <Typography variant='caption' color='error.main' marginLeft='14px' marginTop='3px'>
          {error?.message}
        </Typography>
      </LocalizationProvider>
    </FormControl>
  );
};

export default memo(CommonDatePicker);
