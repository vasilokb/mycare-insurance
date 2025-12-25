import { FC, useMemo } from 'react';
import { Button, Divider, Grid, Typography } from '@mui/material';
import { useNavigate, useSearchParams } from 'react-router-dom';

import LocalAirportIcon from '@mui/icons-material/LocalAirport';
import YoutubeSearchedForIcon from '@mui/icons-material/YoutubeSearchedFor';

import { Loader } from 'shared/ui';
import { TravelClaim, useTravelClaims } from 'entities/travel';
import { WaysBlockList } from 'shared/components';
import { insuranceRoutes, routes } from 'shared/routes';

const TravelList: FC = () => {
  const navigate = useNavigate();
  const params = useSearchParams();
  const { claims, isError, isLoading } = useTravelClaims();

  const onlyApproved: boolean = useMemo(() => !!params?.[0]?.get('onlyApproved'), [params]);

  const filteredClaims = useMemo(
    () =>
      onlyApproved
        ? claims?.filter((el) => el.insuranceStatus === 'APPROVED')
        : claims?.filter((el) => el.insuranceStatus !== 'APPROVED'),
    [claims, onlyApproved]
  );

  if (isError) return <Typography>При получении данных возникла ошибка</Typography>;
  return (
    <>
      {isLoading && <Loader />}
      <Grid container gap={2}>
        <Button onClick={() => navigate(routes.policies.index)}>К полисам</Button>
        <Typography variant="h4">
          Мои {onlyApproved ? 'полисы' : 'заявки'} по путешествиям
        </Typography>
      </Grid>
      <Divider sx={{ my: 3 }} />
      {filteredClaims.length > 0 ? (
        <Grid container flexWrap="wrap" gap={2} justifyContent="space-between" alignItems="center">
          {filteredClaims?.map((item) => <TravelClaim claim={item} key={item.travelInsuranceId} />)}
        </Grid>
      ) : (
        <>
          <Typography variant="h5">
            У вас нет {onlyApproved ? 'одобренных' : ''} заявок по путешествиям
          </Typography>
          <br />
          <WaysBlockList
            tabs={[
              {
                title: 'Оформить заявку (авиация)',
                // TODO в зависимости от типа юзера кидать на заявку для физ или юр лица
                to: insuranceRoutes.aviation,
                icon: LocalAirportIcon,
              },
              {
                title: 'Оформить заявку (путешествия)',
                to: insuranceRoutes.travel,
                icon: LocalAirportIcon,
              },
              onlyApproved
                ? {
                    title: 'Посмотреть мои заявки',
                    to: routes.policies.travel,
                    icon: YoutubeSearchedForIcon,
                  }
                : {
                    title: 'Посмотреть мои полисы',
                    to: routes.policies.travel + '?onlyApproved=true',
                    icon: YoutubeSearchedForIcon,
                  },
            ]}
          />
        </>
      )}
    </>
  );
};

export default TravelList;
