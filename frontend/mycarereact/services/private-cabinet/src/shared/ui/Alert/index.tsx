import { AlertColor, Alert as MuiAlert, Typography } from '@mui/material';
import { FC, useMemo } from 'react';

import { TInsuranceStatus } from 'shared/types';
import { alertStatusColorMap, insuranceStatuses } from 'shared/utils';

const getAlertInfo = (status: TInsuranceStatus): { color: AlertColor; text: string } => {
  return { text: insuranceStatuses[status], color: alertStatusColorMap[status] || 'info' };
};

interface IProps {
  status: TInsuranceStatus;
  rejectionReport?: string | null;
  rejectionDate?: string | null;
}

const Alert: FC<IProps> = ({ status, rejectionDate, rejectionReport }) => {
  const alertInfo = useMemo(() => getAlertInfo(status), [status]);

  return (
    <MuiAlert
      severity={alertInfo.color}
      sx={{ backgroundColor: 'statusBg.' + status?.toLowerCase() }}
    >
      <Typography>Статус: {alertInfo.text}</Typography>
      {status === 'REJECTED' && (
        <>
          <br />
          <Typography>{rejectionReport ?? 'Причина не указана'}</Typography>
          {rejectionDate && <Typography>{rejectionDate}</Typography>}
        </>
      )}
    </MuiAlert>
  );
};

export default Alert;
