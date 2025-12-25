import { useAuth } from '@/entities/auth';
import { IIndividual } from '@/entities/user';
import { ScreenProps } from '@/shared/types';
import { Button, Gap, Input, PasswordInput } from '@/shared/ui';
import React, { FC, useMemo, useState } from 'react';
import { View } from 'react-native';

interface IProps {
  navigation: ScreenProps<'Login'>['navigation'];
}

const LoginForm: FC<IProps> = ({ navigation }) => {
  const { onLogin } = useAuth();

  const [login, setLogin] = useState<string>('');
  const [password, setPassword] = useState<string>('');

  const [isLoading, setIsLoading] = useState<boolean>(false);

  const validateEmail = (value: string): boolean => {
    if ((value?.length ?? 0) === 0) return false;
    if (value?.substring(0, 1) === '+') {
      return /^\+7\([\d]{3}\)[\d]{3}-[\d]{2}-[\d]{2}$/.test(value);
    }
    return /^\w+([\.-]?\w+)*@\w+([\.-]?\w+)*(\.\w{2,3})+$/.test(value);
  };

  const checkIsPassInValid = (): string => {
    if (password.length < 8) return 'Пароль должен состоять минимум из 8 символов';
    if (!/[a-z]+/.test(password)) return 'Пароль должен содержать обычную букву латиницы';
    if (!/[A-Z]+/.test(password))
      return 'Пароль должен содержать строчную букву латиницы';
    if (!/[#?!@$%&*\-_]+/.test(password))
      return 'Пароль должен содержать один из специальных символов: "#?!@$%&*-_"';
    if (!/\d+/.test(password)) return 'Пароль должен содержать цифру';

    return '';
  };

  const validatePassword = () => !checkIsPassInValid();

  const onPressLogin = async () => {
    try {
      setIsLoading(true);
      if (!validateEmail(login) || !validatePassword()) return;

      // delay, потому что нет бэка
      await new Promise((r) => setTimeout(() => r(2), 1500));

      const user = {
        userId: '3fa85f64-5717-4562-b3fc-2c963f66afa6',
        firstName: 'Тестер',
        lastName: 'Тестеровский',
      } as IIndividual;

      await onLogin(user);
      // navigation.navigate('Home');
    } catch (error) {
      console.error('Failed to access Keychain', error);
    } finally {
      setIsLoading(false);
    }
  };

  const loginErrorMsg = useMemo(
    () =>
      (login?.length ?? 0) === 0
        ? 'Поле не заполнено'
        : login?.substring(0, 1) === '+'
        ? 'Введите валидный номер телефона'
        : 'Введите валидный адрес электронной почты',
    [login]
  );

  const passwordErrorMsg = useMemo(() => checkIsPassInValid(), [password]);

  return (
    <View style={{ flex: 1 }}>
      <Input
        validate={validateEmail}
        errorMsg={loginErrorMsg}
        value={login}
        onChangeText={setLogin}
        placeholder='Телефон или email'
        autoCapitalize={'none'}
      />
      <Gap />
      <PasswordInput
        value={password}
        onChangeText={setPassword}
        placeholder='Пароль'
        validate={validatePassword}
        errorMsg={passwordErrorMsg}
      />
      <Gap />
      <Button
        primary
        onPress={onPressLogin}
        loadingText='Пробуем войти...'
        disabled={isLoading}
        isLoading={isLoading}
      >
        Продолжить
      </Button>
    </View>
  );
};

export default LoginForm;
