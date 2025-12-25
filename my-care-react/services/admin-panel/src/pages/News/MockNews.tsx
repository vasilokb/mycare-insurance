export interface Draft {
  news_id: string;
  insurance_specialist_id: string;
  publication_datetime: string;
  title: string;
  text: string;
  status: string;
  file?: unknown;
}

export interface News {
  news_id: string;
  insurance_specialist_id: string;
  publication_datetime: string;
  title: string;
  text: string;
  status: string;
  file?: unknown;
}
export const news: News[] = [
  {
    news_id: 'd',
    insurance_specialist_id: 'id123',
    publication_datetime: '01-06-2024 11:43:15',
    title: 'Объём страховых премий',
    text: 'Компания My Care увеличила объём страховых премий на 39% в 1 квартале 2024 года',
    status: 'DRAFTED',
    file: 'image',
  },
];

export const drafts: Draft[] = [
  {
    news_id: 'd',
    insurance_specialist_id: 'id123',
    publication_datetime: '01-06-2024 11:43:15',
    title: 'Объём страховых премий',
    text: 'Компания My Care увеличила объём страховых премий на 39% в 1 квартале 2024 года',
    status: 'DRAFTED',
    file: 'image',
  },
  {
    news_id: 'd222',
    insurance_specialist_id: 'id123',
    publication_datetime: 'Sat Dec 21 2024 00:00:00 GMT+0400 (GMT+04:00)',
    title: 'Tes1',
    text: 'Компания My Care увеличила объём страховых премий на 39% в 1 квартале 2024 года',
    status: 'DRAFTED',
    file: 'image',
  },
  {
    news_id: 'd333',
    insurance_specialist_id: 'id123',
    publication_datetime: 'Sat Jul 17 2024 00:00:00 GMT+0400 (GMT+04:00)',
    title: 'Test2',
    text: 'Компания My Care увеличила объём страховых премий на 39% в 1 квартале 2024 года',
    status: 'DRAFTED',
    file: 'image',
  },
];

// const user: iUser = {
//   firstName: 'Lexa',
//   lastName: 'Koldashov',
// };

export const AddDraftsNew = (title: string, text: string, publication_datetime: string) => {
  const id_draft: string = `d${Math.floor(Math.random() * 10000)}`;
  // drafts.push({ id: ++id, user: user, ...data });
  drafts.push({
    news_id: id_draft,
    insurance_specialist_id: 'id123',
    publication_datetime: publication_datetime,
    title: title,
    text: text,
    status: 'DRAFTED',
    file: '',
  });
};

// {
//   "news_id": "4554abc",
//   "insurance_specialist_id": "f3d6eede-0006-4ae7-8c19-d6d232dea69b",
//   "publication_datetime": "01-06-2024 11:43:15",
//   "title": "Объём страховых премий",
//   "text": "Компания My Care увеличила объём страховых премий на 39% в 1 квартале 2024 года",
//   "status": "DRAFTED",
//   "file": "image"
// }

// {
//   id: '1',
//   user: {
//     firstName: 'Irina',
//     lastName: 'Fedorova',
//   },
//   title: 'Обвал всего! Обвал всего! Обвал всего! Обвал всего! ',
//   publication_datetime: '2023-05-15',
//   update_datetime: '2024-09-09',
//   data: 'Вчера все было хорошо, сейчас плохо. Спасите!',
// },
// {
//   id: '2',
//   user: {
//     firstName: 'Vasya',
//     lastName: 'Ivanov',
//   },
//   title: 'Все хорошо',
//   publication_datetime: '2023-07-15',
//   data: 'Вчера все было хорошо, сейчас плохо. Спасите!',
// },
// {
//   id: '3',
//   user: {
//     firstName: 'Lexa',
//     lastName: 'Koldashov',
//   },
//   title: 'Все хорошо',
//   publication_datetime: '2023-10-15',
//   data: 'Вчера все было хорошо, сейчас плохо. Спасите!',
// },
