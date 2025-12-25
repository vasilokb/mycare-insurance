import { FC } from 'react';
import { useTheme } from '@react-navigation/native';
import {
  Alert,
  KeyboardAvoidingView,
  Linking,
  Platform,
  ScrollView,
  TouchableOpacity,
  View,
} from 'react-native';

import { ScreenProps } from '@/shared/types';
import { Text, Gap } from '@/shared/ui';
import { LayoutProvider } from '@/providers';
import { LoginForm } from '@/widgets';

const LoginScreen: FC<ScreenProps<'Login'>> = ({ navigation }) => {
  const { colors } = useTheme();

  const onOpenSite = async () => {
    const siteUrl = 'http://172.17.1.36/auth';

    const canOpenURL = await Linking.canOpenURL(siteUrl);
    canOpenURL
      ? Linking.openURL(siteUrl)
      : Alert.alert('Ошибка', `Не получилось открыть ссылку ${siteUrl}`);
  };

  return (
    <LayoutProvider title='Авторизация'>
      <KeyboardAvoidingView
        style={{ flex: 1, width: '100%' }}
        keyboardVerticalOffset={70}
        behavior={Platform.OS === 'ios' ? 'padding' : 'height'}
      >
        <ScrollView style={{ flex: 1, width: '100%' }}>
          <Gap />
          <Text center fontSize={24}>
            Рады видеть вас снова!
          </Text>
          <Gap />

          <LoginForm navigation={navigation} />

          <View
            style={{
              marginTop: '100%',
              flexDirection: 'row',
              gap: 8,
              justifyContent: 'center',
            }}
          >
            <Text>Нет аккаунта?</Text>
            <TouchableOpacity onPress={onOpenSite}>
              <Text style={{ textDecorationLine: 'underline' }} color={colors.primary}>
                Регистрируйся на сайте
              </Text>
            </TouchableOpacity>
          </View>
        </ScrollView>
      </KeyboardAvoidingView>
    </LayoutProvider>
  );
};

export default LoginScreen;
