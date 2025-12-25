import { FC } from 'react';
import { Slider } from './Slider/Slider';
import { Advantages } from './Advantages/Advantages';
import { Faq } from './FAQ/FAQ';
import { NewsMain } from './NewsMain/NewsMain';
import { PageWithAnimation } from 'shared/components/PageWithAnimation/PageWithAnimation';
import { TypesOfInsurance } from './TypesOfInsurance/TypesOfInsurance';
import { Box } from '@mui/material';
import { useEffect } from 'react';
import { lsKeys } from '@packages/shared/src/consts';
import { useAuthUser } from '@packages/shared/src/entities/user';

const Home: FC = () => {
  const { onGetUser } = useAuthUser();

  const onCheckIsUserAuth = async () => {
    const userId = localStorage.getItem(lsKeys.userId);
    await onGetUser(userId);
  };

  useEffect(() => {
    onCheckIsUserAuth();
  }, []);
  return (
    <PageWithAnimation>
      <Box bgcolor='background.host_background'>
        <Slider />
        <TypesOfInsurance />
        <Advantages />
        <Faq />
        <NewsMain />
      </Box>
    </PageWithAnimation>
  );
};

export default Home;
