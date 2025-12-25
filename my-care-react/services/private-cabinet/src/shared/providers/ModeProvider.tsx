import { createContext, FC, ReactElement, useContext, useEffect, useState } from 'react';

const ModeMap = {
  light: true,
  dark: true,
};

interface Props extends React.PropsWithChildren {
  children: ReactElement | ReactElement[];
}

type Mode = keyof typeof ModeMap;

const ThemeContext = createContext<Mode>('light');

export const ModeProvider: FC<Props> = ({ children }) => {
  const storagedMode = localStorage.getItem('mode') as Mode;
  const defaultMode = storagedMode in ModeMap ? storagedMode : 'light';
  const [theme, setTheme] = useState<Mode>(defaultMode);

  useEffect(() => {
    const handleStorageChange = (e: StorageEvent) => {
      const { key, newValue } = e;
      const typedNewValue = newValue as Mode;
      if (key === 'mode' && typedNewValue in ModeMap) {
        setTheme(typedNewValue);
      }
    };
    window.addEventListener('storage', handleStorageChange);
    return () => {
      window.removeEventListener('storage', handleStorageChange);
    };
  }, []);

  return <ThemeContext.Provider value={theme}>{children}</ThemeContext.Provider>;
};

export const useThemeMode = () => {
  const mode = useContext(ThemeContext);
  return mode;
};
