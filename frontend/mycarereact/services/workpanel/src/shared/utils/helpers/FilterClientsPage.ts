import { Filters, TableRowData } from '../../../shared/types/clients';

export const filterData = (data: TableRowData[], filters: Pick<Filters, 'search' | 'status'>): TableRowData[] => {
  return data.filter((row) => {
    const search = filters.search.trim().toLowerCase();
    const searchMatch =
      !search ||
      row.nameOfOrganization.toLowerCase().includes(search) ||
      row.FioOfMember.toLowerCase().includes(search);

    const statusMatch = filters.status === 'Все' || row.status === filters.status;

    return searchMatch && statusMatch;
  });
};

const parseDate = (ddmmyyyy: string) => {
  const [dd, mm, yyyy] = ddmmyyyy.split('.').map((x) => parseInt(x, 10));
  return new Date(yyyy, (mm || 1) - 1, dd || 1);
};

export const sortData = (data: TableRowData[], sortType: Filters['dateOfReg']): TableRowData[] => {
  return [...data].sort((a, b) => {
    const dateA = parseDate(a.dateOfReg).getTime();
    const dateB = parseDate(b.dateOfReg).getTime();
    if (sortType === 'Новые') return dateB - dateA;
    if (sortType === 'Старые') return dateA - dateB;
    return 0;
  });
};

