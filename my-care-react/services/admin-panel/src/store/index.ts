import { configureStore } from '@reduxjs/toolkit';
import { adminPanelmiddleware, adminPanelreducer } from 'redux/store';

export const store = configureStore({
  reducer: {
    ...adminPanelreducer,
  },

  middleware: (getDefaultMiddleware) => getDefaultMiddleware().concat(...adminPanelmiddleware),
});
