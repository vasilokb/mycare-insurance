
export enum UserType {
  INDIVIDUAL = 'INDIVIDUAL',
  COMPANY = 'COMPANY',
  EMPLOYEE = 'EMPLOYEE',
  MODERATOR = 'MODERATOR',
}

export enum Gender {
  MALE = 'MALE',
  FEMALE = 'FEMALE',
}

export interface BaseUser {
  id: string;
  email: string;
  phone: string;
  firstName: string;
  lastName: string;
  middleName?: string;
  birthDate?: string;
  gender?: Gender;
  userType: UserType;
  creationTime?: string;
  updateTime?: string;
  blockTime?: string;
  keycloakId?: string;
  fcmToken?: string;
}

export interface AuthorizeRequest {
  email: string;
  password: string;
}

export interface AuthorizeResponse {
  user: BaseUser;
  userRole: string;
  jwtToken: string;
  tokenLifetime: number;
}

export interface AuthorizePhoneRequest {
  phone: string;
  password: string;
}

export interface RefreshTokenResponse {
  accessToken: string;
  expiresIn: number;
  tokenType: string;
}

export interface RestorePasswordRequest {
  email: string;
}

export interface MessageResponse {
  userId?: string;
  message: string;
}

export interface ErrorResponse {
  message: string;
  status: number;
}
