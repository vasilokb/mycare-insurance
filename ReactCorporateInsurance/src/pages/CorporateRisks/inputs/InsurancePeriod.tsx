import { Typography } from '@mui/material';
import {
  DatePickerWithFuture,
  DatePickerForEndDateOfInsurance,
} from 'shared/ui/FormFields/FormFields';
import { useFormContext } from 'react-hook-form';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';
import { getDateNDaysAfterDate } from 'shared/utils/Date/dateUtils';
import { FORM_FIELD_LABELS } from 'shared/ui/FormFields/const';
import { useEffect } from 'react';

export const InsurancePeriod = ({
  minDateStart,
  minDateEnd,
}: {
  minDateStart?: Date;
  minDateEnd?: Date;
}) => {
  const { control, watch, getFieldState, trigger } = useFormContext();

  const [insuranceStartDate, insuranceEndDate] = [
    watch('insurancePeriod.insuranceStartDate'),
    watch('insurancePeriod.insuranceEndDate'),
  ];
  useEffect(() => {
    if (
      getFieldState('insurancePeriod.insuranceStartDate').isDirty &&
      getFieldState('insurancePeriod.insuranceEndDate').isDirty
    ) {
      trigger(['insurancePeriod.insuranceStartDate', 'insurancePeriod.insuranceEndDate']);
    }
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [insuranceStartDate, insuranceEndDate]);
  return (
    <fieldset>
      <Typography color="text.secondary" fontWeight="bold" mb={3} component="legend" variant="h6">
        Срок страхования:
      </Typography>
      <InputWrapper
        LeftInput={
          <DatePickerWithFuture
            control={control}
            minDateStart={minDateStart ? minDateStart : getDateNDaysAfterDate(new Date(), 14)}
            label={FORM_FIELD_LABELS.insuranceStartDate}
            name="insurancePeriod.insuranceStartDate"
            rules={{ required: true }}
          />
        }
        RightInput={
          <DatePickerForEndDateOfInsurance
            minDate={minDateEnd}
            control={control}
            label={FORM_FIELD_LABELS.insuranceEndDate}
            name="insurancePeriod.insuranceEndDate"
          />
        }
      />
    </fieldset>
  );
};
