import { VACANCY_STATUS_ENUM, IVacancy } from '@packages/shared/src/entities/info';
export const getStatusText = (status: IVacancy['status']) => {
  switch (status) {
    case VACANCY_STATUS_ENUM.PUBLISHED:
      return 'Опубликовано';
    case VACANCY_STATUS_ENUM.DRAFTED:
      return 'Черновик';
    case VACANCY_STATUS_ENUM.CLOSED:
      return 'Закрыто';
    default:
      return '';
  }
};
