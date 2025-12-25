import { useEffect } from 'react';

import { useTypedDispatch, useTypedSelector } from '@packages/shared/src/types';
import { useGetCitiesQuery, setInfoCities } from '@packages/shared/src/entities/info';

export const useCities = (skip?: boolean) => {
  const { cities } = useTypedSelector((s) => s.info);
  const dispatch = useTypedDispatch();

  const { isError, isLoading, data } = useGetCitiesQuery(undefined, {
    skip: skip ?? (cities?.length ?? 0) > 0,
  });

  useEffect(() => {
    // если данные отличаются, синхронизируем их
    if (cities?.length !== data?.length && data) {
      dispatch(setInfoCities(data));
    }
  }, [data, dispatch, cities?.length]);

  return { isError, isLoading, cities };
};
