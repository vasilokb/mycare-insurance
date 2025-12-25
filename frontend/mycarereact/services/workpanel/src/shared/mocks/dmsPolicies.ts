export type DmsStatus = 'active' | 'expired' | 'suspended';

export interface DmsPolicy {
  id: string;
  policyNumber: string;
  program: string;
  insuredPerson: string;
  policyHolder: string;
  validityStart: string;
  validityEnd: string;
  status: DmsStatus;
}

export const mockDmsPolicies: DmsPolicy[] = [
  {
    id: '1',
    policyNumber: 'PL-DMS-124090001',
    program: 'Базовая',
    insuredPerson: 'Иванова Анна Сергеевна',
    policyHolder: 'Иванова Анна Сергеевна',
    validityStart: '01.09.2024',
    validityEnd: '31.08.2025',
    status: 'active',
  },
  {
    id: '2',
    policyNumber: 'PL-DMS-224080002',
    program: 'Полная',
    insuredPerson: 'Петров Иван Иванович',
    policyHolder: 'Петрова Мария Сергеевна',
    validityStart: '15.08.2024',
    validityEnd: '14.08.2025',
    status: 'active',
  },
  {
    id: '3',
    policyNumber: 'PL-DMS-123110003',
    program: 'Базовая',
    insuredPerson: 'Сидоров Петр Петрович',
    policyHolder: 'Сидоров Петр Петрович',
    validityStart: '10.11.2023',
    validityEnd: '09.11.2024',
    status: 'expired',
  },
  {
    id: '4',
    policyNumber: 'PL-DMS-524070004',
    program: 'Семейная Премиум',
    insuredPerson: 'Козлова Мария Андреевна',
    policyHolder: 'Козлова Мария Андреевна',
    validityStart: '05.07.2024',
    validityEnd: '04.07.2025',
    status: 'suspended',
  },
  {
    id: '5',
    policyNumber: 'PL-DMS-124100005',
    program: 'Базовая',
    insuredPerson: 'Волков Дмитрий Сергеевич',
    policyHolder: 'Волков Дмитрий Сергеевич',
    validityStart: '20.06.2024',
    validityEnd: '19.06.2025',
    status: 'active',
  },
  {
    id: '6',
    policyNumber: 'PL-DMS-224090006',
    program: 'Полная',
    insuredPerson: 'Соколова Елена Владимировна',
    policyHolder: 'Соколова Елена Владимировна',
    validityStart: '12.05.2024',
    validityEnd: '11.05.2025',
    status: 'active',
  },
  {
    id: '7',
    policyNumber: 'PL-DMS-334050007',
    program: 'Максимум',
    insuredPerson: 'Алексеев Михаил Юрьевич',
    policyHolder: 'Алексеев Михаил Юрьевич',
    validityStart: '01.03.2024',
    validityEnd: '28.02.2025',
    status: 'suspended',
  },
  {
    id: '8',
    policyNumber: 'PL-DMS-554030008',
    program: 'Полная',
    insuredPerson: 'Кузнецова Ольга Викторовна',
    policyHolder: 'Кузнецова Ольга Викторовна',
    validityStart: '10.02.2024',
    validityEnd: '09.02.2025',
    status: 'active',
  },
  {
    id: '9',
    policyNumber: 'PL-DMS-664010009',
    program: 'Базовая',
    insuredPerson: 'Степанов Роман Алексеевич',
    policyHolder: 'Степанов Роман Алексеевич',
    validityStart: '15.12.2023',
    validityEnd: '14.12.2024',
    status: 'expired',
  },
  {
    id: '10',
    policyNumber: 'PL-DMS-774120010',
    program: 'Полная',
    insuredPerson: 'Жукова Татьяна Павловна',
    policyHolder: 'Жукова Татьяна Павловна',
    validityStart: '01.10.2024',
    validityEnd: '30.09.2025',
    status: 'active',
  },
];
