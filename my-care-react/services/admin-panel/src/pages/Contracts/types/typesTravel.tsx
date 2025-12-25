export interface ITravelData {
  accident: boolean;
  apartment: boolean;
  cancellation: boolean;
  cost: number;
  country: string;
  endDate: string;
  instalment: string;
  insuranceStatus: string;
  personalItem: boolean;
  pregnancyComplication: boolean;
  startDate: string;
  sumInsured: number;
  travelInsuranceId?: string;
  autoInsuranceId?: string;
  travelProgramType: string;
}

export interface IListProps {
  paginateData: ITravelData[] | [];
  handelClick: (row: ITravelData) => void;
}
