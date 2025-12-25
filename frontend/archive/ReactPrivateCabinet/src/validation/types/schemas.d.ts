import type {
  ContactsSchema,
  DocumentSchema,
  PhoneNumberSchema,
} from 'validation/commonFormSchemas';
import type {
  BasisSchema,
  CompanyAddressSchema,
  CompanySchema,
  LegalPersonalSchema,
  UserAddressSchema,
  UserPersonalSchema,
} from 'validation/legal/formSchemas';
import type { ProfileFormSchema } from 'validation/profileFormSchema';
import type z from 'zod';

export type DocumentFormEntity = z.infer<typeof DocumentSchema>;
export type ContactsFormEntity = z.infer<typeof ContactsSchema>;
export type LegalPersonalFormEntity = z.infer<typeof LegalPersonalSchema>;
export type CompanyFormEntity = z.infer<typeof CompanySchema>;
export type CompanyAddressFormEntity = z.infer<typeof CompanyAddressSchema>;
export type BasisFormEntity = z.infer<typeof BasisSchema>;
export type PhoneNumberEntity = z.infer<typeof PhoneNumberSchema>;
export type ProfileFormEntity = z.infer<typeof ProfileFormSchema>;

export type UserAddressFormEntity = z.infer<typeof UserAddressSchema>;
export type UserPersonalFormEntity = z.infer<typeof UserPersonalSchema>;

export type FormEntity =
  | DocumentFormEntity
  | LegalPersonalFormEntity
  | CompanyFormEntity
  | CompanyAddressFormEntity
  | UserAddressFormEntity
  | UserPersonalFormEntity
  | ProfileFormEntity;
