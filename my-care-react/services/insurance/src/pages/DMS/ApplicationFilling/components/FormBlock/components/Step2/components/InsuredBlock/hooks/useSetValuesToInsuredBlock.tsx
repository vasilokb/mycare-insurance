import { useEffect } from 'react';
import { useFormContext } from 'react-hook-form';

// const setValueOptions = {
//   shouldTouch: true,
//   shouldDirty: true,
//   // shouldValidate: true,
// };

export const useSetValuesToInsuredBlock = (isPolicyHolderInsurer: boolean): void => {
  const { getValues, setValue } = useFormContext();

  useEffect(() => {
    if (!isPolicyHolderInsurer) {
      // setValue('firstNameOfInsured', '', setValueOptions);
      // setValue('lastNameOfInsured', '', setValueOptions);
      // setValue('genderOfInsured', undefined, setValueOptions);
      // setValue('middleNameOfInsured', '', setValueOptions);
    } else {
      const values = getValues(['firstName', 'lastName', 'gender', 'middleName', 'dateOfBirth']);
      setValue('firstNameOfInsured', values[0], { shouldValidate: true, shouldTouch: true });
      setValue('lastNameOfInsured', values[1]), { shouldValidate: true, shouldTouch: true };
      setValue('genderOfInsured', values[2], { shouldValidate: true, shouldTouch: true });
      setValue('middleNameOfInsured', values[3], { shouldValidate: true, shouldTouch: true });
      setValue('dateOfBirthOfInsured', values[4], { shouldValidate: true, shouldTouch: true });
    }
  }, [getValues, isPolicyHolderInsurer, setValue]);
};
