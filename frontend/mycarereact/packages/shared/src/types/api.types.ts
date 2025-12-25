import { VacancyStatus } from '../entities/info';

export interface IQuery {
  status: VacancyStatus;
  page: number;
  size: number;
  sort: string[];
}

export interface IFullResponse<T> {
  totalPages: number;
  totalElements: number;
  size: number;
  content: T[];
  number: number;
  sort: {
    empty: boolean;
    unsorted: boolean;
    sorted: boolean;
  };
  numberOfElements: number;
  pageable: {
    offset: number;
    sort: {
      empty: boolean;
      unsorted: boolean;
      sorted: boolean;
    };
    paged: boolean;
    unpaged: boolean;
    pageNumber: number;
    pageSize: number;
  };
  first: boolean;
  last: boolean;
  empty: boolean;
}

export interface IFullResponseVacancy<T> {
  vacancyList: T[];
  totalElementNumber: number;
}
