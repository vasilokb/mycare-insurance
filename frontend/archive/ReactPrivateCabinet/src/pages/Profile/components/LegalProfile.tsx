import { useQuery } from '@tanstack/react-query';
import { Loader } from 'components/UI/Loader';
import { ProfileBlock } from './legal/ProfileBlock';

import s from './styles/legalProfile.module.css';

export const MOCK_DATA = {
  personal: {
    firstName: 'Иван',
    lastName: 'Иванов',
    middleName: 'Иванович',
    birthDate: '01.01.2000',
    role: 'Менеджер',
  },
  document: {
    documentSeries: '1234',
    documentNumber: '123456',
    gender: 'мужской',
    issuedBy: 'МВД РФ',
    issuedDate: '01.01.2021',
    expirationDate: '01.01.2022',
  },
  basis: {
    type: 'тип документа',
    number: 'номер документа',
    dateStart: 'дата начала документа',
    dateEnd: 'дата конца документа',
  },
  company: {
    data: {
      fullName: 'ООО "Автостоянка"',
      inn: '1234567890',
      kpp: '123456789',
      ogrn: '1234567890123',
      bank: 'Супер крутой банк',
      accountNumber: '1234567890',
      address: 'г. Москва, ул. Пушкина, д. 17', // ? он тут нужен?
    },
    address: {
      country: 'Россия',
      region: 'Московская область',
      district: 'Московский район',
      locality: 'Москва',
      street: 'ул. Пушкина',
      house: '17',
      entrance: '1',
      officeNumber: '105',
    },
    contacts: {
      email: 'JpKQ0@example.com',
      numbers: [
        { type: 'fax', number: '1234567890' },
        { type: 'mobile', number: '1234567890' },
        { type: 'home', number: '1234567890' },
        { type: 'work', number: '1234567890' },
      ],
    },
  },
};

export const LegalProfile = () => {
  const { isLoading, isError } = useQuery({
    queryKey: ['legalProfile'],
    queryFn: () => fetch('https://jsonplaceholder.typicode.com/users').then((res) => res.json()),
  });

  if (isLoading) {
    <Loader />;
  }

  if (isError) {
    <div>Что-то пошло не так</div>;
  }
  return (
    <section className={s.section}>
      <ProfileBlock type="legalPersonal" data={MOCK_DATA.personal} />
      <ProfileBlock type="document" />
      <ProfileBlock type="basis" />
      <ProfileBlock type="company" />
      <ProfileBlock type="contacts" />
    </section>
  );
};
