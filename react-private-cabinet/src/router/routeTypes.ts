import { SvgIconTypeMap } from '@mui/material';
import { OverridableComponent } from '@mui/material/OverridableComponent';

export type PersonalRoute = {
  path: string;
  label: string;
  Icon: OverridableComponent<SvgIconTypeMap> & { muiName: string };
  tabs?: Tab[];
};

export type PersonalRoutes = {
  [key: string]: PersonalRoute;
};

export type Tab = {
  label: string;
  tab: string;
};
