import { Button, Divider, Typography } from '@mui/material';
import { FC, useMemo } from 'react';
import { useLocation, useNavigate, useParams } from 'react-router-dom';

import { DmsInsuranceConditions, DmsInsuranceObject } from 'entities/dms';
import { useDmsPolicies } from 'entities/dms/hooks/useDmsPolicies';
import { Alert, Card } from 'shared/ui';
import { getDate, getDaysForExpire } from 'shared/utils';

const DmsItem: FC = () => {
  const navigate = useNavigate();
  const idFromparams = useParams()?.id ?? null;
  const { policies } = useDmsPolicies();
  const { pathname } = useLocation();

  const handleGoBack = () => navigate(-1);

  const handleGoForm = () => navigate(`${pathname}/payment`);

  const policy = useMemo(
    () => policies.find((item) => item.dmsInsuranceId === idFromparams),
    [idFromparams, policies]
  );

  return (
    <div>
      <Button onClick={handleGoBack}>Назад</Button>
      {policy ? (
        <>
          <Alert
            status={policy.insuranceStatus}
            rejectionDate={policy.creationDate}
            rejectionReport={policy.rejectionReport}
          />
          <br />
          <Typography textAlign='center' variant='h4'>
            Полис по добровольному медицинскому страхованию
          </Typography>
          <br />
          <Card withScale={false}>
            <Typography>Номер заявки: {policy.dmsInsuranceId}</Typography>
            <Typography>Дата подачи: {getDate(policy.creationDate)}</Typography>
            {policy.insuranceStatus === 'APPROVED' && (
              <>
                <Divider sx={{ my: 1 }} />
                {getDaysForExpire(policy.endDate) > 30 && (
                  <Button sx={{ mr: 2 }} variant='contained'>
                    <Typography>Продлить</Typography>
                  </Button>
                )}
                <Button variant='contained' onClick={handleGoForm}>
                  <Typography>Подать заявку на выплату</Typography>
                </Button>
              </>
            )}
            {policy.insuranceStatus === 'PENDING' && (
              <>
                <Divider sx={{ my: 1 }} />
                <Button variant='contained'>
                  <Typography>Отклонить</Typography>
                </Button>
              </>
            )}
          </Card>
          <br />
          <DmsInsuranceObject />
          <br />
          <DmsInsuranceConditions policy={policy} conditions={policy.dmsProgram} />
        </>
      ) : (
        <Typography variant='h5'>Полис не найден</Typography>
      )}
    </div>
  );
};

export default DmsItem;
