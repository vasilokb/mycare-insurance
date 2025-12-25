import {
  Paper,
  Table,
  TableBody,
  TableCell,
  TableContainer,
  TableHead,
  TableRow,
  Typography,
} from '@mui/material';
import { IListProps, ITravelData } from '../types/typesTravel';
import { STATUS } from '../constants/const';
import { formatDate } from 'helpers/formatedDate';

export const ListApplications = ({ paginateData, handelClick }: IListProps) => {
  if ((paginateData?.length || 0) === 0) {
    return <Typography>Нет заявок</Typography>;
  }

  return (
    <TableContainer component={Paper}>
      <Table>
        <TableHead>
          <TableRow>
            <TableCell align="center">Номер заявки</TableCell>
            <TableCell align="center">Дата подачи</TableCell>
            <TableCell align="center">Клиент</TableCell>
            <TableCell align="center">Статус</TableCell>
          </TableRow>
        </TableHead>
        <TableBody>
          {paginateData?.map((row: ITravelData) => {
            const { status, icon, color } = STATUS[row.insuranceStatus];
            return (
              <TableRow key={row.travelInsuranceId}>
                <TableCell sx={{ borderColor: '#9c27b0' }} align="center">
                  {row.travelInsuranceId}
                  {row.autoInsuranceId}
                </TableCell>
                <TableCell sx={{ borderColor: '#9c27b0' }} align="center">
                  {formatDate(row.startDate)}
                </TableCell>
                <TableCell sx={{ borderColor: '#9c27b0' }} align="center">
                  Иванов Иван Иванович
                </TableCell>
                <TableCell
                  onClick={() => handelClick(row)}
                  align="center"
                  sx={{ color: color, borderColor: '#9c27b0' }}
                >
                  <div style={{ display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
                    {status}
                    {icon}
                  </div>
                </TableCell>
              </TableRow>
            );
          })}
        </TableBody>
      </Table>
    </TableContainer>
  );
};
