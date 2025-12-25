import { useContext } from 'react';
import { ThemeContext } from '../providers/ModeProvider';

export const useThemeMode = () => {
  const mode = useContext(ThemeContext);
  return mode;
};