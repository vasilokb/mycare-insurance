export interface IDraft {
  newsId: string;
  insuranceSpecialistId: string;
  publicationDatetime: string;
  title: string;
  text: string;
  status: string;
  file?: unknown;
}

export interface INews {
  newsId: string;
  publicationDatetime: string;
  title: string;
  text: string;
  status: string;
  file?: unknown;
}

export const drafts: IDraft[] = [
  {
    newsId: 'd3a44478-e89b-12d3-a456-426614174000',
    insuranceSpecialistId: 'id123',
    publicationDatetime: '01-06-2024 11:43:15',
    title: 'Объём страховых премий',
    text: 'Компания My Care увеличила объём страховых премий на 39% в 1 квартале 2024 года',
    status: 'DRAFTED',
    file: 'image',
  },
  {
    newsId: 'd3a45678-e89b-33d3-a456-426614174000',
    insuranceSpecialistId: 'id123',
    publicationDatetime: 'Sat Dec 21 2024 00:00:00 GMT+0400 (GMT+04:00)',
    title: 'Tes1',
    text: 'Компания My Care увеличила объём страховых премий на 39% в 1 квартале 2024 года',
    status: 'DRAFTED',
    file: 'image',
  },
  {
    newsId: 'd3a43333-e89b-12d3-a456-426614174000',
    insuranceSpecialistId: 'id123',
    publicationDatetime: 'Sat Jul 17 2024 00:00:00 GMT+0400 (GMT+04:00)',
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

export const AddDraftsNew = (
  title: string,
  text: string,
  publicationDatetime: string,
  newsId: string
) => {
  const id_draft: string = `d${Math.floor(Math.random() * 10000)}`;
  // drafts.push({ id: ++id, user: user, ...data });
  drafts.push({
    newsId: id_draft,
    insuranceSpecialistId: 'id123',
    publicationDatetime: publicationDatetime,
    title: title,
    text: text,
    status: 'DRAFTED',
    file: '',
  });
};

// {
//   "newsId": "4554abc",
//   "insuranceSpecialistId": "f3d6eede-0006-4ae7-8c19-d6d232dea69b",
//   "publicationDatetime": "01-06-2024 11:43:15",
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
//   publicationDatetime: '2023-05-15',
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
//   publicationDatetime: '2023-07-15',
//   data: 'Вчера все было хорошо, сейчас плохо. Спасите!',
// },
// {
//   id: '3',
//   user: {
//     firstName: 'Lexa',
//     lastName: 'Koldashov',
//   },
//   title: 'Все хорошо',
//   publicationDatetime: '2023-10-15',
//   data: 'Вчера все было хорошо, сейчас плохо. Спасите!',
// },
