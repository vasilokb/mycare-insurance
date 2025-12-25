import { useEffect, useRef } from 'react';
import type { UseFormReturn } from 'react-hook-form';
import type { TSignUpLegalForm, TSignUpForm } from 'types/form.types';

export const useFormMemoize = (
  methods: UseFormReturn<TSignUpForm | TSignUpLegalForm>,
  authType: 'user' | 'legal'
) => {
  const mountRef = useRef(true);

  useEffect(() => {
    if (mountRef.current) {
      return () => {
        mountRef.current = false;
      };
    }

    const key = authType === 'user' ? 'legal' : 'user';
    const { dateOfBirth, ...fields } = methods.getValues();
    const dateToSave =
      dateOfBirth?.toDateString?.() === 'Invalid Date' ? null : dateOfBirth?.toDateString?.();

    const JSONFieldValues = JSON.stringify({
      ...fields,
      dateOfBirth: dateToSave,
    });
    sessionStorage.setItem(key, JSONFieldValues);

    return () => {
      const fieldValues = methods.getValues();
      const JSONFieldValues = JSON.stringify({
        ...fieldValues,
        dateOfBirth: dateToSave,
      });
      sessionStorage.setItem(authType, JSONFieldValues);
    };
  }, [authType, methods]);
};
