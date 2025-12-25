import { useEffect } from 'react';

import { useTypedDispatch, useTypedSelector } from 'shared/types';
import { useGetPropertyClaimsByUserIdQuery } from '../api';
import { setPropertyClaims } from '../slice';

// этот хук объеденяет наше состояние и API
export const usePropertyClaims = (skip: boolean = false) => {
  const claims = useTypedSelector((s) => s?.property)?.claims ?? [];
  const dispatch = useTypedDispatch();

  const { isLoading, isError, data } = useGetPropertyClaimsByUserIdQuery(
    // TODO получать юзера из стора и брать его id
    '3fa85f64-5717-4562-b3fc-2c963f66afa6',
    // если мы указали скип, или уже получили данные, то пропускаем запрос
    { skip: skip ?? (claims?.length ?? 0) > 0 }
  );

  useEffect(() => {
    // если данные отличаются, синхронизируем их
    if (claims?.length !== data?.length && data) {
      const approvedClaims = data.filter((item) => item.insuranceStatus === 'APPROVED');
      dispatch(setPropertyClaims(approvedClaims));
    }
  }, [data, dispatch, claims?.length]);

  // TODO добавить другие методы POST, PATCH, DELETE

  return { claims, isError, isLoading };
};
