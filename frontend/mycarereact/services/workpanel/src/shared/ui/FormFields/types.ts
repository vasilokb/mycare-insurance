import { UseControllerProps } from 'react-hook-form';

import { CargoForm } from 'entities/cargo/lib/cargo.types';
import { ConstructionForm } from 'entities/ciw/lib/ciw.types';
import { CommercialForm } from 'entities/commercialProperty/lib/validation/CommercialForm';
import { DmsForm } from 'entities/financialRisks/types/formTypes';

export type Props = UseControllerProps<DmsForm> & { label?: string };
export type ConstructionProps = UseControllerProps<ConstructionForm> & { label?: string };
export type CargoProps = UseControllerProps<CargoForm> & { label?: string };
export type CommercialProps = UseControllerProps<CommercialForm> & { label?: string };

export type DataPickerProps = UseControllerProps<DmsForm> & {
  minDate?: Date;
  maxDate?: Date;
  label?: string;
  isDisabled?: boolean;
};
export type DataPickerPropsCommerical = UseControllerProps<CommercialForm> & {
  minDateStart?: Date;
  minDate?: Date;
  maxDate?: Date;
  label?: string;
  isDisabled?: boolean;
};

export interface IFormFieldOption {
  label: string;
  value: string;
  disabled?: boolean;
  defaultValue?: string;
}

export type PropsWithOptions = Props & { options: IFormFieldOption[] };
export type ConstructionPropsWithOptions = ConstructionProps & { options: IFormFieldOption[] };
export type CargoPropsWithOptions = CargoProps & { options: IFormFieldOption[] };

export type TFormFieldLabels = {
  email?: string;
  phoneNumber?: string;
  gender?: string;
  firstName?: string;
  lastName?: string;
  middleName?: string;
  dateOfBirth?: string;
  country?: string;
  region?: string;
  city?: string;
  district?: string;
  street?: string;
  houseNumber?: string;
  buildNumber?: string;
  apartNumber?: string;
  documentNum?: string;
  nameFacilityIssued?: string;
  dateIssuedDocument?: string;
  insuranceStartDate?: string;
  insuranceEndDate?: string;
  agreement?: string;
  isMiddleName?: string;
  IAmInsured?: string;
  insuranceCity?: string;
  insuranceType?: string;
  constructionSquare?: string;
  insuranceSum?: string;
  cargoCost?: string;
  cargoType?: string;
  regionDelivery?: string;
  transportType?: string;
  yearOfConstruction?: string;
  buildingsSquare?: string;
  typeOffice?: string;
};
