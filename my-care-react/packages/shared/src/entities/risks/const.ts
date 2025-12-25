import {
  TCargoPeriod,
  TCargoRegion,
  TCargoTransportType,
  TCargoType,
  TConstructionRegion,
  TConstructionType,
  TRiskProgramType,
} from './types';

export const risksApiUrl = 'http://172.17.1.36:7008/api/v1/risks-service/';

export const riskProgramType: Record<TRiskProgramType, string> = {
  CARGO: 'ПРОГРАММА СТРАХОВАНИЯ СТРОИТЕЛЬНО-МОНТАЖНЫХ РАБОТ',
  CONSTR: 'ПРОГРАММА СТРАХОВАНИЯ ГРУЗОВ',
  RESPONSIBILITY: 'ПРОГРАММА СТРАХОВАНИЯ ОТВЕТСВЕННОСТИ',
};

export const constructionType: Record<TConstructionType, string> = {
  AN_OBJECT_OF_UNFINISHED_CONSTRUCTION:
    'ОБЪЕКТ НЕЗАВЕРШЕННОГО СТРОИТЕЛЬСТВА( ЗДАНИЕ, СТРОЕНИЕ, СООРУЖЕНИЕ, СТРОИТЕЛЬСТВО КОТОРОГО НЕ ЗАВЕРШЕНО)',
  CONSTRUCTION_SITES:
    'СТРОЙПЛОЩАДКИ (ВРЕМЕННЫЕ ЗДАНИЯ И СООРУЖЕНИЯ, СКЛАДСКИЕ ПОМЕЩЕНИЯ, СТРОИТЕЛЬНЫЕ ЛЕСА, ИНЖЕНЕРНЫЕ КОММУНИКАЦИИ И Т.П.)',
  RESIDENTIAL_BUILDINGS: 'ЖИЛЫЕ ЗДАНИЯ (РЕКОНСТРУКЦИЯ)',
  NON_RESIDENTIAL_BUILDINGS: 'НЕ ЖИЛЫЕ ЗДАНИЯ (РЕКОНСТРУКЦИЯ)',
};

export const constructionRegion: Record<TConstructionRegion, string> = {
  EDGE: 'КРАЙ',
  REGION: 'ОБЛАСТЬ',
  REPUBLIC: 'РЕСПУБЛИКА',
  CITY: 'ГОРОД',
};

export const cargoType: Record<TCargoType, string> = {
  DANGEROUS: 'ОПАСНЫЙ',
  OVERSIZED: 'НЕГАБАРИТНЫЙ',
  PERISHABLE: 'СКОРОПОРТЯЩИЙСЯ',
  STANDART: 'СТАНДАРТНЫЙ',
};

export const cargoRegion: Record<TCargoRegion, string> = {
  RF: 'РФ',
  CHINA: 'КИТАЙ',
  EAEU: 'ЕАЭС',
};
export const cargoTransportType: Record<TCargoTransportType, string> = {
  RAILWAY: 'ЖЕЛЕЗНОДОРОЖНЫЙ',
  AIR: 'ВОЗДУШНЫЙ',
  AUTOMOBILE: 'АВТОМОБИЛЬНЫЙ',
  COMBINED: 'КОМБИНИРОВАННЫЙ',
};
export const cargoPeriod: Record<TCargoPeriod, string> = {
  ONE_TIME: 'РАЗОВАЯ',
  MANY_TIME: 'ПОСТОЯННАЯ',
};
