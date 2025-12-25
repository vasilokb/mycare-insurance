export type TStatus = 'Истек срок' | 'Активный' | 'Ожидает' | 'Заблокирован';

export type TableRowData = {
  id: string | number;
  dateOfReg: string;
  inn: number;
  nameOfOrganization: string;
  FioOfMember: string;
  telephone: string;
  status: TStatus;
};

export type Filters = {
  search: string;
  status: 'Все' | TStatus;
  dateOfReg: 'Новые' | 'Старые';
};

export type ClientsFilterPanelProps = {
  filters: Filters;
  onFiltersChange: (next: Filters) => void;
  selectedClients: string[];
  filteredClients: TableRowData[];
  onSelectAll: (selectAll: boolean) => void;
};

export type ClientsTableProps = {
  selectedClients: string[];
  onSelectClient: (id: string) => void;
  filteredAndSortedData: TableRowData[];
};
