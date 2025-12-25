import { StrictMode } from 'react';
import { App } from 'app';
import { createRoot } from 'react-dom/client';
import { Provider } from 'react-redux';

import { store } from '@packages/shared/src/store';

const root = createRoot(document.getElementById('root'));
root.render(
  <StrictMode>
    <Provider store={store}>
      <App />
    </Provider>
  </StrictMode>
);
