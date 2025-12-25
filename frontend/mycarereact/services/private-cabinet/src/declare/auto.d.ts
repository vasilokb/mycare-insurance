declare module 'shared_ui/entities/auto' {
  // ********************************  TYPES  ********************************
  interface IAutoPolicyDocument {
    documentType: 'PHOTOGRAPH';
    documentName: string;
    uploadDate: string;
    documentId: string;
  }

  interface IAutoClaim {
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

  export type { IAutoPolicyDocument, IAutoClaim };

  // ********************************  STATE  ********************************

  interface IAutoState {
    claims: IAutoClaim[];
  }

  type TAutoSlice = import('@reduxjs/toolkit').Slice<
    IAutoState,
    {
      setAutoClaims(
        state: import('@reduxjs/toolkit').Draft<IAutoState>,
        action: import('@reduxjs/toolkit').PayloadAction<Partial<IAutoClaim[]>>
      ): void;
    },
    'autoSlice',
    'autoSlice',
    import('@reduxjs/toolkit').SliceSelectors<IAutoState>
  >;

  export const autoSlice: TAutoSlice;

  // ********************************  CONSTS  ********************************
  export const autoApiUrl: string;

  // ********************************  API  ********************************

  type TApiHook<T = IAutoClaim[]> = import('@reduxjs/toolkit/dist/query/react/buildHooks').UseQuery<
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

  export const useGetPolicyByIdQuery: TApiHook;
}
