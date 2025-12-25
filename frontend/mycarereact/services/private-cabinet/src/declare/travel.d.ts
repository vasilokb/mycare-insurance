declare module 'shared_ui/entities/travel' {
  // ********************************  TYPES  ********************************

  export type TTravelProgramType = 'BASIC' | 'CLASSIC' | 'MAXIMUM';
  export type TTravelInstalment = 'ONE' | 'THREE' | 'SIX';
  export type TTravelCountry = 'EUR' | 'AS' | 'AFR' | 'AM';
  export type TTravelSport =
    | 'NONE'
    | 'CLIMBING'
    | 'BASKETBALL'
    | 'WAKEBOARDING'
    | 'WATER_POLO'
    | 'VOLLEYBALL'
    | 'CYCLING'
    | 'SKIING'
    | 'KITING'
    | 'SURFING'
    | 'SNOWBOARDING'
    | 'TREKKING'
    | 'OTHER';

  export type TAviationAirCraftType = 'SLA' | 'LA' | 'OTHER';
  export type TFlightPurpose = 'AON' | 'AWORK' | 'COMMERC' | 'TRAIN';

  export interface ITravelProgram {
    travelProgramId: string;
    birthdate: string;
    country: TTravelCountry;
    sport: TTravelSport;
    travelProgramType: TTravelProgramType;
    medicalCost: boolean;
    medicalTransportation: boolean;
    deathRepatriation: boolean;
    emergStomatology: boolean;
    transportCost: boolean;
    urgentMessages: boolean;
    lostDocuments: boolean;
    legalSupport: boolean;
    baggage: boolean;
    thirdLiability: boolean;
    observation: boolean;
    optionsPack: {
      optionsPackId: string;
      cancellation: boolean;
      accident: boolean;
      personalItem: boolean;
      apartment: boolean;
      pregnancyComplication: boolean;
    };
  }

  export interface IAvationProgram {
    aviationProgramId: string;
    aircraftType: TAviationAirCraftType;
    flightPurpose: TFlightPurpose;
    amountCivilLiability: number;
    pilotQualification: boolean;
    aircraft: {
      aircraftId: string;
      operatorName: string;
      registrationNumber: string;
      certificateNumber: string;
      certificateValidity: string;
    };
    peopleOnBoard: {
      peopleOnBoardId: string;
      crewCount: number;
      amountOneCrew: number;
      passengersCount: number;
      amountOnePass: number;
      personalItems: boolean;
      medicalExpenses: boolean;
    };
  }

  export interface ITravelInsurance {
    travelInsuranceId: string; // id
    creationDate: string; // дата создания
    insuranceStatus: import('shared_ui/types').TInsuranceStatus; // статус заявки
    rejectionReport: null | string; // причина отказа
    startDate: string; // дата начала
    endDate: string; // дата окончания
    isDeleted: null | boolean; // удалена ли
    sumInsured: number; // Страховая сумма
    cost: number; // Стоимость полиса
    instalment: TTravelInstalment; // рассрочка  (на 1, 3 или 6 месяцев)
    travelProgram: ITravelProgram | null; // id
    aviationProgram: IAvationProgram | null; // id
  }

  // ********************************  STATE  ********************************

  interface ITravelState {
    claims: ITravelInsurance[];
  }

  type TTravelSlice = import('@reduxjs/toolkit').Slice<
    ITravelState,
    {
      setTravelClaims(
        state: import('@reduxjs/toolkit').Draft<ITravelState>,
        action: import('@reduxjs/toolkit').PayloadAction<Partial<ITravelInsurance[]>>
      ): void;
    },
    'travelSlice',
    'travelSlice',
    import('@reduxjs/toolkit').SliceSelectors<ITravelState>
  >;

  export const travelSlice: TTravelSlice;

  // ********************************  CONSTS  ********************************
  export const travelApiUrl: string;
  export const travelInstalment: Record<TTravelInstalment, string>;
  export const travelCountry: Record<TTravelCountry, string>;
  export const travelSport: Record<TTravelSport, string>;
  export const aviationAirCraftType: Record<TAviationAirCraftType, string>;
  export const aviationFlightPurpose: Record<TFlightPurpose, string>;
  export const travelProgramm: Record<keyof ITravelProgram, string>;
  export const travelOptionPack: Record<keyof ITravelProgram['optionsPack'], string>;
  export const aviationProgramm: Record<
    keyof IAvationProgram & keyof IAvationProgram['peopleOnBoard'],
    string
  >;

  // ********************************  API  ********************************

  type TApiHook<T = ITravelInsurance[]> =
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

  export const useGetTravelClaimsByUserIdQuery: TApiHook;
}
