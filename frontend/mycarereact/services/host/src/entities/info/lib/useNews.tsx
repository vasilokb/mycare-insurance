import { useEffect } from 'react';

import { useTypedDispatch, useTypedSelector } from '@packages/shared/src/types';
import { useGetNewsQuery, setInfoNews } from '@packages/shared/src/entities/info';

export const useNews = (skip?: boolean) => {
  const { news } = useTypedSelector((s) => s.info);
  const dispatch = useTypedDispatch();

  const { isError, isLoading, data } = useGetNewsQuery(
    // TODO добавить пагинацию
    { page: 0, size: 20 },
    {
      skip: skip ?? (news?.length ?? 0) > 0,
    }
  );
  useEffect(() => {
    // если данные отличаются, синхронизируем их
    if (news?.length !== data?.numberOfElements && data) {
      dispatch(setInfoNews(data.content));
    }
    // TODO при добавлении пагинации надо следить также и за страницей
  }, [data, dispatch, news?.length]);

  return { isError, isLoading, news };
};
