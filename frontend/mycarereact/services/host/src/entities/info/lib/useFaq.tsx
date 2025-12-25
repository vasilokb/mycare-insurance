import { useEffect } from 'react';

import { useTypedDispatch, useTypedSelector } from '@packages/shared/src/types';
import { useGetFaqsQuery, setInfoFaqs } from '@packages/shared/src/entities/info';

export const useFaq = (skip?: boolean) => {
  const { faqs } = useTypedSelector((s) => s.info);
  const dispatch = useTypedDispatch();

  const { isError, isLoading, data } = useGetFaqsQuery(undefined, {
    skip: skip ?? (faqs?.length ?? 0) > 0,
  });

  useEffect(() => {
    // если данные отличаются, синхронизируем их
    if (faqs?.length !== data?.length && data) {
      dispatch(setInfoFaqs(data));
    }
  }, [data, dispatch, faqs?.length]);

  return { isError, isLoading, faqs };
};
