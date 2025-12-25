import { Button, Divider, Typography } from '@mui/material';
import { FC, useMemo } from 'react';
import { useLocation, useNavigate, useParams } from 'react-router-dom';

import { AutoInsuranceObject } from 'entities/auto';
import { useAutoPolicies } from 'entities/auto/hooks/useAutoPolicies';
import AutoInsuranceConditions from 'entities/auto/ui/AutoInsuranceConditions';
import { Alert, Card } from 'shared/ui';
import { getDate, getDaysForExpire } from 'shared/utils';

const AutoItem: FC = () => {
  const navigate = useNavigate();
  const idFromparams = useParams()?.id ?? null;
  const { policies } = useAutoPolicies();
  const { pathname } = useLocation();

  const handleGoBack = () => navigate(-1);

  const handleGoForm = () => navigate(`${pathname}/payment`);

  const policy = useMemo(
    () => policies.find((item) => item.autoInsuranceId === idFromparams),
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
            Полис по автострахованию
          </Typography>
          <br />
          <Card withScale={false}>
            <Typography>Номер заявки: {policy.autoInsuranceId}</Typography>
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
          <AutoInsuranceObject auto={policy.auto} />
          <br />
          <AutoInsuranceConditions policy={policy} conditions={policy.autoProgram} />
        </>
      ) : (
        <Typography variant='h5'>Полис не найден</Typography>
      )}
    </div>
  );
};

export default AutoItem;
