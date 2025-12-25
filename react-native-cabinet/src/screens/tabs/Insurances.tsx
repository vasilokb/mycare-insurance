import { LayoutProvider } from '@/providers';
import { Gap, Text } from '@/shared/ui';

const InsurancesScreen = () => {
  return (
    <LayoutProvider title='Мои заявки (полисы)' goBack>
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

export default InsurancesScreen;
