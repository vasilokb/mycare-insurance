import { getDayBetweenDate } from 'pages/Travel/AutoPage/utils/utils';
import { TypeAirocraft, TypeInstalment } from '../types/EnumsAviation';
import { IGetPriceAviation } from '../types/TypesAviation';

export const getSumCoefficients = (props: string): number => {
  switch (props) {
    case '1000000':
      return 1;
    case '2000000':
      return 1.2;
    case '3000000':
      return 1.4;
    default:
      return 1;
  }
};
export const getInsuranceCoefficients = (prop: IGetPriceAviation): number => {
  if (prop.personalItems && prop.medicine) {
    return 1.2;
  } else if (prop.medicine) {
    return 1.1;
  } else if (prop.personalItems) {
    return 1.1;
  } else {
    return 1;
  }
};

export const getInsuranceSumm = (props: IGetPriceAviation) =>
  Number(TypeAirocraft[props.aircraftType]) *
  getSumCoefficients(props.sumInsured) *
  (props.crewCount * 1.1) *
  getSumCoefficients(props.amountOneCrew) *
  (props.passengersCount * 1.1) *
  getSumCoefficients(props.amountOnePass) *
  getDayBetweenDate(props.startDate, props.endDate);

export const getSumm = (props: IGetPriceAviation) =>
  getInsuranceSumm(props) * getInsuranceCoefficients(props);

export const getCellOnePay = (props: IGetPriceAviation) =>
  String((getInsuranceSumm(props) / Number(TypeInstalment[props.paymentFrequency])).toFixed(2));

export const getDayAfterDate = (data: Date) => {
  const cloneDate = new Date(data.getTime());
  cloneDate.setDate(cloneDate.getDate() + 1);
  return cloneDate;
};
