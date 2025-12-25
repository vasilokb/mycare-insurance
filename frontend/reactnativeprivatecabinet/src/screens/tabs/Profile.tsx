import { LayoutProvider } from '@/providers';
import { Gap, Text } from '@/shared/ui';

const Profile = () => {
  return (
    <LayoutProvider title='Мой профиль' goBack>
      <Gap />
      <Text>Немножко инфы о юзере</Text>
    </LayoutProvider>
  );
};

export default Profile;
