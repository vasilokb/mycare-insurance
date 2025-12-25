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
  user: { firstName: string; email: string };
  tokens: ITokens;
}

export type TAuthType = 'user' | 'legal';
