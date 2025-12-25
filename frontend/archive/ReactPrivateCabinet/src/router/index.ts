export type PersonalRoute = {
  path: string;
  label: string;
  icon: JSX.Element;
};

export type PersonalRoutes = {
  [key: string]: PersonalRoute;
};
