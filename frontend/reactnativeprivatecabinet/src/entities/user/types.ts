export type TUserRole = 'ADMIN' | 'MODERATOR' | 'EMPLOYEE' | 'USER';
export type TUserType = 'INDIVIDUAL' | 'COMPANY';

export interface IIndividual<T = string> {
  userId: T;
  firstName: string; //	имя	varchar (40)	NOT NULL
  lastName: string; //	фамилия	varchar (40)	NOT NULL
  middleName: string; //	отчество	varchar (40)
  birthDate: string; //	дата рождения	date	NOT NULL
  gender: 'MALE' | 'FEMALE'; //	пол	enum	NOT NULL
  passportSeries: string; //	серия паспорта	varchar (4)	NOT
  passportNumber: string; //	номер паспорта	varchar (7)	NOT
  passportIssueDate: string; //	дата выдачи паспорта	date	NOT NULL
  passportValidityDate: string; //	срок действия паспорта	date	NOT NULL
  passportDepartment: string; //
}

export interface IDepartment {
  departmentId: string;
  departmentName: string;
}

export interface IPosition {
  positionId: string;
  positionName: string;
}

export interface IEmployee<D = string, P = string> {
  userId: string;
  departmentId: D;
  positionId: P;
}

export interface IUser<T = string> {
  userId: T; //	id пользователя зарегистрированного в системе	uuid	PK, NOT NULL
  userType: TUserType; //	тип пользователя	enum	NOT NULL	1)individual 2)company
  userRole: TUserRole; //	права доступа	1)ADMIN 2)MODERATOR 3)EMPLOYEE 4)USER
  login: string; // логин пользователя (email, номер телефона, google-аккаунт
  password_hash: string; //	хэш пароля	varchar (255)	NOT NULL
  isActive: boolean; //	активирован пользователь 	boolean	NOT NULL	false
  createDate: string; //	дата и время регистрации пользователя	datetime	NOT NULL, DEFAULT CURRENT_TIMESTAMP
  updateDate: string; //	дата и время обновления информации о пользователе	datetime	DEFAULT CURRENT_TIMESTAMP
  addressReg: string; //	адрес регистрации	varchar (255)	NOT NULL
  addressPost: string; //	почтовый адрес	varchar (255)
  email: string; //	электронная почта	varchar (255)
  phone: string; // номер телефона;
}

export interface ICompany<U = string> {
  userId: U; //	id пользователя или сам юзер
  name: string; //	наименование компании
  inn: string; //	ИНН	varchar (12
  kpp: string; //	КПП	varchar (9)
  signsContract: string; //	лицо подписывающее договор (ФИО, должность)
  basisAct: string; // документ на основании которого действует лицо подписывающее договор
}

export type TCompany = IUser<ICompany>;
export type TEmployee = IUser<IIndividual<IEmployee>>;
export type TUser = IUser<IIndividual>;

export type TUserEntity = TUser | TEmployee | TCompany | null;
