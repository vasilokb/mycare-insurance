import { type FC, type ReactElement, createContext, useMemo } from 'react';
import { PaletteOptions, ThemeProvider, createTheme } from '@mui/material';
import { grey } from '@mui/material/colors';

import { useThemeMode } from './ModeProvider';

interface Props extends React.PropsWithChildren {
  children: ReactElement | ReactElement[];
}

export const ColorModeContext = createContext({ toggleColorMode: () => {} });

export const MaterialProvider: FC<Props> = ({ children }) => {
  const { mode } = useThemeMode();

  const theme = useMemo(
    () =>
      createTheme({
        typography: {
          fontFamily: 'Open Sans, sans-serif',
        },
        palette: {
          mode: mode,
          ...((mode === 'light'
            ? ({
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
                  paper: '#f6f6f7',
                  box: '#f6f6f7',
                  default: '#fff',
                  secondary: '#e7e3f9',
                },
                error: {
                  main: '#d32f2f',
                },
                halfVisiblePaper: '#f8f4f8bd',
                decor: 'rgb(202, 72, 216)',
                status: {
                  pending: '#2097cd',
                  rejected: '#b30352',
                  approved: '#13ca56',
                  cancelled: '#5f5959',
                },
                statusBg: {
                  pending: 'rgb(229, 246, 253)',
                  rejected: 'rgb(251, 238, 238)',
                  approved: 'rgb(237, 247, 237)',
                  cancelled: 'rgb(255, 244, 229)',
                },
              } as PaletteOptions)
            : {
                primary: {
                  main: 'rgb(236, 113, 250)',
                  light: 'rgb(236, 113, 250)',
                  dark: 'rgb(166, 12, 184)',
                },
                secondary: {
                  main: '#3de98a',
                  light: '#6de9a5',
                  dark: '#48be7d',
                },
                error: {
                  main: '#f76387',
                },
                divider: '#fff',
                background: {
                  default: '#353358',
                  paper: '#595B82',
                  secondary: '#595B82',
                  box: 'transparent',
                },
                text: {
                  primary: '#eee',
                  secondary: 'rgb(237, 237, 237)',
                  info: 'rgb(236, 113, 250)',
                  disabled: '#eeedf1',
                },
                halfVisiblePaper: '#353358ae',
                decor: 'rgb(202, 72, 216)',
                status: {
                  pending: '#2097cd',
                  rejected: '#b30352',
                  approved: '#13ca56',
                  cancelled: '#5f5959',
                },
                statusBg: {
                  pending: 'rgb(40 106 171 / 50%)',
                  rejected: 'rgb(210 46 46 / 50%)',
                  approved: 'rgb(38 183 38 / 50%)',
                  cancelled: 'rgb(255, 244, 229)',
                },
              }) as PaletteOptions),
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
              root: {
                color: mode === 'light' ? '#9C9BA0' : 'rgb(237, 237, 237)',
              },
            },
          },
          MuiButton: {
            styleOverrides: {
              root: { textTransform: 'initial', borderRadius: 8 },
              contained: { color: '#eeeeee' },
            },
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
          MuiSkeleton: {
            styleOverrides: {
              wave: {
                ':after': {
                  background:
                    'linear-gradient(90deg,transparent,rgba(255, 255, 255, 0.7),transparent)',
                },
              },
              root: { transform: 'scale(1)' },
            },
          },
        },
      }),
    [mode]
  );

  return <ThemeProvider theme={theme}>{children}</ThemeProvider>;
};
