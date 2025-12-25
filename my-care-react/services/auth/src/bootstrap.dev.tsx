import { createRoot } from 'react-dom/client';
import './index.scss';
import { App } from 'app/App';
import { Provider } from 'react-redux';

import { MaterialProvider, ModeProvider } from '@packages/shared/src/providers';
import { store } from '@packages/shared/src/store';
import { Suspense } from 'react';

const root = createRoot(document.getElementById('root'));
root.render(
  <Suspense fallback={<div>Loading</div>}>
    <Provider store={store}>
      <ModeProvider>
        <MaterialProvider>
          <App />
        </MaterialProvider>
      </ModeProvider>
    </Provider>
  </Suspense>
);
