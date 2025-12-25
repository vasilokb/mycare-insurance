import { Loader } from 'components/UI/Loader';
import { ApplicationCard } from 'pages/Policies/__components/Applications/__components/ApplicationCard';
import { ApplicationCardEntity } from 'pages/Policies/__components/Applications/types';
import { useQuery } from '@tanstack/react-query';
import s from 'pages/Policies/__components/Applications/Applications.module.css';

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
    applicationDate: '11.02.2024',
    status: 'pending',
    payload: {
      insuredPerson: 'Ivanov Ivan Ivanovich',
      rate: 'full',
    },
  },
  {
    type: 'apartment',
    applicationId: 's9d8f7-sdc7s09df7-8979-ds8v97s9d87v3',
    applicationDate: '12.02.2023',
    status: 'rejected',
    payload: {
      propertyAddress: 'Москва. ул Юбилейная, д6, кв. 8',
      insuredSum: 5e6,
    },
  },
  {
    type: 'travel',
    applicationId: 's9d8f7-sdc7s09df7-8979-ds8v97s9d87vf',
    applicationDate: '16.02.2023',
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
];

export const ProfilePayments = () => {
  const { isPending, isError } = useQuery<Mock[]>({
    queryKey: ['payments'],
    queryFn: () => fetch('https://jsonplaceholder.typicode.com/posts').then((res) => res.json()),
  });
  const applications = [...mockState].sort((a, b) => {
    const dateA = a.applicationDate.split('.').reverse().join('-');
    const dateB = b.applicationDate.split('.').reverse().join('-');

    return new Date(dateB) - new Date(dateA); // Сравниваем по убыванию
  });

  if (isPending) {
    return <Loader />;
  }
  if (isError) {
    return 'Error...';
  }

  return (
    <div style={{ display: 'flex', flexDirection: 'column', gap: '20px' }}>
      <main className={s.container}>
        {applications.map((application) => (
          <ApplicationCard key={application.applicationId} application={application} />
        ))}
      </main>
    </div>
  );
};
