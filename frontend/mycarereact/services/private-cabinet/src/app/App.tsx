import { FC } from 'react';

import { RouterProvider } from 'react-router-dom';

import { router } from 'app/routerConfig';
import { MaterialProvider, ModeProvider } from 'shared/providers';

import './privateCabinetApp.scss';

export const App: FC = () => {
  return (
    <ModeProvider>
      <MaterialProvider>
        <RouterProvider router={router} />
      </MaterialProvider>
    </ModeProvider>
  );
};
