import { parseDate } from '../date/convertDate';

interface TableRow {
  id: string | number;
  nameOfOrganization: string;
  FioOfMember: string;
  status: string;
  dateOfReg: string;
  telephone?: string;
}

interface Filters {
  search: string;
  status: string;
  dateOfReg: string;
}

export const filterData = (
  data: TableRow[],
  filters: Pick<Filters, 'search' | 'status'>
): TableRow[] => {
  return data.filter((row: TableRow) => {
    const searchMatch =
      !filters.search ||
      row.nameOfOrganization.toLowerCase().includes(filters.search.toLowerCase()) ||
      row.FioOfMember.toLowerCase().includes(filters.search.toLowerCase());

    const statusMatch = filters.status === 'Все' || row.status === filters.status;

    return searchMatch && statusMatch;
  });
};

export const sortData = (data: TableRow[], sortType: string): TableRow[] => {
  return [...data].sort((a: TableRow, b: TableRow) => {
    const dateA = parseDate(a.dateOfReg);
    const dateB = parseDate(b.dateOfReg);

    if (sortType === 'Новые') {
      return dateB.getTime() - dateA.getTime();
    } else if (sortType === 'Старые') {
      return dateA.getTime() - dateB.getTime();
    }

    return 0;
  });
};
