import { IIndividual } from '../user';

export interface ITokens {
  access_token: string;
  refresh_token: string;
}

export interface ICredentials {
  email?: string;
  password?: string;
}

export interface ISignUpCredentials extends ICredentials {
  firstName: string;
}

export interface IAuthResponse {
  user: IIndividual;
  tokens: ITokens;
}

export type TAuthType = 'USER' | 'LEGAL';
