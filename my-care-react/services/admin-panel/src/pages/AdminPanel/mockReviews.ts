export interface Review {
  feedback_id: number;
  user_name: string;
  is_individual: boolean;
  publication_date: string;
  rating: number;
  text: string;
  ins_response?: string;
  status: 'new' | 'published' | 'blocked';
}

export const reviews: Review[] = [
  {
    feedback_id: 1,
    user_name: 'Пётр Петров',
    is_individual: true,
    publication_date: '2023-08-15',
    rating: 5,
    text: 'Отличный сервис! Очень доволен! Обслуживание на высшем уровне, все быстро и качественно.',
    status: 'published',
  },
  {
    feedback_id: 2,
    user_name: 'Пётр Петров',
    is_individual: true,
    publication_date: '2024-03-14',
    rating: 5,
    text: 'Превосходный сервис. Всё на высшем уровне. Особо хочется выделить службу поддержки, которая всегда готова помочь и ответить на любые вопросы. Продолжайте в том же духе, и у вас будет ещё больше довольных клиентов. Спасибо за ваше стремление к качеству и внимательное отношение к каждому покупателю. Буду рекомендовать вас всем своим знакомым.',
    ins_response:
      'Благодарим за ваш подробный отзыв! Нам очень приятно, что вы довольны нашим сервисом.',
    status: 'published',
  },
  {
    feedback_id: 3,
    user_name: 'Пётр Петров',
    is_individual: false,
    publication_date: '2024-06-13',
    rating: 5,
    text: 'Все понравилось.',
    status: 'new',
  },
  {
    feedback_id: 4,
    user_name: 'Анна Иванова',
    is_individual: true,
    publication_date: '2024-05-16',
    rating: 5,
    text: 'Сервис понравился!',
    ins_response: 'Спасибо за ваш отзыв, Анна! Мы рады, что вам понравился наш сервис.',
    status: 'published',
  },
  {
    feedback_id: 5,
    user_name: 'Сергей Петров',
    is_individual: true,
    publication_date: '2024-05-15',
    rating: 5,
    text: 'Все супер! Быстро и качественно. Рекомендую!',
    status: 'new',
  },
  {
    feedback_id: 6,
    user_name: 'Мария Сидорова',
    is_individual: true,
    publication_date: '2024-10-14',
    rating: 4,
    text: 'Хороший сервис, но есть над чем работать.',
    ins_response:
      'Спасибо за ваш отзыв, Мария. Мы учтем ваши замечания и будем работать над улучшением сервиса.',
    status: 'published',
  },
  {
    feedback_id: 7,
    user_name: 'Дмитрий Кузнецов',
    is_individual: true,
    publication_date: '2024-11-13',
    rating: 4,
    text: 'Хороший сервис, но можно улучшить поддержку клиентов.',
    status: 'new',
  },
  {
    feedback_id: 8,
    user_name: 'Ольга Новикова',
    is_individual: true,
    publication_date: '2024-06-12',
    rating: 5,
    text: 'Очень довольна! Все прошло идеально.',
    ins_response: 'Спасибо за ваш отзыв, Ольга! Мы рады, что все прошло идеально.',
    status: 'published',
  },
  {
    feedback_id: 9,
    user_name: 'Алексей Морозов',
    is_individual: true,
    publication_date: '2024-05-11',
    rating: 4,
    text: 'К сожалению, не все ожидания оправдались, но в целом все неплохо.',
    status: 'new',
  },
  {
    feedback_id: 10,
    user_name: 'Екатерина Федорова',
    is_individual: true,
    publication_date: '2024-05-10',
    rating: 5,
    text: 'Отличный сервис и качественный продукт!',
    ins_response:
      'Спасибо за ваш отзыв, Екатерина! Мы рады, что вам понравился наш сервис и продукт.',
    status: 'published',
  },
  {
    feedback_id: 11,
    user_name: 'Владимир Смирнов',
    is_individual: true,
    publication_date: '2024-05-09',
    rating: 4,
    text: 'В целом неплохо. Но есть еще над чем работать.',
    status: 'blocked',
  },
  {
    feedback_id: 12,
    user_name: 'Наталья Коваленко',
    is_individual: true,
    publication_date: '2024-05-08',
    rating: 5,
    text: 'Очень понравился сервис!',
    status: 'new',
  },
  {
    feedback_id: 13,
    user_name: 'Мария Сидорова',
    is_individual: true,
    publication_date: '2024-05-14',
    rating: 4,
    text: 'Хороший сервис, но есть над чем работать.',
    ins_response:
      'Спасибо за ваш отзыв, Мария. Мы учтем ваши замечания и будем работать над улучшением сервиса.',
    status: 'published',
  },
  {
    feedback_id: 14,
    user_name: 'Мария Сидорова',
    is_individual: true,
    publication_date: '2024-05-14',
    rating: 4,
    text: 'Хороший сервис, но есть над чем работать.',
    ins_response:
      'Спасибо за ваш отзыв, Мария. Мы учтем ваши замечания и будем работать над улучшением сервиса.',
    status: 'published',
  },
  {
    feedback_id: 15,
    user_name: 'Мария Сидорова',
    is_individual: true,
    publication_date: '2024-05-14',
    rating: 4,
    text: 'Хороший сервис, но есть над чем работать.',
    ins_response:
      'Спасибо за ваш отзыв, Мария. Мы учтем ваши замечания и будем работать над улучшением сервиса.',
    status: 'published',
  },
  {
    feedback_id: 16,
    user_name: 'Мария Сидорова',
    is_individual: true,
    publication_date: '2024-05-14',
    rating: 4,
    text: 'Хороший сервис, но есть над чем работать.',
    ins_response:
      'Спасибо за ваш отзыв, Мария. Мы учтем ваши замечания и будем работать над улучшением сервиса.',
    status: 'published',
  },
  {
    feedback_id: 17,
    user_name: 'Мария Сидорова',
    is_individual: true,
    publication_date: '2024-05-14',
    rating: 4,
    text: 'Хороший сервис, но есть над чем работать.',
    ins_response:
      'Спасибо за ваш отзыв, Мария. Мы учтем ваши замечания и будем работать над улучшением сервиса.',
    status: 'published',
  },
  {
    feedback_id: 18,
    user_name: 'Мария Сидорова',
    is_individual: true,
    publication_date: '2024-05-14',
    rating: 4,
    text: 'Хороший сервис, но есть над чем работать.',
    ins_response:
      'Спасибо за ваш отзыв, Мария. Мы учтем ваши замечания и будем работать над улучшением сервиса.',
    status: 'published',
  },
  {
    feedback_id: 19,
    user_name: 'Мария Сидорова',
    is_individual: true,
    publication_date: '2024-11-04',
    rating: 4,
    text: 'Хороший сервис, но есть над чем работать.',
    status: 'new',
  },
  {
    feedback_id: 20,
    user_name: 'Мария Сидорова',
    is_individual: true,
    publication_date: '2024-11-14',
    rating: 4,
    text: 'Хороший сервис, но есть над чем работать.',
    ins_response:
      'Спасибо за ваш отзыв, Мария. Мы учтем ваши замечания и будем работать над улучшением сервиса.',
    status: 'published',
  },
  {
    feedback_id: 21,
    user_name: 'Мария Сидорова',
    is_individual: true,
    publication_date: '2024-11-24',
    rating: 4,
    text: 'Хороший сервис, но есть над чем работать.',
    ins_response:
      'Спасибо за ваш отзыв, Мария. Мы учтем ваши замечания и будем работать над улучшением сервиса.',
    status: 'published',
  },
  {
    feedback_id: 22,
    user_name: 'Мария Сидорова',
    is_individual: true,
    publication_date: '2024-11-04',
    rating: 4,
    text: 'Хороший сервис, но есть над чем работать.',
    status: 'published',
  },
  {
    feedback_id: 23,
    user_name: 'Владимир Смирнов',
    is_individual: true,
    publication_date: '2024-10-09',
    rating: 4,
    text: 'В целом неплохо. Но есть еще над чем работать.',
    status: 'blocked',
  },
  {
    feedback_id: 24,
    user_name: 'Владимир Смирнов',
    is_individual: true,
    publication_date: '2024-11-09',
    rating: 4,
    text: 'В целом неплохо. Но есть еще над чем работать.',
    status: 'blocked',
  },
];

sessionStorage.setItem('server', JSON.stringify(reviews));

export const addAnswerisBlokced = (
  data: Review[],
  id: number,
  responseTexts: { [key: number]: string }
) => {
  const obj = data.find((review) => review.feedback_id === id);
  const arr = data.filter((review) => review.feedback_id !== id);
  sessionStorage.setItem(
    'server',
    JSON.stringify([...arr, { ...obj, ins_response: responseTexts[id] }])
  );
};
export const PublicisBloced = (data: Review[], id: number) => {
  const obj = data.find((review) => review.feedback_id === id);
  const arr = data.filter((review) => review.feedback_id !== id);
  sessionStorage.setItem('server', JSON.stringify([...arr, { ...obj, status: 'published' }]));
};
