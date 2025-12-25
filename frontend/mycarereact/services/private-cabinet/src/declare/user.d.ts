declare module 'shared_ui/entities/user' {
  // ********************************  TYPES  ********************************
  type TUserRole = 'ADMIN' | 'MODERATOR' | 'EMPLOYEE' | 'USER';
  type TUserType = 'individual' | 'company';

  interface IIndividual<T = string> {
    user_id: T;
    first_name: string; //	имя	varchar (40)	NOT NULL
    last_name: string; //	фамилия	varchar (40)	NOT NULL
    middle_name: string; //	отчество	varchar (40)
    birth_date: string; //	дата рождения	date	NOT NULL
    gender: 'MALE' | 'FEMALE'; //	пол	enum	NOT NULL
    passport_series: string; //	серия паспорта	varchar (4)	NOT
    passport_number: string; //	номер паспорта	varchar (7)	NOT
    passport_issue_date: string; //	дата выдачи паспорта	date	NOT NULL
    passport_validity_date: string; //	срок действия паспорта	date	NOT NULL
    passport_department: string; //
  }

  interface IEmployee {
    user_id: string;
    department: string;
    position: string;
  }

  interface IUser<T = string> {
    user_id: T; //	id пользователя зарегистрированного в системе	uuid	PK, NOT NULL
    user_type: TUserType; //	тип пользователя	enum	NOT NULL	1)individual 2)company
    user_role: TUserRole; //	права доступа	1)ADMIN 2)MODERATOR 3)EMPLOYEE 4)USER
    login: string; // логин пользователя (email, номер телефона, google-аккаунт
    password_hash: string; //	хэш пароля	varchar (255)	NOT NULL
    is_active: boolean; //	активирован пользователь 	boolean	NOT NULL	false
    create_date: string; //	дата и время регистрации пользователя	datetime	NOT NULL, DEFAULT CURRENT_TIMESTAMP
    update_date: string; //	дата и время обновления информации о пользователе	datetime	DEFAULT CURRENT_TIMESTAMP
    address_reg: string; //	адрес регистрации	varchar (255)	NOT NULL
    address_post: string; //	почтовый адрес	varchar (255)
    email: string; //	электронная почта	varchar (255)
    phone: string; // номер телефона;
  }

  interface ICompany {
    user_id: string; //	id пользователя
    name: string; //	наименование компании
    inn: string; //	ИНН	varchar (12
    kpp: string; //	КПП	varchar (9)
    signs_contract: string; //	лицо подписывающее договор (ФИО, должность)
    basis_act: string; // документ на основании которого действует лицо подписывающее договор
  }

  type TCompany = IUser<ICompany>;
  type TEmployee = IUser<IIndividual<IEmployee>>;
  type TUser = IUser<IIndividual>;

  type TUserEntity = TUser | TEmployee | TCompany | null;

  // ********************************  STATE  ********************************
  interface IUserState {
    user: TUserEntity;
  }

  type TUserSlice = import('@reduxjs/toolkit').Slice<
    IUserState,
    {
      setUser(
        state: import('@reduxjs/toolkit').Draft<IUserState>,
        action: import('@reduxjs/toolkit').PayloadAction<Partial<TUserEntity>>
      ): void;
    },
    'userSlice',
    'userSlice',
    import('@reduxjs/toolkit').SliceSelectors<IUserState>
  >;

  export const userSlice: TUserSlice;

  export type {
    // types
    TUserRole,
    TUserType,
    TUserEntity,
    IUser,
    TUser,
    IIndividual,
    IEmployee,
    TEmployee,
    ICompany,
    TCompany,

    // state
    IUserState,
    TUserSlice,
  };
}
