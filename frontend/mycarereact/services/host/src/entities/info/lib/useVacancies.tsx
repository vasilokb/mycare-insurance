import { useEffect } from 'react';

import { useTypedDispatch, useTypedSelector } from '@packages/shared/src/types';
import { useGetVacanciesQuery, setInfoVacancies } from '@packages/shared/src/entities/info';

export const useVacancies = (skip?: boolean) => {
  const { vacancies } = useTypedSelector((s) => s.info);
  const dispatch = useTypedDispatch();

  const { isError, isLoading, error, data } = useGetVacanciesQuery(undefined, {
    skip: skip ?? (vacancies?.length ?? 0) > 0,
  });

  useEffect(() => {
    // если данные отличаются, синхронизируем их
    if (vacancies?.length !== data?.length && data) {
      dispatch(setInfoVacancies(data));
    }
  }, [data, dispatch, vacancies?.length]);

  return { isError, error, isLoading, vacancies };
};
