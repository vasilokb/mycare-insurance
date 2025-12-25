import { SvgIconTypeMap } from '@mui/material';
import { OverridableComponent } from '@mui/material/OverridableComponent';
import { TInsuranceStatus, TPaymentStatus } from '../../shared/types';

import AccessTimeIcon from '@mui/icons-material/AccessTime';
import CloseIcon from '@mui/icons-material/Close';
import DoneIcon from '@mui/icons-material/Done';
import ElectricBoltIcon from '@mui/icons-material/ElectricBolt';
import NotInterestedIcon from '@mui/icons-material/NotInterested';
import PaidIcon from '@mui/icons-material/Paid';
import { insuranceStatuses, PoliciesStatuses } from '.';

interface IFuncResponse {
  text: string;
  icon: OverridableComponent<SvgIconTypeMap<object, 'svg'>> & {
    muiName: string;
  };
}

const insuranceIcons: Record<TInsuranceStatus | TPaymentStatus, IFuncResponse> = {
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
  PAID: {
    text: PoliciesStatuses.PAID,
    icon: PaidIcon,
  },
  FAILED: {
    text: PoliciesStatuses.FAILED,
    icon: NotInterestedIcon,
  },
};

const policiesIcons: Record<TPaymentStatus, IFuncResponse> = {
  PENDING: {
    text: PoliciesStatuses.PENDING,
    icon: AccessTimeIcon,
  },
  PAID: {
    text: PoliciesStatuses.PAID,
    icon: PaidIcon,
  },
  FAILED: {
    text: PoliciesStatuses.FAILED,
    icon: NotInterestedIcon,
  },
};

export const getInsuranceStatus = (status: TInsuranceStatus): IFuncResponse => {
  return insuranceIcons[status] ?? insuranceIcons.PENDING;
};

export const getPoliciesStatus = (status: TPaymentStatus): IFuncResponse => {
  return policiesIcons[status] ?? policiesIcons.PENDING;
};
