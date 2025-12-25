import { TTableData } from 'pages/Contracts/types/types';

export const tableData: TTableData[] = [
  {
    id: 890,
    type: 'block',
    startDate: '2023.05.09',
    user: {
      firstName: 'Василий',
      lastName: 'Иванов',
    },
    moderator: {
      firstName: 'Иван',
      lastName: 'Иванов',
    },
    endDate: '2026.05.09',
  },
  {
    id: 895,
    type: 'block',
    startDate: '2023.05.09',
    user: {
      firstName: 'Иван',
      lastName: 'Петров',
    },
    moderator: {
      firstName: 'Мария',
      lastName: 'Сорокина',
    },
    endDate: '2026.05.09',
  },
  {
    id: 900,
    type: 'block',
    startDate: '2023.05.09',
    user: {
      firstName: 'Василий',
      lastName: 'Петров',
    },
    moderator: {
      firstName: 'Иван',
      lastName: 'Гончаров',
    },
    endDate: '2026.05.09',
  },
  {
    id: 901,
    type: 'block',
    startDate: '2024.05.09',
    user: {
      firstName: 'Петр',
      lastName: 'Сидоров',
    },
    moderator: {
      firstName: 'Мария',
      lastName: 'Егорова',
    },
    endDate: '2027.05.09',
  },
  {
    id: 890,
    type: 'block',
    startDate: '2023.05.09',
    user: {
      firstName: 'Василий',
      lastName: 'Иванов',
    },
    moderator: {
      firstName: 'Иван',
      lastName: 'Иванов',
    },
    endDate: '2026.05.09',
  },
];

export const columns: string[] = ['id', 'type', 'startDate', 'user', 'moderator', 'endDate'];
