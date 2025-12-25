import { ITravelInsurance } from '@packages/shared/src/entities/travel/types';
import { ReviewTabs } from './enums';
import { TAutoInstance } from '@packages/shared/src/entities/auto/types';
import { TDmsInstance } from '@packages/shared/src/entities/dms/types';
import { TPropertyInstance } from '@packages/shared/src/entities/property';
import { IIndividual } from '@packages/shared/src/entities/user';
import { TInsuranceStatus } from '@packages/shared/src/types';

export type TInsuranceInstance =
  | ITravelInsurance
  | TAutoInstance
  | TDmsInstance
  | TPropertyInstance
  | TReview;

export type TPagination = TInsuranceInstance | TReview;

export interface IApplicationIndividuals {
  handelClick: (row: TInsuranceInstance) => void;
  data: TInsuranceInstance[];
  isLoading: boolean;
  isError: boolean;
}

export type TDetails = {
  title?: string;
  items: Array<{ name: string; value?: string }>;
  marginList?: string;
  marginTitle?: string;
  isAviation?: JSX.Element;
  isRisks?: JSX.Element;
};

export interface TabPanelProps {
  children?: React.ReactNode;
  dir?: string;
  index: number;
  value: number;
}

export type TInsuranceItems = {
  name: string;
  value?: string;
}[];

export type TContractPath = {
  id: number;
  path: string;
  title: string;
}[];

export type TСhildren = {
  children?: React.ReactElement;
};

export type TStatusInfo = {
  status: string;
  color: string;
  icon: JSX.Element;
};

export type TStatus = {
  [key: string]: TStatusInfo;
};

export type TAutocompleteOption = {
  title: string;
};

export type TCustomAutocompleteProps = {
  options: TAutocompleteOption[];
  label: string;
  onChange: (value: TAutocompleteOption | null) => void;
};

export type TLinkItem = {
  text: string;
  route?: string;
  icon: JSX.Element;
};

export type TOptions = {
  title: string;
};

export type TSubTab = {
  to: string;
  label: string;
};

export type TTab = {
  to: string;
  title: string;
  icon: React.ElementType;
  subTabs?: TSubTab[];
};

export type TTabListProps = {
  activeTab: string;
  setActiveTab: (tab: string) => void;
  setActiveSubTab?: (subTab: string | null) => void;
  tabs: TTab[];
};

export type TTabsProps = {
  activeTab: ReviewTabs;
  setActiveTab: (tab: ReviewTabs) => void;
};

export type TTableData = {
  id: number;
  type: 'block' | 'unBlock' | 'autoUnBlock';
  startDate: string;
  user: Partial<IIndividual>;
  moderator: Partial<IIndividual>;
  endDate: string;
  insuranceStatus?: TInsuranceStatus;
  officeStatus?: string;
};

export type TTableDataWithOfficeHours = TTableData & {
  startTimeWeekday?: string;
  endTimeWeekday?: string;
  lunchStartWeekday?: string;
  lunchEndWeekday?: string;
  startTimeWeekend?: string;
  endTimeWeekend?: string;
  lunchStartWeekend?: string;
  lunchEndWeekend?: string;
};
export type TTableDataKey = keyof TTableData;

export type TTableProps = {
  columns: string[];
  data: TTableData[] | TInsuranceInstance[];
  columnNames: string[];
  handelClick?: (row: TInsuranceInstance) => void;
};

export type TNameCity = {
  name: string;
};

export type TPropPagination = {
  setPaginateData: React.Dispatch<React.SetStateAction<TPagination[]>>;
  data: TPagination[];
};

export type TReview = {
  feedbackId: string;
  shortName: string;
  isIndividual?: boolean;
  startDatetime: string;
  updateDatetime?: string;
  rating: string;
  text: string;
  insResponse?: string;
};

export type TReviewProps = {
  currentReviews: TReview[];
};
