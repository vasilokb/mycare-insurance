export type TUserRole = 'ADMIN' | 'MODERATOR' | 'EMPLOYEE' | 'ROLE_USER';
export type TUserType = 'INDIVIDUAL' | 'COMPANY';
export type TUserGender = 'MALE' | 'FEMALE';

export interface IUserAddress {
  addressId: string;
  country: string;
  region: string;
  district: string;
  city: string;
  street: string;
  house: number;
  porch: number;
  apartment: number;
}

export interface IPasport {
  id: string;
  series: string;
  number: string;
  validityDate: '2025-05-20';
  department: string;
  issueDate: '2025-05-20';
}

export interface IDocument {
  id: string;
  documentType: string;
  documentName: string;
}

export interface IUser {
  id: string;
  firstName: string; //	имя	varchar (40)	NOT NULL
  lastName: string; //	фамилия	varchar (40)	NOT NULL
  middleName: string; //	отчество	varchar (40)
  birthDate: string; //	дата рождения	date	NOT NULL
  gender: TUserGender; //	пол	enum	NOT NULL
  email: string;
  phone: string;

  userType: TUserType;
  creationTime: string | null;
  updateTime: string | null;
  blockTime: string | null;
  keycloakId: string;
  fcmToken: string | null;
  passport: IPasport;
  documents: IDocument[];
  addressRegistration: IUserAddress;
  addressPost: IUserAddress;
}

export interface IIndividual extends IUser {
  addressPost: IUserAddress; //	почтовый адрес	varchar (255)
  addressRegistration: IUserAddress; //	почтовый адрес	varchar (255)
}

export interface ICompany extends IUser {
  name: string; //	наименование компании
  short_name: string; //	наименование компании
  inn: string; //	ИНН	varchar (12
  kpp: string; //	КПП	varchar (9)
  ogrn: string; //	ОГРН	varchar (15)
  bank: string; //
  bankNumber: string; //
  address: string; // адрес
}

export interface IEmployee extends IUser {
  department: string;
  position: string;
}

export type IUserDocument = {
  individualId: string;
  passports: {
    series: string;
    number: string;
    validityDate: string;
    issueDate: string;
    department: string;
  };
};

export type TUserEntity = IIndividual | ICompany | IEmployee | null;
