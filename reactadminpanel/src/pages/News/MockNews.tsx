export interface News {
  id: string;
  user: object;
  title: string;
  publication_datetime: string;
  update_datetime?: string;
  data: string;
}
export const news: News[] = [
  {
    id: '1',
    user: {
      firstName: 'Irina',
      lastName: 'Fedorova',
    },
    title:
      'Обвал всего! Обвал всего! Обвал всего! Обвал всего! Обвал всего! Обвал всего! Обвал всего! ' +
      'Обвал всего! Обвал всего! Обвал всего! Обвал всего! ',
    publication_datetime: '2023-05-15',
    update_datetime: '2024-09-09',
    data: 'Вчера все было хорошо, сейчас плохо. Спасите!',
  },
  {
    id: '2',
    user: {
      firstName: 'Vasya',
      lastName: 'Ivanov',
    },
    title: 'Все хорошо',
    publication_datetime: '2023-05-15',
    data: 'Вчера все было хорошо, сейчас плохо. Спасите!',
  },
];
