import { Box, Typography } from '@mui/material';
import { TableRowData } from '../../types/clients';

const TableBodyClients = ({ row }: { row: TableRowData }) => {
  return (
    <Box display='flex' flexDirection='column' gap='10.5px' mb='10.5px'>
      <Box display='flex' alignItems='center' gap={1}>
        <Typography fontSize='inherit' color='grey.500'>
          <span>Дата регистрации:</span> {row.dateOfReg}
        </Typography>
      </Box>
      <Box>
        <Typography fontSize='0.875rem' color='grey.600'>
          <span>ИНН:</span> {row.inn}
        </Typography>
      </Box>
      <Box>
        <Typography fontSize='0.875rem' color='#2D334D' fontWeight={600} lineHeight={1.22}>
          {row.nameOfOrganization}
        </Typography>
      </Box>
      <Typography fontSize='0.875rem' color='grey.600'>
        <span>ФИО представителя:</span> {row.FioOfMember}
      </Typography>
      <Typography fontSize='0.875rem' color='grey.600'>
        {row.telephone}
      </Typography>
    </Box>
  );
};

export default TableBodyClients;
