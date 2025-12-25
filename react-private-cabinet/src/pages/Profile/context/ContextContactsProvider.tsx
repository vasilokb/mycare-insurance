import { type ReactNode, useState } from 'react';
import { ContextContacts } from 'pages/Profile/context/ContextContacts';

type Props = {
  children: ReactNode;
};

export const ContextContactsProvider = ({ children }: Props) => {
  const [phone, setUserPhone] = useState([]);

  const setPhone = (phone) => {
    setUserPhone(phone);
  };

  const value = {
    phone,
    setPhone,
  };

  return <ContextContacts.Provider value={value}>{children}</ContextContacts.Provider>;
};
