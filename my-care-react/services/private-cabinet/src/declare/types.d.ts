declare module 'shared_ui/types' {
  export interface IAddress {
    addressId: string;
    country: string;
    region: string;
    district: string;
    city: string;
    street: string;
    houseNumber: number;
    buildNumber: number;
    apartmentNumber: number;
  }

  export type TInsuranceStatus = 'PENDING' | 'APPROVED' | 'REJECTED' | 'CANCELLED';
  export type TPaymentFrequency =
    | 'ONCE_IN_MONTH'
    | 'ONCE_IN_THREE_MONTHS'
    | 'ONCE_IN_SIX_MONTHS'
    | 'ONCE_IN_TWELVE_MONTHS';

  export type TPaymentStatus = 'PAID' | 'FAILED' | 'PENDING';
  export type TProgramType = 'BASIC' | 'CLASSIC' | 'MAXIMUM';

  const store: import('@reduxjs/toolkit').EnhancedStore<{
    user: import('shared_ui/entities/user').IUserState;
    property: import('shared_ui/entities/property').IPropertyState;
    travel: import('shared_ui/entities/travel').ITravelState;
    auto: import('shared_ui/entities/auto').IAutoState;
  }>;
  const useTypedSelector: import('react-redux').UseSelector<ReturnType<typeof store.getState>>;
  const useTypedDispatch: import('react-redux').UseDispatch<typeof store.dispatch>;

  export type TStore = typeof store;

  export { store, useTypedSelector, useTypedDispatch };
}
