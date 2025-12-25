import { Typography } from '@mui/material';
import { IListProps } from '../types/typesTravel';
import { COLUMN_NAMES_POLICIES } from '../constants/const';
import TableComponent from 'pages/AdminPanel/components/Table/TableComponent';

export const columns = ['autoInsuranceId', 'startDate', 'user', 'insuranceStatus'];

export const ListApplications = ({ paginateData, handelClick }: IListProps) => {
  if ((paginateData?.length || 0) === 0) {
    return <Typography>Нет заявок</Typography>;
  }

  const insuranceId = Object.keys(paginateData[0])[0];
  const columns = [insuranceId, 'startDate', 'user', 'insuranceStatus'];
  return (
    <TableComponent
      handelClick={handelClick}
      columns={columns}
      data={paginateData}
      columnNames={COLUMN_NAMES_POLICIES}
    />
  );
};
