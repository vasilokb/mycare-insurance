export enum InsuranceDateFilter {
  OLD = 'OLD',
  NEW = 'NEW',
}

export const getDateFilterOptions = () => [
  { value: InsuranceDateFilter.OLD, label: 'Старые' },
  { value: InsuranceDateFilter.NEW, label: 'Новые' },
];
