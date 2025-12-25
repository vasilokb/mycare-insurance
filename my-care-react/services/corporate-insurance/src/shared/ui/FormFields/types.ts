import { UseControllerProps } from 'react-hook-form';

import { DmsForm } from 'entities/financialRisks/types/formTypes';
import { ConstructionForm } from 'entities/ciw/lib/ciw.types';
import { CargoForm } from 'entities/cargo/lib/cargo.types';
import { CommercialForm } from 'entities/commercialProperty/lib/validation/CommercialForm';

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
