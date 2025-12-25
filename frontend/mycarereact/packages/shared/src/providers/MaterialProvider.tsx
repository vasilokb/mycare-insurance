import { type FC, type ReactElement, createContext, useMemo } from 'react';
import { PaletteOptions, ThemeProvider, createTheme } from '@mui/material';
import { grey } from '@mui/material/colors';

import { useThemeMode } from './ModeProvider';

declare module '@mui/material/styles' {
  interface TypographyVariants {
    h3_host: React.CSSProperties;
    h5_host: React.CSSProperties;
    h6_host: React.CSSProperties;
    h7_host: React.CSSProperties;
    h4_host: React.CSSProperties;
  }

  interface TypographyVariantsOptions {
    h3_host: React.CSSProperties;
    h5_host: React.CSSProperties;
    h6_host: React.CSSProperties;
    h7_host: React.CSSProperties;
    h4_host: React.CSSProperties;
  }
}

declare module '@mui/material/Typography' {
  interface TypographyPropsVariantOverrides {
    h3_host: true;
    h5_host: true;
    h6_host: true;
    h7_host: true;
    h4_host: true;
  }
}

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
          fontFamily: 'Montserrat, sans-serif',
          h3_host: {
            fontFamily: 'Montserrat, sans-serif',
            background: mode === 'light' ? `linear-gradient(90deg, #A333B4, #560F8F)` : grey[200],
            color: mode === 'light' ? 'transparent' : grey[200],
            WebkitBackgroundClip: 'text',
            WebkitTextFillColor: 'transparent',
            fontWeight: '600',
            fontSize: '48px',
            letterSpacing: '1px',
          },
          h5_host: {
            fontFamily: 'Montserrat, sans-serif',
            fontWeight: '500',
            fontSize: '24px',
            letterSpacing: '1px',
          },
          h6_host: {
            fontFamily: 'Montserrat, sans-serif',
            fontWeight: '600',
            fontSize: '20px',
            letterSpacing: '1px',
          },
          h7_host: {
            fontFamily: 'Montserrat, sans-serif',
            fontWeight: '600',
            fontSize: '18px',
            letterSpacing: '1px',
          },
          h4_host: {
            fontFamily: 'Inter, sans-serif',
            fontWeight: '600',
            fontSize: '36px',
          },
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
                  always_black: '000000',
                  h5_color: '#A333B4',
                  body1_color: '#272B2F',
                  header_color: '#757575',
                },
                background: {
                  paper: '#fff',
                  box: '#f6f6f7',
                  default: '#f6f6f7',
                  secondary: '#e7e3f9',
                  host_background: '#fff',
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
                  host_background: '#353358',
                },
                text: {
                  primary: '#eeeeee',
                  secondary: 'rgb(237, 237, 237)',
                  info: 'rgb(236, 113, 250)',
                  disabled: '#eeedf1',
                  h5_color: grey[200],
                  body1_color: grey[200],
                  header_color: ' #eeeeee',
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
          MuiAccordion: {
            styleOverrides: {
              root: {
                backgroundColor: mode === 'light' ? '#ffffff' : '#353358',
                boxShadow: 'none',
                borderBottom: '1px solid #DFE2EB',
                fontSize: '20px',
                '&:before': {
                  display: 'none',
                },
              },
            },
          },
          MuiAccordionSummary: {
            styleOverrides: {
              root: {
                backgroundColor: mode === 'light' ? '#ffffff' : '#353358',
                padding: '6px 0',
              },
            },
          },
          MuiAccordionDetails: {
            styleOverrides: {
              root: {
                backgroundColor: mode === 'light' ? '#ffffff' : '#353358',
                padding: '6px 0',
              },
            },
          },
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
              contained: {
                backgroundColor: mode === 'light' ? '#A333B4' : 'rgb(236, 113, 250)',
                color: '#ffffff',
                '&:hover': {
                  backgroundColor: mode === 'light' ? '#A333B4' : 'rgb(236, 113, 250)',
                },
              },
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
          MuiTypography: {
            defaultProps: { color: 'text.primary' },
          },
        },
      }),
    [mode]
  );

  return <ThemeProvider theme={theme}>{children}</ThemeProvider>;
};
