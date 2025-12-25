export interface IAutoPolicyDocument {
  documentType: 'PHOTOGRAPH';
  documentName: string;
  uploadDate: string;
  documentId: string;
}

export interface IAutoPolicy {
  id: string;
  claimAmount: number;
  autoAgreementNumber: string;
  dataOfAccident: string;
  dataOfClaim: string;
  claimStatus: 'APPROVED';
  reasonForRejection: string;
  descriptionOfDamage: string;
  documents: IAutoPolicyDocument[];
}
