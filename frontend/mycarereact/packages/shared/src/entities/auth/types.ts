import { TUserEntity, TUserGender, TUserRole } from '../user';

export interface ITokens {
  access_token: string;
  refresh_token: string;
}

export interface ICredentials {
  login?: string;
  password?: string;
}

export interface ISignUpCredentials {
  firstName: string;
  email?: string;
  password?: string;
}

export interface ISignUpIndividual extends ISignUpCredentials {
  lastName: string;
  middleName?: string;
  phone: string;
  birthDate: string;
  gender: TUserGender;
}
export interface ISignUpCompany extends ISignUpIndividual {
  inn: string;
  companyName: string;
}

export interface IAuthResponse<T = TUserEntity> {
  user: T;
  userRole: TUserRole;
  jwtToken: string;
  tokenLifetime: number;
}

export type TAuthType = 'user' | 'legal';
