import { useQuery } from '@tanstack/react-query';
import s from './styles/ProfileForm.module.css';
import { ProfileBlock } from 'pages/Profile/components/legal/ProfileBlock';
import { Loader } from 'components/UI/Loader';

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
  userAddress: {
    addressRegister: 'г. Ростов-на-Дону ул. Текучева 243',
    addressLiving: 'г. Таганрог ул. Промышленная 12',
  },
  userContacts: {
    email: 'JpKQ0@example.com',
    phones: [
      { id: 'f86b8b84-09b5-4ab4-8526', ptype: 'fax', phone: '1234567890' },
      { id: 'f86b8b84-09b5-4ab4-0000', ptype: 'mob', phone: '1234567890' },
    ],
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
      phones: [
        { type: 'fax', phone: '+7(918)592-27-42' },
        { type: 'mob', phone: '+7(918)592-27-42' },
        { type: 'home', phone: '+7(918)592-27-42' },
        { type: 'work', phone: '+7(918)592-27-42' },
      ],
    },
  },
};

export const ProfileForm = () => {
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
      <ProfileBlock type="userPersonal" />
      <ProfileBlock type="document" data={MOCK_DATA.document} />
      <ProfileBlock type="address" />
      <ProfileBlock type="contacts" data={MOCK_DATA.company.contacts} />
    </section>
  );
};
