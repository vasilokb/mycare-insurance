export interface IAuthEventDto {
  isLogin: boolean;
}
export type TAuthEvent = CustomEvent<IAuthEventDto>;
