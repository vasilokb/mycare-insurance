import { ReviewTabs } from './enums';
import { ITravelData } from './typesTravel';

export interface IApplicationIndividuals {
  handelClick: (row: ITravelData) => void;
  data: ITravelData[];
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
  setActiveSubTab: (subTab: string | null) => void;
  tabs: TTab[];
};

export type TTabsProps = {
  activeTab: ReviewTabs;
  setActiveTab: (tab: ReviewTabs) => void;
};
