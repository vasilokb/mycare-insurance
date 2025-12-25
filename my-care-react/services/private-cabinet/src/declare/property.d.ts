declare module 'shared_ui/entities/property' {
  // ********************************  TYPES  ********************************

  export type TPropertyType =
    | 'HOUSE_PROPERTY'
    | 'APARTMENT_PROPERTY'
    | 'COMMERCIAL_PROPERTY'
    | 'BUILDING_PROPERTY';
  export type TPropertyWallMaterial = 'WOODEN' | 'BRICK' | 'FERROCONCRETE' | 'GKBLOCK' | 'MIXED';
  export type TPropertyUsageType =
    | 'SELF'
    | 'FOR_RENT'
    | 'PERSONAL_NON_RESIDENTIAL'
    | 'OFFICE'
    | 'RETAIL'
    | 'PRODUCTION'
    | 'STOCK'
    | 'ENTERTAINMENT';

  export interface IProperty {
    propertyId: string; // id
    square: number; // площадь
    costOfProperty: number; // Стоимость внутренного имущества
    costOfFinishing: number; // Стоимость отделки
    yearBuild: number; // год постройки объекта недвижимости
    propertyType: TPropertyType; // тип недвижимости
    wallMaterial: TPropertyWallMaterial; // материал стен
    usage: TPropertyUsageType; // виды использования
    thirdLiability: boolean; // Ответственность перед третьими лицами (соседи)
  }

  export interface IPropertyPolicy {
    propertyInsuranceId: string;
    individualId: string;
    address: import('shared_ui/types').IAddress | null;
    cost: number;
    creationDate: string;
    startDate: string;
    endDate: string;
    insuranceStatus: import('shared_ui/types').TInsuranceStatus;
    parentInsuranceId: string;
    rejectionReport: null | string;
    rejectionDate: null | string;
    sumInsured: number;
    paymentFrequency: import('shared_ui/types').TInsuranceStatus;
    paymentSum: number;
    companyId: null | string;
    propertyId: IProperty | null;
    risksTheft: boolean;
    risksFire: boolean;
    risksFlooding: boolean;
    risksDisasters: boolean;
    documents: string;
  }

  export interface IPropertyPaymentRequest {
    claimId: string;
    propertyTypeDescription: string;
    address: import('shared_ui/types').IAddress;
    claimAmount: number;
    propertyInsuranceId: string;
    dateOfIncident: string;
    dateOfClaim: string;
    claimStatus: string;
    reasonForRejection: string;
  }

  // ********************************  STATE  ********************************

  interface IPropertyState {
    policies: IPropertyPolicy[];
    payments: IPropertyPaymentRequest[];
    claims: IPropertyPolicy[];
  }

  type TPropertySlice = import('@reduxjs/toolkit').Slice<
    IPropertyState,
    {
      setPropertyPolicies(
        state: import('@reduxjs/toolkit').Draft<IPropertyState>,
        action: import('@reduxjs/toolkit').PayloadAction<Partial<IPropertyPolicy[]>>
      ): void;
      setPropertyPayments(
        state: import('@reduxjs/toolkit').Draft<IPropertyState>,
        action: import('@reduxjs/toolkit').PayloadAction<Partial<IPropertyPaymentRequest[]>>
      ): void;
      setPropertyClaims(
        state: import('@reduxjs/toolkit').Draft<IPropertyState>,
        action: import('@reduxjs/toolkit').PayloadAction<Partial<IPropertyPolicy[]>>
      ): void;
    },
    'propertySlice',
    'propertySlice',
    import('@reduxjs/toolkit').SliceSelectors<IPropertyState>
  >;

  export const propertySlice: TPropertySlice;

  // ********************************  CONSTS  ********************************
  export const propertyApiUrl: string;
  export const propertyUsageType: { [key in TPropertyUsageType]: string };
  export const propertyType: { [key in TPropertyType]: string };
  export const propertyTypeWallMaterial: { [key in TPropertyWallMaterial]: string };

  // ********************************  API  ********************************

  type TApiHook<T = IPropertyPolicy[]> =
    import('@reduxjs/toolkit/dist/query/react/buildHooks').UseQuery<
      import('@reduxjs/toolkit/query/react').QueryDefinition<
        string,
        import('@reduxjs/toolkit/query/react').BaseQueryFn<
          string | import('@reduxjs/toolkit/query/react').FetchArgs,
          unknown,
          import('@reduxjs/toolkit/query/react').FetchBaseQueryError,
          object,
          import('@reduxjs/toolkit/query/react').FetchBaseQueryMeta
        >,
        never,
        T,
        'autoApi'
      >
    >;

  export const useGetPropertyPaymentsByUserIdQuery: TApiHook<IPropertyPaymentRequest[]>;
  export const useGetPropertyClaimsByUserIdQuery: TApiHook;
  export const useGetPropertyPolicyByUserIdQuery: TApiHook;
}
