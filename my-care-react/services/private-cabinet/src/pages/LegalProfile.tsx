import { FC } from 'react';

import { CompanyProfileTabs } from 'widgets';
import { Typography } from '@mui/material';

const LegalProfile: FC = () => {
  return (
    <>
      <Typography variant="h3">Профиль компании</Typography>
      <br />
      <CompanyProfileTabs />
    </>
  );
};

export default LegalProfile;
