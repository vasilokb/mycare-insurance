import { useQuery } from '@tanstack/react-query';
import { Loader } from 'components/UI/Loader';
import { ProfileForm } from './components/ProfileForm';

export const Profile = () => {
  const {
    data: rawData,
    isPending,
    isError,
  } = useQuery({
    queryKey: ['profile'],
    queryFn: () => fetch('https://jsonplaceholder.typicode.com/users').then((res) => res.json()),
  });

  if (isPending) {
    return <Loader />;
  }
  if (isError) {
    return 'Error loading profile!';
  }

  // ! mock data serialization
  const data = {
    firstName: rawData[0].name.split(' ')[0],
    lastName: rawData[0].name.split(' ')[1],
  };

  return <ProfileForm defaultValues={data} />;
};
