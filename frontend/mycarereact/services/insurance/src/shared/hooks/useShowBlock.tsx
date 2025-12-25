import { useEffect, useRef } from 'react';
import { useFormContext } from 'react-hook-form';

export const useShowBlock = (
  setShowBlock: React.Dispatch<React.SetStateAction<boolean>>,
  watchedValues: string[]
) => {
  const { watch } = useFormContext();
  const firstShow = useRef<boolean>();
  const values = watch(watchedValues);

  const haveValues = values.every((value) => Boolean(value));

  useEffect(() => {
    if (firstShow.current || haveValues) {
      setShowBlock(true);
      firstShow.current = true;
    }
  }, [haveValues, setShowBlock]);
};
