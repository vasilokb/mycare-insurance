import { ThemeProvider } from '@emotion/react';
import { createContext, FC, ReactElement, useMemo } from 'react';
import { createTheme } from '@mui/material';
import { grey } from '@mui/material/colors';
import { useThemeMode } from './ModeProvider';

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
                divider: 'rgba(0, 0, 0, 0.12)',
                text: {
                  primary: 'rgba(0, 0, 0, 0.87)',
                  secondary: grey[700],
                },
                background: {
                  paper: '#f8f4f8',
                  default: '#ebe8ee',
                },
                headerBg: '#fdfdfd',
                hoverPaper: '#dededed0',
                halfVisiblePaper: '#f8f4f8bd',
              }
            : {
                primary: {
                  main: 'rgb(236, 113, 250)',
                  light: 'rgb(236, 113, 250)',
                  dark: 'rgb(166, 12, 184)',
                },
                divider: 'rgba(253, 253, 253, 0.425)',
                background: {
                  default: '#353358',
                  paper: '#595B82',
                },
                text: {
                  primary: '#fff',
                  secondary: 'rgba(219, 219, 219, 0.942)',
                },
                headerBg: '#272845',
                halfVisiblePaper: '#353358ae',
                hoverPaper: '#7072a4d2',
              }),
        },
      }),
    [mode]
  );

  return <ThemeProvider theme={theme}>{children}</ThemeProvider>;
};
