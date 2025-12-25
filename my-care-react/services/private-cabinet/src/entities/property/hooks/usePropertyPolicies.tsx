import { useEffect } from 'react';

import { useTypedDispatch, useTypedSelector } from 'shared/types';
import { useGetPropertyPolicyByUserIdQuery } from '../api';
import { setPropertyPolicies } from '../slice';

// этот хук объеденяет наше состояние и API
export const usePropertyPolicies = (skip: boolean = false) => {
  const policies = useTypedSelector((s) => s?.property)?.policies ?? [];
  const dispatch = useTypedDispatch();

  const { isLoading, isError, data } = useGetPropertyPolicyByUserIdQuery(
    // TODO получать юзера из стора и брать его id
    '3fa85f64-5717-4562-b3fc-2c963f66afa6',
    // если мы указали скип, или уже получили данные, то пропускаем запрос
    { skip: skip ?? (policies?.length ?? 0) > 0 }
  );

  useEffect(() => {
    // если данные отличаются, синхронизируем их
    if (policies?.length !== data?.length && data) {
      dispatch(setPropertyPolicies(data));
    }
  }, [data, dispatch, policies?.length]);

  // TODO добавить другие методы POST, PATCH, DELETE

  return { policies, isError, isLoading };
};
