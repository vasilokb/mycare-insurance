import { useState, useMemo } from 'react';

interface Props {
  totalItems: number;
  initialPage?: number;
  itemsPerPage?: number;
}

export const usePagination = ({ totalItems, initialPage = 1, itemsPerPage = 10 }: Props) => {
  const [currentPage, setCurrentPage] = useState(initialPage);
  const [visibleCount, setVisibleCount] = useState(itemsPerPage);

  const totalPages = Math.ceil(totalItems / itemsPerPage);
  const nextPageStartIndex = (currentPage - 1) * itemsPerPage;

  const canLoadMore = useMemo(() => {
    return visibleCount < Math.min(totalItems - nextPageStartIndex, 50);
  }, [totalItems, nextPageStartIndex, visibleCount]);

  const handlePageChange = (page: number) => {
    if (page < 1 || page > totalPages || page === currentPage) return;
    setCurrentPage(page);
    setVisibleCount(itemsPerPage);
    window.scrollTo(0, 0);
  };

  const handleLoadMore = () => {
    const pageDataLength = totalItems - nextPageStartIndex;
    setVisibleCount((prev) => Math.min(prev + itemsPerPage, pageDataLength, 50));
  };

  return {
    currentPage,
    visibleCount,
    nextPageStartIndex,
    canLoadMore,
    totalPages,
    handlePageChange,
    handleLoadMore,
    setVisibleCount,
  };
};
