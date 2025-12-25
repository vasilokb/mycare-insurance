import { FC, useMemo } from 'react';
import { Button, Divider, Grid, Typography } from '@mui/material';
import { useNavigate, useSearchParams } from 'react-router-dom';

import { PropertyInsuranceItem, usePropertyPolicies } from 'entities/property';
import { Card, Loader } from 'shared/ui';

import { routes } from 'app';

const PropertyList: FC = () => {
  const navigate = useNavigate();
  const params = useSearchParams();
  const { policies, isError, isLoading } = usePropertyPolicies();

  const onlyApproved: boolean = useMemo(() => !!params?.[0]?.get('onlyApproved'), [params]);

  const filteredPolicies = useMemo(
    () =>
      onlyApproved
        ? policies?.filter((el) => el.insuranceStatus === 'APPROVED')
        : policies?.filter((el) => el.insuranceStatus !== 'APPROVED'),
    [policies, onlyApproved]
  );

  if (isError) return <Typography>При получении данных возникла ошибка</Typography>;
  return (
    <>
      {isLoading && <Loader />}
      <Grid container gap={2}>
        <Button onClick={() => navigate(-1)}>Назад</Button>
        <Typography variant="h4">
          Мои {onlyApproved ? 'полисы' : 'заявки'} по недвижимости
        </Typography>
      </Grid>
      <Divider sx={{ my: 3 }} />
      <Grid container flexWrap="wrap" gap={2} justifyContent="space-between" alignItems="center">
        {filteredPolicies?.map((item) => {
          return (
            <Card
              key={item.propertyInsuranceId}
              onClick={() => navigate(routes.policies.property + '/' + item.propertyInsuranceId)}
            >
              <PropertyInsuranceItem insurance={item} />
            </Card>
          );
        })}
      </Grid>
    </>
  );
};

export default PropertyList;
