import { Button, Typography } from '@mui/material';
import { NewCard } from '../components/Card/NewCard';
import { StyledNewsContainer } from '../styledComponents/StyledNewsContainer';
import { useState, useMemo, useCallback } from 'react';
import { ArrSort } from '../utilits/Help';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';
import { CommonDatePicker } from 'shared/ui/FormFields/FormFields';
import { useFormContext, FormProvider } from 'react-hook-form';
import { INews } from '@packages/shared/src/entities/info';
import { usePagination } from 'shared/hooks/usePagination';
import { PaginationController } from 'shared/ui/PaginationController/PaginationController';
import { AddDrafts } from '../components/Drafts/AddDrafts';
import { useNewsForm } from 'shared/hooks/useNewsForm';
import { Modal } from './Modal/Modal';

interface Props {
  data: INews[];
  type: 'news' | 'draft';
  isLoading: boolean;
  isError: boolean;
  onDelete: (id: string) => void;
  onEdit: (item: INews) => void;
  newsPerPage?: number;
}

export const BlockNew = ({ data, isLoading, isError, newsPerPage = 10, type, ...props }: Props) => {
  const [showAddDraftsModal, setShowAddDraftsModal] = useState(false);
  const [editingItem, setEditingItem] = useState<INews | null>(null);
  const [toggle, setToggle] = useState(true);
  const [showSort, setShowSort] = useState(true);
  const { control, trigger, setValue } = useFormContext();
  const formMethods = useNewsForm(editingItem);

  const {
    currentPage,
    visibleCount,
    nextPageStartIndex,
    canLoadMore,
    handlePageChange,
    handleLoadMore,
    setVisibleCount,
  } = usePagination({
    totalItems: data.length,
    itemsPerPage: newsPerPage,
  });

  const handleCloseModal = () => {
    setShowAddDraftsModal(false);
    setEditingItem(null);
  };

  const dataOfCurrentPage = useMemo(() => {
    return data.slice(nextPageStartIndex, nextPageStartIndex + visibleCount);
  }, [data, nextPageStartIndex, visibleCount]);

  const renderedData = useMemo(() => {
    return showSort ? dataOfCurrentPage : ArrSort(dataOfCurrentPage, toggle);
  }, [showSort, dataOfCurrentPage, toggle]);

  const removeSort = useCallback(() => {
    setShowSort(true);
    setValue('dataStart', null);
    setValue('dataEnd', null);
    setVisibleCount(newsPerPage);
  }, [setValue, setVisibleCount, newsPerPage]);

  const sortData = useCallback(async () => {
    const isValidated = await trigger(['dataStart', 'dataEnd']);
    if (isValidated) {
      setToggle(!toggle);
      setShowSort(false);
      handlePageChange(1);
      setVisibleCount(newsPerPage);
    }
  }, [trigger, toggle, handlePageChange, setVisibleCount, newsPerPage]);

  if (isError) return <Typography>Ошибка загрузки данных</Typography>;

  return (
    <div>
      <InputWrapper
        LeftInput={<CommonDatePicker name='dataStart' control={control} label='start' />}
        RightInput={<CommonDatePicker name='dataEnd' control={control} label='end' />}
      />
      <Button onClick={sortData} sx={{ margin: '10px' }}>
        Сортировать
      </Button>
      <Button onClick={removeSort} sx={{ margin: '10px' }}>
        Сбросить сортировку
      </Button>

      <StyledNewsContainer>
        {isLoading ? (
          <Typography>Загрузка ...</Typography>
        ) : (
          renderedData.map((newData) => (
            <NewCard
              key={newData.newsId}
              newElem={newData}
              onDelete={props.onDelete}
              onEdit={props.onEdit}
              type={type}
            />
          ))
        )}
      </StyledNewsContainer>

      <PaginationController
        totalItems={data.length}
        currentPage={currentPage}
        onPageChange={handlePageChange}
        onLoadMore={handleLoadMore}
        canLoadMore={canLoadMore}
      />

      <Modal isOpen={showAddDraftsModal} onClose={handleCloseModal}>
        <FormProvider {...formMethods}>
          <AddDrafts editingItem={editingItem} type={type} onClose={handleCloseModal} />
        </FormProvider>
      </Modal>
    </div>
  );
};
