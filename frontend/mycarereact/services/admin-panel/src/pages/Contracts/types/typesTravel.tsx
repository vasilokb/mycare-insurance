import { TInsuranceInstance } from './types';

export interface IListProps {
  paginateData: TInsuranceInstance[];
  handelClick: (row: TInsuranceInstance) => void;
}
