import { store } from '@packages/shared';
import { useDispatch, useSelector } from 'react-redux';
import { SelectChangeEvent, TypographyProps, MenuItemProps, SelectProps } from '@mui/material';

export type TChildren = {
  children?: React.ReactElement;
};

export interface IAddress {
  addressId: string;
  country: string;
  region: string;
  district: string;
  city: string;
  street: string;
  houseNumber: number;
  buildNumber: number;
  apartmentNumber: number;
}

export interface ClientsHeaderProps {
  counter?: number;
  selectedClientsCount: number;
  onDeleteSelected: () => void;
}

export const useTypedDispatch = useDispatch.withTypes<typeof store.dispatch>();
export const useTypedSelector = useSelector.withTypes<ReturnType<typeof store.getState>>();

export type TInsuranceStatus = 'PENDING' | 'APPROVED' | 'REJECTED' | 'CANCELLED';
export type TPaymentFrequency =
  | 'ONCE_IN_MONTH'
  | 'ONCE_IN_THREE_MONTHS'
  | 'ONCE_IN_SIX_MONTHS'
  | 'ONCE_IN_TWELVE_MONTHS';

export type TPaymentStatus = 'PAID' | 'FAILED' | 'PENDING';
export type TProgramType = 'BASIC' | 'CLASSIC' | 'MAXIMUM';

export interface SelectOption {
  value: string;
  label: string;
  customComponent?: React.ReactNode;
}

export interface SelectFieldProps {
  label: string;
  value: string;
  onChange: (event: SelectChangeEvent<string>) => void;
  options: SelectOption[];
  width?: number | string;
  typographyProps?: TypographyProps;
  menuItemProps?: MenuItemProps;
  selectProps?: SelectProps;
}

export interface Filters {
  search: string;
  dateOfReg: string;
  status: string;
}

export interface ClientsFilterPanelProps {
  filters: Filters;
  onFiltersChange: (filters: Filters) => void;
  selectedClients: string[];
  filteredClients: TableRowData[];
  onSelectAll: (selectAll: boolean) => void;
}

export type TStatus = 'Заблокирован' | 'Активный' | 'Истек срок';

export interface ClientsTableProps {
  filters: Filters;
  selectedClients: string[];
  onSelectClient: (id: string) => void;
  filteredAndSortedData: TableRowData[];
  onSelectAll: (selectAll: boolean) => void;
}

export interface TableHeaderClientsProps {
  selectedClients: string[];
  onSelectAll: (selectAll: boolean) => void;
  allClients: TableRowData[];
}

export interface TableRowData {
  id: string | number;
  dateOfReg: string;
  inn: number;
  nameOfOrganization: string;
  FioOfMember: string;
  telephone: string;
  status: TStatus;
}

// Интерфейс для пропсов компонента
export interface TableBodyClientsProps {
  row: TableRowData;
}
