import { useQuery } from '@tanstack/react-query';
import { Loader } from 'components/UI/Loader';
import type { SelectChangeEvent } from '@mui/material';
import { ApplicationCard } from './__components/ApplicationCard';
import { ApplicationFilter } from './__components/ApplicationFilter';
import { useCallback, useState } from 'react';
import type { ApplicationCardEntity } from './types';
import s from './Applications.module.css';

type Mock = {
  userId: number;
  id: number;
  title: string;
  body: string;
};

const mockState: ApplicationCardEntity[] = [
  {
    type: 'DMS',
    applicationId: 's9d8f7-sdc7s09df7-8979-ds8v97s9d87vs',
    applicationDate: '12.02.2023-11.02.2024',
    status: 'pending',
    payload: {
      insuredPerson: 'Ivanov Ivan Ivanovich',
      rate: 'full',
    },
  },
  {
    type: 'apartment',
    applicationId: 's9d8f7-sdc7s09df7-8979-ds8v97s9d87v3',
    applicationDate: '12.02.2023-11.02.2024',
    status: 'rejected',
    payload: {
      propertyAddress: 'Москва. ул Юбилейная, д6, кв. 8',
      insuredSum: 5e6,
    },
  },
  {
    type: 'travel',
    applicationId: 's9d8f7-sdc7s09df7-8979-ds8v97s9d87vf',
    applicationDate: '12.02.2023-11.02.2024',
    status: 'accepted',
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
    applicationId: 's9d8f7-sdc7s09df7-8979-ds8v97s9d87vh',
    applicationDate: '12.02.2023-11.02.2024',
    status: 'pending',
    payload: {
      insuredPerson: 'Ivanov Ivan Ivanovich',
      rate: 'full',
    },
  },
  {
    type: 'apartment',
    applicationId: 's9d8f7-sdc7s09df7-8979-ds8v97s9d87vg',
    applicationDate: '12.02.2023-11.02.2024',
    status: 'pending',
    payload: {
      propertyAddress: 'Москва. ул Юбилейная, д6, кв. 8',
      insuredSum: 5e6,
    },
  },
  {
    type: 'travel',
    applicationId: 's9d8f7-sdc7s09df7-8979-ds8v97s9d87vz',
    applicationDate: '12.02.2023-11.02.2024',
    status: 'pending',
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

export const Applications = () => {
  const { isPending, isError } = useQuery<Mock[]>({
    queryKey: ['confirmed'],
    queryFn: () => fetch('https://jsonplaceholder.typicode.com/posts').then((res) => res.json()),
  });
  const [productValue, setProductValue] = useState('all');
  const [statusValue, setStatusValue] = useState('all');
  // TODO упростить или просто вынести в кастомный хук
  const getFilteredApplications = useCallback(() => {
    let applications = [...mockState];
    if (productValue === 'health') {
      applications = applications.filter((app) => ['DMS'].includes(app.type));
    }
    if (productValue === 'travel') {
      applications = applications.filter((app) => ['travel'].includes(app.type));
    }
    if (productValue === 'property') {
      applications = applications.filter((app) => ['apartment'].includes(app.type));
    }
    if (statusValue !== 'all') {
      applications = applications.filter((app) => app.status === statusValue);
    }
    return applications;
  }, [productValue, statusValue]);

  if (isPending) {
    return <Loader />;
  }
  if (isError) {
    return 'Error...';
  }

  const handleChange = (e: SelectChangeEvent) => {
    if (e.target.name === 'product') setProductValue(e.target.value);
    if (e.target.name === 'status') setStatusValue(e.target.value);
  };
  return (
    <div style={{ display: 'flex', flexDirection: 'column', gap: '20px' }}>
      <ApplicationFilter
        productValue={productValue}
        statusValue={statusValue}
        onChange={handleChange}
      />
      <main className={s.container}>
        {getFilteredApplications().map((application) => (
          <ApplicationCard key={application.applicationId} application={application} />
        ))}
      </main>
    </div>
  );
};
