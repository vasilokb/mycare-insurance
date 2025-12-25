import { LayoutProvider } from '@/providers';
import { Gap, Text } from '@/shared/ui';

const Notifications = () => {
  return (
    <LayoutProvider title='Уведомления' goBack rightAction={<Gap />}>
      <Gap />
      <Text fontSize={24}>Авто</Text>
      <Gap />
      <Text fontSize={24}>Путешествия</Text>
      <Gap />
      <Text fontSize={24}>Риски</Text>
      <Gap />
      <Text fontSize={24}>Здоровье</Text>
      <Gap />
      <Text fontSize={24}>Недвижимость</Text>
      <Gap />
    </LayoutProvider>
  );
};

export default Notifications;
