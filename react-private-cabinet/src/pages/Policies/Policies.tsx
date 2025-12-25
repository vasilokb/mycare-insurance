import { useSearchParams } from 'react-router-dom';
import { Applications } from './__components/Applications';
import { ProfilePayments } from './__components/ProfilePayments';
import { Confirmed } from './__components/Confirmed';

export const Policies = () => {
  const [searchParams] = useSearchParams();
  const tab = searchParams.get('tab');

  if (tab === 'applications') {
    return <Applications />;
  }
  if (tab === 'payments') {
    return <ProfilePayments />;
  }
  return <Confirmed />;
};
