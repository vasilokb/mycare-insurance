import { ThemeProvider, createTheme } from '@mui/material';
import { grey } from '@mui/material/colors';
import {
  type FC,
  type ReactElement,
  createContext,
  useContext,
  useEffect,
  useMemo,
  useState,
} from 'react';

interface Props extends React.PropsWithChildren {
  children: ReactElement;
}

export const ColorModeContext = createContext({ toggleColorMode: () => {} });

export const MaterialProvider: FC<Props> = ({ children }) => {
  const mode = useThemeMode();

  const theme = useMemo(
    () =>
      createTheme({
        typography: {
          fontFamily: 'Open Sans, sans-serif',
        },
        palette: {
          mode: mode,
          ...(mode === 'light'
            ? {
                primary: {
                  main: '#9c27b0',
                  light: '#ba68c8',
                  dark: '#7b1fa2',
                },
                divider: '#D8D8D8',
                text: {
                  primary: 'rgba(0, 0, 0, 0.87)',
                  secondary: grey[800],
                  info: '#9c27b0',
                  disabled: '#9C9BA0',
                },
                background: {
                  paper: '#e7e3f9',
                  default: '#fff',
                  box: '#f6f6f7',
                },
                error: {
                  main: '#d32f2f',
                },
                halfVisiblePaper: '#f8f4f8bd',
                decor: 'rgb(202, 72, 216)',
              }
            : {
                primary: {
                  main: 'rgb(236, 113, 250)',
                  light: 'rgb(236, 113, 250)',
                  dark: 'rgb(166, 12, 184)',
                  // main: 'rgb(192 234 255)',
                  // light: 'rgb(212, 241, 255)',
                  // dark: 'rgb(153, 221, 255)',
                },
                secondary: {
                  main: '#3de98a',
                  light: '#6de9a5',
                  dark: '#48be7d',
                },
                error: {
                  main: '#f76387',
                },
                divider: 'white',
                background: {
                  default: '#353358',
                  paper: '#595B82',
                  box: 'transparent',
                },
                text: {
                  primary: '#fff',
                  secondary: 'rgb(237, 237, 237)',
                  info: 'rgb(236, 113, 250)',
                  disabled: '#eeedf1',
                },
                halfVisiblePaper: '#353358ae',
                decor: 'rgb(202, 72, 216)',
              }),
        },
        components: {
          MuiOutlinedInput: {
            styleOverrides: {
              root: {
                borderRadius: 8,
                borderColor: mode === 'light' ? '#9c27b0' : 'rgb(236, 113, 250)',
              },
            },
          },
          MuiInputLabel: {
            styleOverrides: {
              root: { color: mode === 'light' ? '#9C9BA0' : 'rgb(237, 237, 237)' },
            },
          },
          MuiButton: {
            styleOverrides: { root: { textTransform: 'initial', borderRadius: 8 } },
          },
          MuiToggleButton: {
            styleOverrides: {
              root: {
                border: 'none',
                borderRadius: 12,
                textTransform: 'initial',
                padding: '10px 24px',
              },
            },
          },
          MuiCircularProgress: {
            styleOverrides: {
              circle: { strokeWidth: 2 },
            },
          },
        },
      }),
    [mode]
  );

  return <ThemeProvider theme={theme}>{children}</ThemeProvider>;
};

//

interface Props extends React.PropsWithChildren {
  children: ReactElement;
}

const ModeMap = {
  light: true,
  dark: true,
};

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
