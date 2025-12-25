import { apiUtils } from '@packages/shared/src/utils';
import { useEffect } from 'react';
import { useTypedDispatch, useTypedSelector } from '@packages/shared/src/types';
import {
  useGetReviewsQuery,
  setInfoReviews,
  useAddReviewMutation,
} from '@packages/shared/src/entities/info';

export const useReviews = (status?: string, skip?: boolean) => {
  const dispatch = useTypedDispatch();

  const { reviews } = useTypedSelector((s) => s.info);
  const [addReview] = useAddReviewMutation();

  const { isError, error, isLoading, data } = useGetReviewsQuery(
    `${status}?${apiUtils.formQuery({ page: 0, size: 15 })}&sort=updateDatetime%2CDESC`,
    {
      skip: skip ?? (reviews?.length ?? 0) > 0,
    }
  );

  useEffect(() => {
    // если данные отличаются, синхронизируем их
    if (reviews?.length !== data?.length && data) {
      dispatch(setInfoReviews(data));
    }
  }, [data, dispatch, reviews?.length]);

  return { isError, error, isLoading, reviews, addReview };
};
