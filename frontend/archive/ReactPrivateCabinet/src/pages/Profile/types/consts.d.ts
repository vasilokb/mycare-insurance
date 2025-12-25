import type {
  HEADER_LABELS,
  LABELS_ADDRESS,
  LABELS_COMPANY,
  LABELS_PERSONAL,
  LABELS_USER_ADDRESS,
} from '../consts';

export type LabelsPersonal = typeof LABELS_PERSONAL;
export type LabelsAddress = typeof LABELS_ADDRESS;
export type LabelsCompany = typeof LABELS_COMPANY;
export type LabelsUserAddress = typeof LABELS_USER_ADDRESS;

export type LabelsUnion = LabelsPersonal | LabelsAddress | LabelsCompany | LabelsUserAddress;

export type PersonalEntries = [keyof LabelsPersonal, string][];
export type AddressEntries = [keyof LabelsAddress, string][];
export type CompanyEntries = [keyof LabelsCompany, string][];
export type UserAddressEntries = [keyof LabelsCompany, string][];

export type EntriesUnion = PersonalEntries | AddressEntries | CompanyEntries | UserAddressEntries;

export type HeaderLabels = typeof HEADER_LABELS;
export type FormType = keyof HeaderLabels;
