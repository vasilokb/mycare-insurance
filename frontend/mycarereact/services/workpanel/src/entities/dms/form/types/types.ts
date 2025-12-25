export interface IFormPaymentAuto {
  autoAgreementId: string;
  claimAmount: number;
  descriptionOfDamage: string;
  dataOfAccident: string;
  documents: {
    documentType: string;
    documentName: string;
    documentUrl: string;
  }[];
}

export interface IFormAutoValues {
  autoAgreementId: string;
  claimAmount: number;
  descriptionOfDamage: string;
  dateOfAccident: string;
  documentType: string;
  documentName: string;
  documentUrl: string;
}

export type TDocumentType = {
  value: string;
  label: string;
};
