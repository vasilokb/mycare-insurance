import { Box, Button, CircularProgress, Typography } from '@mui/material';
import { FC, useState } from 'react';
import { IApplicationIndividuals, TInsuranceInstance } from '../types/types';
import { ListApplications } from './ListApplications';
import { Pagination } from './Pagination';

export const ApplicationIndividuals: FC<IApplicationIndividuals> = ({
  handelClick,
  data,
  isLoading,
  isError,
}) => {
  const [paginateData, setPaginateData] = useState<TInsuranceInstance[]>([]);

  if (isLoading) return <CircularProgress />;
  if (isError) return <Typography>Что-то пошло не так, повторите позже</Typography>;

  return (
    <Box width='100%' justifyContent='center' height='100%'>
      <ListApplications handelClick={handelClick} paginateData={paginateData} />
      <Box display='flex' justifyContent='center' mt='10px'>
        <Button variant='contained' color='primary'>
          Показать еще
        </Button>
      </Box>
      <Pagination data={data} setPaginateData={setPaginateData} />
    </Box>
  );
};
