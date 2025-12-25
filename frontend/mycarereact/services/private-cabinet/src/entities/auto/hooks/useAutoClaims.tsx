import { useEffect, useMemo } from 'react';

import { useGetAutoClaimsByIdQuery } from '@packages/shared/src/entities/auto';
import { useTypedDispatch, useTypedSelector } from 'shared/types';
import { setAutoClaims } from '../slice';

// этот хук объеденяет наше состояние и API
export const useAutoClaims = (skip: boolean = false) => {
  const dispatch = useTypedDispatch();
  const claims = useTypedSelector((s) => s?.property?.claims ?? []);

  const { isLoading, isError, data } = useGetAutoClaimsByIdQuery(
    // TODO получать юзера из стора и брать его id
    'e02ac31a-041e-4047-85ca-22c468a723fc',
    // если мы указали скип, или уже получили данные, то пропускаем запрос
    { skip: skip ?? (claims?.length ?? 0) > 0 }
  );

  const areClaimsEqual = useMemo(() => {
    if (claims.length !== data?.length) return false;
    // eslint-disable-next-line @typescript-eslint/no-explicit-any
    return claims.every((claim: any, index) => claim.id === data[index]?.autoInsuranceId);
  }, [claims, data]);

  useEffect(() => {
    if (data && !areClaimsEqual) {
      const approvedClaims = data.filter((item) => item.insuranceStatus === 'APPROVED');
      dispatch(setAutoClaims(approvedClaims));
    }
  }, [data, dispatch, areClaimsEqual]);

  // TODO добавить другие методы POST, PATCH, DELETE

  return { claims, isError, isLoading };
};
