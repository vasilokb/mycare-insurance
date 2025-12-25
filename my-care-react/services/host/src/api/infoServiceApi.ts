import axios from 'axios';
import type { NewsItem } from '../pages/News/components/MockNews';
import type { VacancyData } from '../pages/Vacancies/MockVacancies';
import type { OfficeData } from 'pages/Map/citiesData';
import type { Review } from 'pages/Reviews/reviewsData';
import { FAQItem } from 'pages/Home/FAQ/IFAQItems';

const apiClient = axios.create({
  baseURL: 'http://172.17.1.36:8000/api/v1/info-service',
});

export const getNewsMain = async (): Promise<NewsItem[]> => {
  const response = await apiClient.get('/news/?context=main');
  return response.data.results;
};

export const getNews = async (): Promise<NewsItem[]> => {
  const response = await apiClient.get('/news/?context=all');
  return response.data.results;
};

export const getNewsById = async (news_id: number): Promise<NewsItem> => {
  const response = await apiClient.get(`/news/${news_id}`);
  return response.data;
};

export const getVacancies = async (): Promise<VacancyData[]> => {
  const fetchPage = async (page: number): Promise<VacancyData[]> => {
    const response = await apiClient.get(`/vacancies/?page=${page}`);
    const { results, next } = response.data;
    if (next) {
      return results.concat(await fetchPage(page + 1));
    }

    return results;
  };

  return await fetchPage(1);
};

export const getOffices = async (): Promise<OfficeData[]> => {
  const fetchPage = async (page: number): Promise<OfficeData[]> => {
    const response = await apiClient.get(`/offices/?page=${page}`);
    const { results, next } = response.data;
    if (next) {
      return results.concat(await fetchPage(page + 1));
    }
    return results;
  };

  return await fetchPage(1);
};

export const getReviews = async (): Promise<Review[]> => {
  const fetchPage = async (page: number): Promise<Review[]> => {
    const response = await apiClient.get(`/feedbacks/?page=${page}`);
    const { results, next } = response.data;
    if (next) {
      return results.concat(await fetchPage(page + 1));
    }

    return results;
  };

  return await fetchPage(1);
};

interface IReviewParams {
  user_id?: string;
  first_name?: string;
  last_name?: string;
  short_name?: string;
  is_individual: boolean;
  text: string;
  rating: string;
}

export const sendReview = async ({
  user_id,
  first_name,
  last_name,
  short_name,
  is_individual,
  text,
  rating,
}: IReviewParams): Promise<void> => {
  const reviewData = {
    user_id,
    first_name,
    last_name,
    short_name,
    is_individual,
    text,
    rating,
  };
  const response = await apiClient.post('/feedback/', reviewData);
  return response.data;
};

export const getFaq = async (tag: string): Promise<FAQItem[]> => {
  const response = await axios.get(`http://172.17.1.36:8000/api/v1/info-service/faqs/?tag=${tag}`);
  return response.data.results;
};
