import { useEffect } from 'react';
import { useFormContext } from 'react-hook-form';

export const useShowSwitch = (setShowSwitch: React.Dispatch<React.SetStateAction<boolean>>) => {
  const { watch } = useFormContext();

  const values = watch(['firstName', 'lastName', 'gender', 'dateOfBirth']);

  useEffect(() => {
    if (values[0] && values[1] && values[2] && values[3]) {
      setShowSwitch(true);
    }
  }, [setShowSwitch, values]);
};
