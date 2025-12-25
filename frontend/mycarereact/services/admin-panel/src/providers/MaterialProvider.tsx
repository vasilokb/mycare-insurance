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
                secondary: {
                  main: '#3de98a',
                  light: '#6de9a5',
                  dark: '#48be7d',
                },
                divider: grey[500],
                text: {
                  primary: 'rgba(0, 0, 0, 0.87)',
                  secondary: grey[800],
                },
                background: {
                  paper: '#f8f4f8',
                  default: '#ebe8ee',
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
                },
                text: {
                  primary: '#fff',
                  secondary: 'rgb(237, 237, 237)',
                },
                halfVisiblePaper: '#353358ae',
                decor: 'rgb(202, 72, 216)',
              }),
        },
      }),
    [mode]
  );

  return <ThemeProvider theme={theme}>{children}</ThemeProvider>;
};
