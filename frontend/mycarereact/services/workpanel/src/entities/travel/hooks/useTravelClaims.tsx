import { useEffect } from 'react';

import { useGetTravelClaimsByUserIdQuery } from '@packages/shared/src/entities/travel/api';
import { useTypedDispatch, useTypedSelector } from 'shared/types';
import { setTravelClaims } from '../slice';

// этот хук объеденяет наше состояние и API
export const useTravelClaims = (skip: boolean = false) => {
  const claims = useTypedSelector((s) => s.travel)?.claims ?? [];
  const dispatch = useTypedDispatch();

  const { isLoading, isError, data } = useGetTravelClaimsByUserIdQuery(
    // TODO получать юзера из стора и брать его id
    '10111681-d18f-4830-ac25-c1f3460d6311',
    // если мы указали скип, или уже получили данные, то пропускаем запрос
    { skip: skip ?? (claims?.length ?? 0) > 0 }
  );

  useEffect(() => {
    // если данные отличаются, синхронизируем их
    if (claims?.length !== data?.length && data) {
      dispatch(setTravelClaims(data));
    }
  }, [claims?.length, data, dispatch]);

  // TODO добавить другие методы POST, PATCH, DELETE

  return { claims: claims ?? [], isError, isLoading };
};
