import { RouterProvider } from 'react-router-dom';
import { Provider } from 'react-redux';
import { ThemeProvider, createTheme, useTheme } from '@mui/material';
import { FC, PropsWithChildren, useMemo } from 'react';
import { router } from '../router/routerConfig';
import { MaterialProvider, ModeProvider } from '@packages/shared/src/providers';
import { store } from '@packages/shared/src/store';

const App = () => {
  return (
    <Provider store={store}>
      <ModeProvider>
        <MaterialProvider>
          <TypographyOverride>
            <RouterProvider router={router} />
          </TypographyOverride>
        </MaterialProvider>
      </ModeProvider>
    </Provider>
  );
};

export default App;

const TypographyOverride: FC<PropsWithChildren> = ({ children }) => {
  const outerTheme = useTheme();
  const merged = useMemo(
    () => createTheme(outerTheme, { typography: { fontFamily: 'Open Sans, sans-serif' } }),
    [outerTheme]
  );
  return <ThemeProvider theme={merged}>{children}</ThemeProvider>;
};
