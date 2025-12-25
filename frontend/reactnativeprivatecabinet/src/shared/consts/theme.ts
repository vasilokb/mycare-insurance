import {
  DarkTheme,
  DefaultTheme,
  Theme,
  useTheme as useNativeTheme,
} from '@react-navigation/native';

export interface IColors {
  error: string;
}

export interface ITheme {
  colors: Theme['colors'] & IColors;
  dark: boolean;
  fonts: Theme['fonts'];
}

export const lightTheme: ITheme = {
  colors: {
    background: '#f5f5f5',
    border: '#fff',
    card: '#fff',
    notification: '#fff',
    primary: '#9c27b0',
    text: '#333',
    error: '#d32f2f',
  },
  dark: false,
  fonts: DefaultTheme.fonts,
};

export const darkTheme: ITheme = {
  colors: {
    background: '#353358',
    border: '#595B82',
    card: '#595B82',
    notification: '#595B82',
    primary: '#ec71fa',
    text: '#eee',
    error: '#f76387',
  },
  dark: true,
  fonts: DarkTheme.fonts,
};

export const useTheme = useNativeTheme as () => ITheme;
