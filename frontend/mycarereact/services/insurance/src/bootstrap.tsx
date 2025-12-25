import { createRoot } from 'react-dom/client';
import { RouterProvider } from 'react-router-dom';
import { Provider } from 'react-redux';

import { router } from 'router/routerConfig';
import { store } from '@packages/shared/src/store';

import 'styles/global.scss';

console.log('Insurince service bootstrap');

const root = createRoot(document.getElementById('root'));
root.render(
  <Provider store={store}>
    <RouterProvider router={router} />
  </Provider>
);
