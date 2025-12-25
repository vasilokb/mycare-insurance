import { createContext } from 'react';

const initialContext = {
  phone: [],
  setPhone: () => {},
};

export const ContextContacts = createContext(initialContext);
