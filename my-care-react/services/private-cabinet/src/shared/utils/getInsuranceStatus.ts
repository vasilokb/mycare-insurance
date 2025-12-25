import { TInsuranceStatus } from 'shared/types';
import { OverridableComponent } from '@mui/material/OverridableComponent';
import { SvgIconTypeMap } from '@mui/material';

import AccessTimeIcon from '@mui/icons-material/AccessTime';
import DoneIcon from '@mui/icons-material/Done';
import CloseIcon from '@mui/icons-material/Close';
import ElectricBoltIcon from '@mui/icons-material/ElectricBolt';
import { insuranceStatuses } from '.';

interface IFuncResponse {
  text: string;
  icon: OverridableComponent<SvgIconTypeMap<object, 'svg'>> & {
    muiName: string;
  };
}

const insuranceIcons: Record<TInsuranceStatus, IFuncResponse> = {
  APPROVED: {
    text: insuranceStatuses.APPROVED,
    icon: DoneIcon,
  },
  PENDING: {
    text: insuranceStatuses.PENDING,
    icon: AccessTimeIcon,
  },
  REJECTED: {
    text: insuranceStatuses.REJECTED,
    icon: CloseIcon,
  },
  CANCELLED: {
    text: insuranceStatuses.CANCELLED,
    icon: ElectricBoltIcon,
  },
};

export const getInsuranceStatus = (status: TInsuranceStatus): IFuncResponse => {
  return insuranceIcons[status] ?? insuranceIcons.PENDING;
};
