import { useEffect } from 'react';

import { useTypedDispatch, useTypedSelector } from 'shared/types';
import { useGetDmsPolicyByUserIdQuery } from '../api';
import { setDmsPolicies } from '../slice';

// этот хук объеденяет наше состояние и API
export const useDmsPolicies = (skip: boolean = false) => {
  const policies = useTypedSelector((s) => s?.dms)?.policies ?? [];
  const dispatch = useTypedDispatch();

  const { isLoading, isError, data } = useGetDmsPolicyByUserIdQuery(
    // TODO получать юзера из стора и брать его id
    '19a03b87-811e-464b-ab79-3590d3345fe4',
    // если мы указали скип, или уже получили данные, то пропускаем запрос
    { skip: skip ?? (policies?.length ?? 0) > 0 }
  );

  useEffect(() => {
    // если данные отличаются, синхронизируем их
    if (policies?.length !== data?.length && data) {
      dispatch(setDmsPolicies(data));
    }
  }, [data, dispatch, policies?.length]);

  // TODO добавить другие методы POST, PATCH, DELETE

  return { policies, isError, isLoading };
};
