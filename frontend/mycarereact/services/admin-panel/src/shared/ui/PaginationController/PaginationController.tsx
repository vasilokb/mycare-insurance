import { Button } from '@mui/material';
import { PaginationButtons } from '../PaginationButtons/PaginationButtons';
import { usePagination } from 'shared/hooks/usePagination';

interface Props {
  totalItems: number;
  itemsPerPage?: number;
  currentPage: number;
  onPageChange: (page: number) => void;
  onLoadMore?: () => void;
  canLoadMore?: boolean;
}

export const PaginationController = ({
  totalItems,
  itemsPerPage = 10,
  currentPage,
  onPageChange,
  onLoadMore,
  canLoadMore,
}: Props) => {
  const { totalPages } = usePagination({
    totalItems,
    itemsPerPage,
    initialPage: currentPage,
  });

  return (
    <>
      {canLoadMore && (
        <Button onClick={onLoadMore} sx={{ display: 'block', margin: '20px auto 0px' }}>
          Показать ещё
        </Button>
      )}
      <div style={{ display: 'flex', justifyContent: 'center', marginTop: '20px' }}>
        <Button onClick={() => onPageChange(currentPage - 1)} disabled={currentPage === 1}>
          Назад
        </Button>
        <PaginationButtons
          currentPage={currentPage}
          totalPages={totalPages}
          onPageClick={onPageChange}
        />
        <Button onClick={() => onPageChange(currentPage + 1)} disabled={currentPage === totalPages}>
          Вперед
        </Button>
      </div>
    </>
  );
};
