import { useQuery } from '@tanstack/react-query';
import { Loader } from 'components/UI/Loader';
import { PolicyCard } from './__components/PolicyCard';
import type { PolicyCardEntity } from './types';
import s from './Confirmed.module.css';

type Mock = {
  userId: number;
  id: number;
  title: string;
  body: string;
};

const mockState: PolicyCardEntity[] = [
  {
    type: 'DMS',
    policyId: 's9d8f7-sdc7s09df7-8979-ds8v97s9d87vs',
    policyDuration: '12.02.2023-11.02.2024',
    payload: {
      insuredPerson: 'Ivanov Ivan Ivanovich',
      rate: 'full',
    },
  },
  {
    type: 'apartment',
    policyId: 's9d8f7-sdc7s09df7-8979-ds8v97s9d87v3',
    policyDuration: '12.02.2023-11.02.2024',
    payload: {
      propertyAddress: 'Москва. ул Юбилейная, д6, кв. 8',
      insuredSum: 5e6,
    },
  },
  {
    type: 'travel',
    policyId: 's9d8f7-sdc7s09df7-8979-ds8v97s9d87vf',
    policyDuration: '12.02.2023-11.02.2024',
    payload: {
      insuredPeople: [
        'Ivanov Ivan Ivanovich',
        'Petrenko Petr Petrovich',
        'Ivanov Ivan Ivanovich',
        'Petrenko Petr Petrovich',
      ],
      rate: 'classic',
      insuredSum: 5e6,
    },
  },
  {
    type: 'DMS',
    policyId: 's9d8f7-sdc7s09df7-8979-ds8v97s9d87vh',
    policyDuration: '12.02.2023-11.02.2024',
    payload: {
      insuredPerson: 'Ivanov Ivan Ivanovich',
      rate: 'full',
    },
  },
  {
    type: 'apartment',
    policyId: 's9d8f7-sdc7s09df7-8979-ds8v97s9d87vg',
    policyDuration: '12.02.2023-11.02.2024',
    payload: {
      propertyAddress: 'Москва. ул Юбилейная, д6, кв. 8',
      insuredSum: 5e6,
    },
  },
  {
    type: 'travel',
    policyId: 's9d8f7-sdc7s09df7-8979-ds8v97s9d87vz',
    policyDuration: '12.02.2023-11.02.2024',
    payload: {
      insuredPeople: [
        'Ivanov Ivawdawdawdawdawdawdawdawdawdawdan Ivanovich',
        'Petrenko Petr Petrovich',
        'Ivanov Ivan Ivanovich',
        'Petrenko Petr Petrovich',
      ],
      rate: 'classic',
      insuredSum: 5e6,
    },
  },
];

export const Confirmed = () => {
  const { isPending, isError } = useQuery<Mock[]>({
    queryKey: ['confirmed'],
    queryFn: () => fetch('https://jsonplaceholder.typicode.com/posts').then((res) => res.json()),
  });

  if (isPending) {
    return <Loader />;
  }
  if (isError) {
    return 'Error...';
  }

  return (
    <main className={s.container}>
      {mockState.map((policy) => (
        <PolicyCard key={policy.policyId} policy={policy} />
      ))}
    </main>
  );
};
