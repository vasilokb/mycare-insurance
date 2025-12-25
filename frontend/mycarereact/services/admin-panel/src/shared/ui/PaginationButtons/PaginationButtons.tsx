import { Button } from '@mui/material';

interface Props {
  currentPage: number;
  totalPages: number;
  onPageClick?: (page: number) => void;
}

export const PaginationButtons = ({ currentPage, totalPages, onPageClick }: Props) => {
  const pages = [...Array(totalPages)].map((_, index) => {
    const pageNum = index + 1;
    return (
      <Button
        key={pageNum}
        onClick={() => onPageClick(pageNum)}
        sx={{
          minWidth: '32px',
          height: '32px',
          borderRadius: '100%',
          fontWeight: currentPage === pageNum ? '700' : '500',
        }}
        disabled={currentPage === pageNum}
      >
        {pageNum}
      </Button>
    );
  });
  return <div style={{ display: 'flex', alignItems: 'center', width: 'auto' }}>{pages}</div>;
};
