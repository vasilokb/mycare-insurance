import { TableCell, TableHead, TableRow, Typography } from '@mui/material';

const TableHeaderClients = () => {
  return (
    <TableHead>
      <TableRow>
        <TableCell>
          <Typography fontSize='20px' fontWeight='400'>
            Дата рег-ции
          </Typography>
        </TableCell>
        <TableCell>
          <Typography fontSize='20px' fontWeight='400'>
            ИНН / Наименование юр. лица
          </Typography>
        </TableCell>
        <TableCell>
          <Typography fontSize='20px' fontWeight='400'>
            ФИО представителя
          </Typography>
        </TableCell>
        <TableCell>
          <Typography fontSize='20px' fontWeight='400'>
            Конт. телефон
          </Typography>
        </TableCell>
        <TableCell>
          <Typography fontSize='20px' fontWeight='400'>
            Статус
          </Typography>
        </TableCell>
      </TableRow>
    </TableHead>
  );
};

export default TableHeaderClients;
