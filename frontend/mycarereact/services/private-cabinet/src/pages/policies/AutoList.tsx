import { Divider, Grid, Typography } from '@mui/material';
import { routes } from 'app';
import { useAutoPolicy } from 'entities/auto/hooks/useAutoPolicy';
import AutoPolicies from 'entities/auto/ui/policies/AutoPolicies';
import { FC } from 'react';
import { useNavigate, useSearchParams } from 'react-router-dom';
import { Card, Loader } from 'shared/ui';

const AutoList: FC = () => {
  const navigate = useNavigate();
  const params = useSearchParams();
  const { policies, isError, isLoading } = useAutoPolicy();

  const handleCardClick = (id: string) => {
    navigate(`${routes.policies.auto}/${id}`);
  };

  if (isError) return <Typography>При получении данных возникла ошибка</Typography>;
  return (
    <>
      {isLoading && <Loader />}
      <Grid container gap={2} alignItems='center' />
      <Divider sx={{ my: 3 }} />
      <Grid container flexWrap='wrap' gap={2} justifyContent='space-between' alignItems='center'>
        {policies?.map((item) => {
          return (
            <Card key={item.agreementNumber} onClick={() => handleCardClick(item.agreementNumber)}>
              <AutoPolicies policy={item} />
            </Card>
          );
        })}
      </Grid>
    </>
  );
};

export default AutoList;
