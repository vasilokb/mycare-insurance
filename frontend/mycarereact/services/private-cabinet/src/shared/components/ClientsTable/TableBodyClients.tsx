import { Box, TableBody, TableCell, TableRow, Typography } from '@mui/material';
import { TableBodyClientsProps } from 'shared/types';
import { getStatusColors } from 'shared/utils/helpers/statusConfig';

const TableBodyClients: React.FC<TableBodyClientsProps> = ({ row }) => {
  const { dateOfReg, inn, nameOfOrganization, FioOfMember, telephone, status } = row;
  const { backgroundColor, textColor } = getStatusColors(status);

  return (
    <TableBody>
      <TableRow>
        <TableCell>
          <Typography fontSize='20px' fontWeight='400'>
            {dateOfReg}
          </Typography>
        </TableCell>
        <TableCell>
          <Typography fontSize='20px' fontWeight='400'>
            {inn}
          </Typography>
          <Typography fontSize='20px' fontWeight='400'>
            {nameOfOrganization}
          </Typography>
        </TableCell>
        <TableCell>
          <Typography fontSize='20px' fontWeight='400'>
            {FioOfMember}
          </Typography>
        </TableCell>
        <TableCell>
          <Typography fontSize='20px' fontWeight='400'>
            {telephone}
          </Typography>
        </TableCell>
        <TableCell>
          <Box
            sx={{
              backgroundColor,
              color: textColor,
              px: 2,
              py: 0.5,
              borderRadius: '8px',
              display: 'inline-block',
              fontWeight: 500,
              fontSize: '14px',
            }}
          >
            <Typography fontSize='20px' fontWeight='400' color={textColor}>
              {status}
            </Typography>
          </Box>
        </TableCell>
      </TableRow>
    </TableBody>
  );
};

export default TableBodyClients;
