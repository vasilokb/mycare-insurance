import { useEffect, useCallback, useMemo } from 'react';
import { useTypedDispatch } from '@packages/shared/src/types';
import {
  useGetNewsLocalQuery,
  useDeleteNewsMutation,
  useAddNewsMutation,
  usePublishNewsMutation,
  useUpdateNewsMutation,
  setInfoNews,
  setInfoDrafts,
  INews,
} from '@packages/shared/src/entities/info';

export const useNews = () => {
  const dispatch = useTypedDispatch();

  const {
    data: allItemsData,
    isError: isItemsError,
    isLoading: isItemsLoading,
    refetch: refetchAllItems,
  } = useGetNewsLocalQuery();

  const news = useMemo(() => {
    return allItemsData?.filter((item) => item.status === 'PUBLISHED') || [];
  }, [allItemsData]);

  const drafts = useMemo(() => {
    return allItemsData?.filter((item) => item.status === 'DRAFTED') || [];
  }, [allItemsData]);

  const [deleteNews] = useDeleteNewsMutation();
  const [addDraft] = useAddNewsMutation();
  const [publishDraft] = usePublishNewsMutation();
  const [updateItem] = useUpdateNewsMutation();

  const handleDeleteItem = useCallback(
    async (id: string) => {
      try {
        await deleteNews(id).unwrap();
        refetchAllItems();
      } catch (error) {
        console.error(error);
        throw error;
      }
    },
    [deleteNews, refetchAllItems]
  );

  const handleAddDraft = useCallback(
    async (draft: Partial<INews>) => {
      try {
        await addDraft(draft).unwrap();
        refetchAllItems();
      } catch (error) {
        console.error(error);
        throw error;
      }
    },
    [addDraft, refetchAllItems]
  );

  const handlePublishDraft = useCallback(
    async (id: string) => {
      try {
        await publishDraft(id).unwrap();
        refetchAllItems();
      } catch (error) {
        console.error(error);
        throw error;
      }
    },
    [publishDraft, refetchAllItems]
  );

  const handleUpdateItem = useCallback(
    async (id: string, data: Partial<INews>) => {
      try {
        await updateItem({ id, data }).unwrap();
        refetchAllItems();
      } catch (error) {
        console.error('Ошибка при обновлении элемента:', error);
        throw error;
      }
    },
    [updateItem, refetchAllItems]
  );

  useEffect(() => {
    if (allItemsData) {
      dispatch(setInfoNews(news));
      dispatch(setInfoDrafts(drafts));
    }
  }, [allItemsData, news, drafts, dispatch]);

  return {
    news,
    drafts,

    isNewsError: isItemsError,
    isNewsLoading: isItemsLoading,
    isDraftsError: isItemsError,
    isDraftsLoading: isItemsLoading,

    deleteNews: handleDeleteItem,
    updateNews: handleUpdateItem,
    refetchNews: refetchAllItems,
    addDraft: handleAddDraft,
    publishDraft: handlePublishDraft,
    updateDraft: handleUpdateItem,
    refetchDrafts: refetchAllItems,
  };
};
