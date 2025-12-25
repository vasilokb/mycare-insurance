import { useQuery } from '@tanstack/react-query';
import { Loader } from 'components/UI/Loader';
import { DetailsBlock } from './__components/DetailsBlock';
import { ActionBlock } from './__components/ActionBlock';
import s from './Details.module.css';
import { InfoBlock } from './__components/InfoBlock';
import { createContext } from 'react';

const MOCK_DATA = {
  type: 'DMS',
  status: 'pending',
  response: 'Заявление находится в обработке',
  policyNumber: '54323',
  policyDate: '20.05.2024',
  insured: {
    ФИО: 'Иванов Иван Иванович',
    'Дата рождения': '12.12.2000',
    Пол: 'мужчина',
    'Серия и номер паспорта': '3310 242898',
  },
  holder: {
    ФИО: 'Иванов Иван Иванович',
    'Дата рождения': '12.12.2000',
    Пол: 'мужчина',
    'Серия и номер паспорта': '3310 242898',
  },
  conditions: {
    'Период страхования': '24.05.2024 - 24.05.2025',
    'Частота выплат': 'раз в 3 месяца',
    'Застрахованная сумма': '500 000 руб',
    Стоимость: '45 000 руб',
  },
};

export const DetailsContext = createContext<typeof MOCK_DATA>(MOCK_DATA);

export const Details = () => {
  // TODO Get Policy/Application id from URL
  const { isPending, isError } = useQuery<typeof MOCK_DATA>({
    queryKey: ['details'],
    queryFn: () => fetch('https://jsonplaceholder.typicode.com/posts/1').then((res) => res.json()),
  });

  if (isPending) {
    return <Loader />;
  }
  if (isError) {
    return 'Error...';
  }
  return (
    <DetailsContext.Provider value={MOCK_DATA}>
      <div className={s.container}>
        <InfoBlock />
        <main className={s.main}>
          <DetailsBlock header="Объект страхования" entries={Object.entries(MOCK_DATA.insured)} />
          <DetailsBlock header="Страхующий" entries={Object.entries(MOCK_DATA.holder)} />
          <DetailsBlock header="Условия" entries={Object.entries(MOCK_DATA.conditions)} />
        </main>
        <ActionBlock />
      </div>
    </DetailsContext.Provider>
  );
};
