import { useTheme as useNativeTheme } from '@react-navigation/native';

import { ITheme } from '../consts';

export const useTheme = useNativeTheme as () => ITheme;
