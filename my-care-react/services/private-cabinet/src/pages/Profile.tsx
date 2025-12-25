import { FC } from 'react';
import { Typography } from '@mui/material';

import { UserProfileTabs } from 'widgets';

const Profile: FC = () => {
  return (
    <>
      <Typography variant="h3">Профиль</Typography>
      <br />
      <UserProfileTabs />
    </>
  );
};

export default Profile;
