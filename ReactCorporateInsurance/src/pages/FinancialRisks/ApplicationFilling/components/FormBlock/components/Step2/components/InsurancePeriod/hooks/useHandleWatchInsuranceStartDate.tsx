import { useEffect } from 'react';
import { FieldValues, UseFormSetValue } from 'react-hook-form';
import { getDateNDaysAfterDate, getDateNYearsAfterDate } from 'shared/utils/Date/dateUtils';

type Props = {
  setValue: UseFormSetValue<FieldValues>;
  watchInsuranceStartDate: Date;
};

export const useHandleWatchInsuranceStartDate = ({ setValue, watchInsuranceStartDate }: Props) => {
  useEffect(() => {
    if (watchInsuranceStartDate && new Date(watchInsuranceStartDate).getDate()) {
      setValue('insuranceEndDate', getDateNYearsAfterDate(watchInsuranceStartDate, 1), {
        shouldValidate: true,
        shouldDirty: true,
        shouldTouch: true,
      });
    } else {
      setValue('insuranceStartDate', getDateNDaysAfterDate(new Date(), 14), {
        shouldValidate: true,
        shouldDirty: true,
        shouldTouch: true,
      });
    }
  }, [setValue, watchInsuranceStartDate]);
};
