import { INews } from './types';
import { v4 as uuidv4 } from 'uuid';

export type NewsAppData = {
  news: INews[];
};

const generateMocknews = (): INews[] => {
  const news: INews[] = [];
  const baseDate = new Date('2024-05-20T12:00:00Z');
  for (let i = 0; i < 12; i++) {
    const publicationDate = new Date(baseDate.getTime() - i * 3600 * 1000 * 24);
    news.push({
      newsId: uuidv4(),
      title: `Заголовок новости ${12 - i}`,
      text: `Это текст для новости номер ${12 - i}. Здесь содержится более подробная информация о событии.`,
      publicationDatetime: publicationDate.toISOString(),
      file: i % 3 === 0 ? `file-${12 - i}.pdf` : null,
      status: 'PUBLISHED',
    });
  }
  for (let i = 0; i < 3; i++) {
    const creationDate = new Date(baseDate.getTime() - i * 3600 * 1000 * 12);
    news.push({
      newsId: uuidv4(),
      title: `Черновик ${3 - i}`,
      text: `Это черновик новости номер ${3 - i}. Он еще не опубликован и находится в работе.`,
      publicationDatetime: creationDate.toISOString(),
      file: null,
      status: 'DRAFTED',
    });
  }
  return news;
};

const initialData: NewsAppData = {
  news: generateMocknews(),
};

export const getLocalData = (): NewsAppData => {
  try {
    const data = localStorage.getItem('newsAppData');
    const parsedData: NewsAppData = data ? JSON.parse(data) : initialData;
    if (!parsedData.news) parsedData.news = [];
    const sortedNews = parsedData.news.sort(
      (a, b) =>
        new Date(b.publicationDatetime).getTime() - new Date(a.publicationDatetime).getTime()
    );
    return { news: sortedNews };
  } catch (error) {
    console.error(error);
    return initialData;
  }
};

export const saveLocalData = (data: NewsAppData): void => {
  try {
    const sortedNews = [...data.news].sort(
      (a, b) =>
        new Date(b.publicationDatetime).getTime() - new Date(a.publicationDatetime).getTime()
    );
    localStorage.setItem('newsAppData', JSON.stringify({ news: sortedNews }));
  } catch (error) {
    console.error(error);
  }
};
