import { FC, useMemo } from 'react';
import { useNavigate, useParams } from 'react-router-dom';
import { Button, Divider, Typography } from '@mui/material';

import {
  PropertyInsuranceConditions,
  PropertyInsuranceObject,
  propertyType,
  usePropertyPolicies,
} from 'entities/property';
import { Card, Alert } from 'shared/ui';
import { getDate, getDaysForExpire } from 'shared/utils';

const PropertyItem: FC = () => {
  const navigate = useNavigate();
  const idFromparams = useParams()?.id ?? null;

  const { policies } = usePropertyPolicies();

  const policy = useMemo(
    () => policies.find((item) => item.propertyInsuranceId === idFromparams),
    [idFromparams, policies]
  );

  return (
    <div>
      <Button onClick={() => navigate(-1)}>Назад</Button>
      {policy ? (
        <>
          <Alert
            status={policy.insuranceStatus}
            rejectionDate={policy.rejectionDate}
            rejectionReport={policy.rejectionReport}
          />
          <br />
          <Typography textAlign="right" variant="h4">
            Полис страхования: {propertyType[policy.propertyId.propertyType]}
          </Typography>
          <br />
          <Card withScale={false}>
            <Typography>Номер заявки: {policy.propertyInsuranceId}</Typography>
            <Typography>Дата подачи: {getDate(policy.creationDate)}</Typography>
            {policy.insuranceStatus === 'APPROVED' && (
              <>
                <Divider sx={{ my: 1 }} />
                {getDaysForExpire(policy.endDate) > 30 && (
                  <Button sx={{ mr: 2 }} variant="contained">
                    <Typography>Продлить</Typography>
                  </Button>
                )}
                <Button variant="contained">
                  <Typography>Подать заявку на выплату</Typography>
                </Button>
              </>
            )}
            {policy.insuranceStatus === 'PENDING' && (
              <>
                <Divider sx={{ my: 1 }} />
                <Button variant="contained">
                  <Typography>Отклонить</Typography>
                </Button>
              </>
            )}
          </Card>
          <br />
          <PropertyInsuranceObject property={policy.propertyId} address={policy.address} />
          <br />
          <PropertyInsuranceConditions policy={policy} />
        </>
      ) : (
        <Typography variant="h5">Полис не найден</Typography>
      )}
    </div>
  );
};

export default PropertyItem;
