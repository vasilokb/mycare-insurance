export enum InsuranceStatusFilter {
  ALL = 'ALL',
  APPROVED = 'APPROVED',
  PENDING = 'PENDING',
  REJECTED = 'REJECTED',
}

export enum PoliciesStatusFilter {
  PAID = 'PAID',
  PENDING = 'PENDING',
  FAILED = 'FAILED',
}

interface IFilterOption<T> {
  value: T;
  label: string;
}

export const getStatusFilterOptions = (): IFilterOption<InsuranceStatusFilter>[] => [
  { value: InsuranceStatusFilter.ALL, label: 'Все' },
  { value: InsuranceStatusFilter.APPROVED, label: 'Одобрено' },
  { value: InsuranceStatusFilter.PENDING, label: 'На рассмотрении' },
  { value: InsuranceStatusFilter.REJECTED, label: 'Отклонено' },
];

export const getStatusPolicies = (): IFilterOption<PoliciesStatusFilter>[] => [
  { value: PoliciesStatusFilter.PAID, label: 'Оплачено' },
  { value: PoliciesStatusFilter.PENDING, label: 'Ожидает оплаты' },
  { value: PoliciesStatusFilter.FAILED, label: 'Неудачная оплата' },
];
