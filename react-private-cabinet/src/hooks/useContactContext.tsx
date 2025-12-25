import { useContext } from 'react';
import { ContextContacts } from 'pages/Profile/context/ContextContacts';

export const useContactContext = () => useContext(ContextContacts);
