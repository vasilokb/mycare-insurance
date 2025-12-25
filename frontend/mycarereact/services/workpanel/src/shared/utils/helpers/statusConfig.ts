import { TStatus } from '../../../shared/types/clients';

export const statusConfig = {
  'Активный': {
    backgroundColor: 'oklch(.962 .044 156.743)',
    textColor: 'oklch(.527 .154 150.069)',
    border: 'oklch(.925 .084 155.995)',
  },
  'На рассмотрении': {
    backgroundColor: 'oklch(.932 .032 255.585)',
    textColor: 'oklch(.488 .243 264.376)',
    border: 'oklch(.882 .059 254.128)',
  },
  'Истек срок': {
    backgroundColor: 'oklch(.973 .071 103.193)',
    textColor: 'oklch(.554 .135 66.442)',
    border: 'oklch(0.861 0.115 99.639)',
  },
  'Неактивный': {
    backgroundColor: 'oklch(.967 .003 264.542)',
    textColor: 'oklch(.373 .034 259.733)',
    border: 'oklch(.928 .006 264.531)',
  },
  'Заблокирован': {
    backgroundColor: 'oklch(.936 .032 17.717)',
    textColor: 'oklch(.505 .213 27.518)',
    border: 'oklch(.885 .062 18.334)',
  },
  'Приостановлен': {
    backgroundColor: 'oklch(.954 .038 75.164)',
    textColor: 'oklch(.553 .195 38.402)',
    border: 'oklch(.901 .076 70.697)',
  },
};

export const getStatusColors = (status: TStatus) => {
  return statusConfig[status];
};