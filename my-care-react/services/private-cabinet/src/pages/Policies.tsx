import { FC } from 'react';
import { Typography } from '@mui/material';

import { ServicesTabs } from 'shared/components';

const Policies: FC = () => {
  return (
    <>
      <Typography variant="h4">Мои полисы</Typography>
      <br />
      <ServicesTabs params="?onlyApproved=true" />
      <br />
      <Typography variant="h4">Мои заявки</Typography>
      <br />
      <ServicesTabs />
    </>
  );
};

export default Policies;
