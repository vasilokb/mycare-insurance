import { useGetAutoPolicyByUserIdQuery } from '@packages/shared/src/entities/auto';
import { useEffect } from 'react';
import { useTypedDispatch, useTypedSelector } from 'shared/types';
import { setAutoPolicies } from '../slice';

// этот хук объеденяет наше состояние и API
export const useAutoPolicies = (skip: boolean = false) => {
  const policies = useTypedSelector((s) => s?.auto)?.policies ?? [];
  const dispatch = useTypedDispatch();

  const { isLoading, isError, data } = useGetAutoPolicyByUserIdQuery(
    // TODO получать юзера из стора и брать его id
    'e02ac31a-041e-4047-85ca-22c468a723fc',
    // если мы указали скип, или уже получили данные, то пропускаем запрос
    { skip: skip ?? (policies?.length ?? 0) > 0 }
  );

  useEffect(() => {
    // если данные отличаются, синхронизируем их
    if (policies?.length !== data?.length && data) {
      dispatch(setAutoPolicies(data));
    }
  }, [data, dispatch, policies?.length]);

  // TODO добавить другие методы POST, PATCH, DELETE

  return { policies, isError, isLoading };
};
