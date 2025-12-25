import { Typography } from '@mui/material';
import {
  DatePickerWithFuture,
  DatePickerForEndDateOfInsurance,
} from 'shared/ui/FormFields/FormFields';
import { useFormContext } from 'react-hook-form';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';
import { getDateNDaysAfterDate } from 'shared/utils/Date/dateUtils';
import { FORM_FIELD_LABELS } from 'shared/ui/FormFields/const';

export const InsurancePeriod = () => {
  const { control } = useFormContext();

  return (
    <fieldset>
      <Typography color='text.secondary' fontWeight='bold' mb={3} component='legend' variant='h6'>
        Срок страхования:
      </Typography>
      <InputWrapper
        LeftInput={
          <DatePickerWithFuture
            control={control}
            minDate={getDateNDaysAfterDate(new Date(), 14)}
            label={FORM_FIELD_LABELS.insuranceStartDate}
            name='insuranceStartDate'
            rules={{ required: true }}
          />
        }
        RightInput={
          <DatePickerForEndDateOfInsurance
            control={control}
            label={FORM_FIELD_LABELS.insuranceEndDate}
            name='insuranceEndDate'
          />
        }
      />
    </fieldset>
  );
};
