import { NativeStackScreenProps } from '@react-navigation/native-stack';

export type TRouteName =
  | 'Home'
  | 'Profile'
  | 'Loading'
  | 'Login'
  | 'Insurances'
  | 'Agreements'
  | 'Claims'
  | 'Notifications';

export type RootStackParamList = {
  Loading: undefined;
  Login: undefined;
  Home: undefined;
  Profile: undefined;
  Agreements: undefined;
  Claims: undefined;
  Insurances: undefined;
  Notifications: undefined;
};

export type ScreenProps<T extends TRouteName> = NativeStackScreenProps<
  RootStackParamList,
  T
>;
