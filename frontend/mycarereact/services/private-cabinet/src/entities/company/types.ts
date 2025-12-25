import { z } from 'zod';
import { BasisDocumentSchema, CompanyAddressSchema, CompanyInfoSchema } from './schemas';

export type TBasisDocumentForm = z.infer<typeof BasisDocumentSchema>;
export type TCompanyAddressForm = z.infer<typeof CompanyAddressSchema>;
export type TCompanyInfoForm = z.infer<typeof CompanyInfoSchema>;

export interface ICompany extends TCompanyInfoForm {
  id: string;
  create_date: Date;
  document: TBasisDocumentForm;
  address: TCompanyAddressForm;
}
