import { autoActions, useGetAutoPoliciesByUserIdQuery } from '@packages/shared/src/entities/auto';
import { useEffect } from 'react';
import { useTypedDispatch, useTypedSelector } from 'shared/types';

// этот хук объеденяет наше состояние и API
export const useAutoPolicy = (skip: boolean = false) => {
  const policies = useTypedSelector((s) => s?.auto)?.policy ?? [];
  const dispatch = useTypedDispatch();

  const { isLoading, isError, data } = useGetAutoPoliciesByUserIdQuery(
    // TODO получать юзера из стора и брать его id
    'e02ac31a-041e-4047-85ca-22c468a723fc',
    // если мы указали скип, или уже получили данные, то пропускаем запрос
    { skip: skip ?? (policies?.length ?? 0) > 0 }
  );

  useEffect(() => {
    // если данные отличаются, синхронизируем их
    if (policies?.length !== data?.length && data) {
      dispatch(autoActions.setAutoPolicy(data));
    }
  }, [data, dispatch, policies?.length]);

  // TODO добавить другие методы POST, PATCH, DELETE

  return { policies: policies ?? [], isError, isLoading };
};
