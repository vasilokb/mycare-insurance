import { FC, memo } from 'react';
import { FormControl, Typography } from '@mui/material';
import { LocalizationProvider, DatePicker } from '@mui/x-date-pickers';
import { AdapterDateFns } from '@mui/x-date-pickers/AdapterDateFnsV3';
import { ruRU } from '@mui/x-date-pickers/locales';
import { ru } from 'date-fns/locale/ru';
import { useController } from 'react-hook-form';

import { IFormFieldProps } from 'types/form.types';
import { FORM_FIELD_LABELS } from 'lib/utils';

import s from './CommonDatePicker.module.scss';

const CommonDatePicker: FC<IFormFieldProps> = ({ bg = 'default', ...props }) => {
  const isOptional = props.rules?.required === false;
  const {
    field,
    fieldState: { error },
  } = useController(props);
  const label = FORM_FIELD_LABELS[field.name];

  return (
    <FormControl className={s.datepicker}>
      <LocalizationProvider
        dateAdapter={AdapterDateFns}
        adapterLocale={ru}
        localeText={ruRU.components.MuiLocalizationProvider.defaultProps.localeText}
      >
        <DatePicker
          // TODO тут прокидывать значение через parseDate(field.value)
          name={field.name}
          value={field.value}
          onChange={field.onChange}
          disabled={field.disabled}
          ref={field.ref}
          label={label + (isOptional ? '' : '*')}
          disableFuture
          sx={
            error
              ? {
                  '&  fieldSet, label': {
                    borderColor: 'var(--error-color) !important',
                    color: 'var(--error-color) !important',
                    borderRadius: '8px',
                  },
                }
              : { backgroundColor: `background.${bg}`, borderRadius: '8px' }
          }
        />
        <Typography variant="caption" color="error.main" marginLeft="14px" marginTop="3px">
          {error?.message}
        </Typography>
      </LocalizationProvider>
    </FormControl>
  );
};

export default memo(CommonDatePicker);
