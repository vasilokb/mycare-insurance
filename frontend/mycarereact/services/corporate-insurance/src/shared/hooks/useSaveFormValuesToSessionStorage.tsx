import { useEffect } from 'react';
import { FieldValues, UseFormGetValues } from 'react-hook-form';

export const useSaveFormValuesToSessionStorage = (
  getValues: UseFormGetValues<FieldValues>,
  storageKey: string
) => {
  useEffect(() => {
    const saveFormValuesToSessionStorage = () => {
      const fieldValues = JSON.stringify(getValues());
      sessionStorage.setItem(storageKey, fieldValues);
    };

    window.addEventListener('unload', saveFormValuesToSessionStorage);
    return () => {
      saveFormValuesToSessionStorage();
      window.removeEventListener('unload', saveFormValuesToSessionStorage);
    };
  }, [getValues, storageKey]);
};
