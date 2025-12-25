import { useEffect } from 'react';

import { useTypedDispatch, useTypedSelector } from '@packages/shared/src/types';
import { useGetOfficesQuery, setInfoOffices } from '@packages/shared/src/entities/info';

export const useOffices = (skip?: boolean) => {
  const { offices } = useTypedSelector((s) => s.info);
  const dispatch = useTypedDispatch();

  const { isError, isLoading, data } = useGetOfficesQuery(undefined, {
    skip: skip ?? (offices?.length ?? 0) > 0,
  });

  useEffect(() => {
    // если данные отличаются, синхронизируем их
    if (offices?.length !== data?.length && data) {
      dispatch(setInfoOffices(data));
    }
  }, [data, dispatch, offices?.length]);

  return { isError, isLoading, offices };
};
