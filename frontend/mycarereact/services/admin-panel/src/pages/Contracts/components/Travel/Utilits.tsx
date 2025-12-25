import { ITravelData } from 'pages/Contracts/types/typesTravel';
import { Params } from 'react-router-dom';
export function Agreement(data: ITravelData[], params: Readonly<Params<string>>) {
  const agreement = data?.find((agr) => agr.travelInsuranceId === params.idtravel);
  return agreement;
}
export const ConverDate = (prop: string) => {
  if (prop?.length < 10) {
    throw new Error('Input string is too short');
  }
  const day = `${prop[0]}${prop[1]}`;
  const month = `${prop[3]}${prop[4]}`;
  const year = `${prop[6]}${prop[7]}${prop[8]}${prop[9]}`;
  return `${year}-${month}-${day}`;
};
export const CountDay = (result: ITravelData) => {
  const date = new Date(`${ConverDate(result.startDate)}T00:00:00`);
  const date2 = new Date(`${ConverDate(result.endDate)}T00:00:00`);

  const millisecondsDifference = date2.getTime() - date.getTime();

  const count = millisecondsDifference / (1000 * 60 * 60 * 24);
  return count;
};

// eslint-disable-next-line consistent-return
export const ConvertTarif = (result: ITravelData): 'БАЗОВЫЙ' | 'КЛАССИЧЕСКИЙ' | 'МАКСИМАЛЬНЫЙ' => {
  switch (result.travelProgramType) {
    case 'BASIC':
      return 'БАЗОВЫЙ';

      break;
    case 'CLASSIC':
      return 'КЛАССИЧЕСКИЙ';

      break;
    case 'MAXIMUM':
      return 'МАКСИМАЛЬНЫЙ';

      break;
    default:
      return 'БАЗОВЫЙ';
      break;
  }
};
