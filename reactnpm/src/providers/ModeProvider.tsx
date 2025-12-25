import React, { createContext, FC, ReactElement, useContext, useEffect, useState } from 'react';

const ModeMap = {
  light: true,
  dark: true,
};

interface Props extends React.PropsWithChildren {
  children: ReactElement | ReactElement[];
}

type Mode = keyof typeof ModeMap;

export const ThemeContext = createContext<Mode>('light');

const storagedMode = localStorage.getItem('mode') as Mode;
const defaultMode = storagedMode in ModeMap ? storagedMode : 'light';


const ModeProvider: FC<Props> = ({ children }) => {
  const [theme, setTheme] = useState<Mode>(defaultMode);

  useEffect(() => {
    const onStorageChange = (e: StorageEvent) => {
      const { key, newValue } = e;
      const typedNewValue = newValue as Mode;
      if (key === 'mode' && typedNewValue in ModeMap) {
        setTheme(typedNewValue);
      }
    };

    window.addEventListener('storage', onStorageChange);
    return () => {
      window.removeEventListener('storage', onStorageChange);
    };
  }, []);

  return <ThemeContext.Provider value={theme}>{children}</ThemeContext.Provider>;
};

export default ModeProvider