import { Box, Pagination as PaginationMui } from '@mui/material';
import { ITravelData } from 'pages/Contracts/types/typesTravel';
import { SetStateAction, useEffect, useState } from 'react';

interface Prop {
  setPaginateData: React.Dispatch<React.SetStateAction<ITravelData[]>>;
  data: ITravelData[];
}

export const Pagination = ({ setPaginateData, data }: Prop) => {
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
    <Box display="flex" justifyContent="center" mt={2}>
      <PaginationMui
        count={totalPages}
        page={page}
        onChange={handleChange}
        variant="outlined"
        shape="rounded"
      />
    </Box>
  );
};
