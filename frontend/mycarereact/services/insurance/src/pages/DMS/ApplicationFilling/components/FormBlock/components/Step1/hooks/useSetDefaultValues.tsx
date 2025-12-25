import { useEffect } from 'react';
import { FieldValues, UseFormGetValues, UseFormSetValue } from 'react-hook-form';

type Props = {
  setValue: UseFormSetValue<FieldValues>;
  getValues: UseFormGetValues<FieldValues>;
};

export const useSetDefaultValues = ({ setValue, getValues }: Props) => {
  useEffect(() => {
    setValue('polyclinicServices', true);
    setValue('callingDoctorAtHome', true);
    if (!getValues('paymentFrequency')) {
      setValue('paymentFrequency', '12');
    }
  }, [getValues, setValue]);
};
