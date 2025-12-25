type ServiceName =
  | 'medicalExpenses'
  | 'medicalTransportation'
  | 'repatriation'
  | 'transportationExpenses'
  | 'urgentMessages'
  | 'emergencyDentalCare'
  | 'documentLoss'
  | 'legalAssistance'
  | 'thirdPartyLiability'
  | 'luggageInsurance'
  | 'visitCancel'
  | 'observation';

export type Service = {
  label: string;
  name: ServiceName;
};

type AdditionalServiceName =
  | 'cancelVisit'
  | 'accident'
  | 'personalBelongings'
  | 'apartment'
  | 'pregnancyComplication';

export type AdditionalServices = {
  label: string;
  name: AdditionalServiceName;
};
