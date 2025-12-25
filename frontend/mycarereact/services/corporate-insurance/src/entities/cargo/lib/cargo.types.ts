export interface IBaseOption {
  value: string;
  label: string;
}

export interface ICargoItem extends IBaseOption {}

export interface IPaymentFrequencies extends IBaseOption {
  backendValue: string;
}
