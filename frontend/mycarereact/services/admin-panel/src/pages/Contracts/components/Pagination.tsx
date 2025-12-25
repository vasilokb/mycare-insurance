import { Box, Pagination as PaginationMui } from '@mui/material';
import { SetStateAction, useEffect, useState } from 'react';
import { TPropPagination } from '../types/types';

export const Pagination = ({ setPaginateData, data }: TPropPagination) => {
  const [page, setPage] = useState(1);
  const totalPages = Math.ceil(data?.length / 10);

  const handleChange = (event: React.ChangeEvent, value: SetStateAction<number>) => {
    setPage(value);
  };

  useEffect(() => {
    const currentItems = data?.slice((page - 1) * 10, page * 10);
    setPaginateData(currentItems);
  }, [page, data, setPaginateData]);

  return (
    <Box display='flex' justifyContent='center' mt={2}>
      <PaginationMui
        count={totalPages}
        page={page}
        onChange={handleChange}
        variant='outlined'
        shape='rounded'
      />
    </Box>
  );
};
