import {
  TableBody,
  TableCell,
  Paper,
  TableHead,
  TableRow,
  TableContainer,
  Table,
} from '@mui/material';
import { STATUS } from 'pages/Contracts/constants/const';
import {
  TInsuranceInstance,
  TNameCity,
  TTableDataKey,
  TTableProps,
  TTableDataWithOfficeHours,
} from 'pages/Contracts/types/types';
import styles from './TableComponent.module.scss';
import { isOfficeOpen } from '@packages/shared/src/utils/isOfficeOpen';
import { TOfficeHoursParams } from '@packages/shared/src/types';

const TableComponent: React.FC<TTableProps> = ({
  columns,
  data,
  columnNames,
  handelClick,
}: TTableProps) => {
  return (
    <TableContainer component={Paper}>
      <Table sx={{ width: '97%' }}>
        <TableHead>
          <TableRow>
            {columnNames.map((columnName, index) => (
              <TableCell key={index} align='center'>
                {columnName}
              </TableCell>
            ))}
          </TableRow>
        </TableHead>
        <TableBody sx={{ overflowX: 'hidden' }}>
          {data.map((row: TTableDataWithOfficeHours & TInsuranceInstance, index: number) => {
            const insuranceStatus = STATUS[row?.insuranceStatus];
            const officeHoursParams: TOfficeHoursParams = {
              weekday: {
                startTime: row?.startTimeWeekday,
                endTime: row?.endTimeWeekday,
                lunchStartTime: row?.lunchStartWeekday,
                lunchEndTime: row?.lunchEndWeekday,
              },
              weekend: {
                startTime: row?.startTimeWeekend,
                endTime: row?.endTimeWeekend,
                lunchStartTime: row?.lunchStartWeekend,
                lunchEndTime: row?.lunchEndWeekend,
              },
            };

            const officeStatus = isOfficeOpen(officeHoursParams);
            return (
              <TableRow
                key={`${row.id}_${index}`}
                sx={{
                  overflowX: 'hidden',
                  transition: 'all linear 0.25s',
                  '&:hover': { transform: 'scale(1.02)' },
                }}
              >
                {columns.map((column: TTableDataKey, columnIndex: number) => (
                  <TableCell
                    key={`${column}_${columnIndex}`}
                    sx={{ borderColor: 'primary.main' }}
                    align='center'
                  >
                    {typeof row[column] === 'object' && row[column] !== null ? (
                      `${row[column].firstName || ''} ${row[column].lastName || ''}`.trim() ||
                      `${(row[column] as TNameCity).name || ''}`
                    ) : row[column] === 'PENDING' ? (
                      <div
                        onClick={() => handelClick(row)}
                        style={{
                          color: insuranceStatus?.color,
                          display: 'flex',
                          alignItems: 'center',
                          justifyContent: 'center',
                        }}
                      >
                        {insuranceStatus?.status}
                        {insuranceStatus?.icon}
                      </div>
                    ) : column === 'user' ? (
                      `Иванов Иван Иванович`
                    ) : column === 'officeStatus' ? (
                      <div
                        className={officeStatus === 'Сейчас закрыт' ? styles.closed : styles.opened}
                      >
                        {officeStatus}
                      </div>
                    ) : (
                      row[column]?.toString()
                    )}
                  </TableCell>
                ))}
              </TableRow>
            );
          })}
        </TableBody>
      </Table>
    </TableContainer>
  );
};

export default TableComponent;
