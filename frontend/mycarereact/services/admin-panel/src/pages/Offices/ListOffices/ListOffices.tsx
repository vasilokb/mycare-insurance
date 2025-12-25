import { Box, Button, CircularProgress, Typography, Pagination } from '@mui/material';
import TableComponent from 'pages/AdminPanel/components/Table/TableComponent';
import { useOffices } from '../../../../../host/src/entities/info';
import { COLUMN_NAMES_OFFICES, COLUMNS_OFFICES } from 'pages/Contracts/constants/const';
import { useCallback, useEffect, useState } from 'react';

export const ListOffices = () => {
  const { offices, isError, isLoading } = useOffices();
  const [paginateData, setPaginateData] = useState([]);
  const PAGE_SIZE = 10;
  const [currentPage, setCurrentPage] = useState(1);

  const loadMore = () => {
    const startIndex = (currentPage - 1) * PAGE_SIZE;
    const endIndex = startIndex + PAGE_SIZE;
    const nextPageData = offices.slice(startIndex, endIndex);
    setPaginateData((prev) => [...prev, ...nextPageData]);
    setCurrentPage((prev) => prev + 1);
  };

  const handlePageChange = useCallback(
    (event: React.ChangeEvent<unknown> | null, page: number) => {
      setCurrentPage(page);
      const startIndex = (page - 1) * PAGE_SIZE;
      const endIndex = startIndex + PAGE_SIZE;
      setPaginateData(offices.slice(startIndex, endIndex));
    },
    [offices]
  );

  useEffect(() => {
    handlePageChange(null, 1);
  }, [offices, handlePageChange]);

  if (isLoading) return <CircularProgress />;
  if (isError) return <Typography>Что-то пошло не так, повторите позже</Typography>;

  return (
    <>
      <TableComponent
        columns={COLUMNS_OFFICES}
        data={paginateData}
        columnNames={COLUMN_NAMES_OFFICES}
      />
      <Box display='flex' justifyContent='center' mt='10px'>
        <Button variant='contained' color='primary' onClick={loadMore}>
          Показать еще
        </Button>
      </Box>
      <Box display='flex' justifyContent='center' mt={2}>
        <Pagination
          count={Math.ceil(offices.length / PAGE_SIZE)}
          page={currentPage}
          onChange={handlePageChange}
          variant='outlined'
          shape='rounded'
        />
      </Box>
    </>
  );
};
