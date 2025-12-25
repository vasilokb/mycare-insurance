import { Gap, Text } from '@/shared/ui';
import LayoutProvider from '@/providers/LayoutProvider';
import { useAuth } from '@/entities/auth';
import { View } from 'react-native';

const HomeScreen = () => {
  const { user } = useAuth();

  return (
    <LayoutProvider title=''>
      <Gap />
      {user && (
        <View>
          <Text fontSize={26}>
            Добро пожаловать, {user?.lastName} {user?.firstName}
          </Text>
        </View>
      )}
      <Gap />
    </LayoutProvider>
  );
};

export default HomeScreen;
