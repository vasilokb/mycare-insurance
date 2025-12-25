import { FC } from 'react';
import { RouterProvider } from 'react-router-dom';
import { router } from 'router/routerConfig';

export const App: FC = () => {
  return <RouterProvider router={router} />;
};
