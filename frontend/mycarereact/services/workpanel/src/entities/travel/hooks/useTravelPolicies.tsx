import { useEffect } from 'react';

import { travelActions } from '@packages/shared/src/entities/travel';
import { useGetTravelPoliciesByUserIdQuery } from '@packages/shared/src/entities/travel/api';
import { useTypedDispatch, useTypedSelector } from 'shared/types';

// этот хук объеденяет наше состояние и API
export const useTravelPolicies = (skip: boolean = false) => {
  const policies = useTypedSelector((s) => s.travel)?.policies ?? [];
  const dispatch = useTypedDispatch();

  const { isLoading, isError, data } = useGetTravelPoliciesByUserIdQuery(
    // TODO получать юзера из стора и брать его id
    '3fa85f64-5717-4562-b3fc-2c963f66afa6',
    // если мы указали скип, или уже получили данные, то пропускаем запрос
    { skip: skip ?? (policies?.length ?? 0) > 0 }
  );

  useEffect(() => {
    // если данные отличаются, синхронизируем их
    if (policies?.length !== data?.length && data) {
      dispatch(travelActions.setTravelPolicies(data));
    }
  }, [policies?.length, data, dispatch]);

  // TODO добавить другие методы POST, PATCH, DELETE

  return { policies: policies ?? [], isError, isLoading };
};
