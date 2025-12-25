import { TAutoCategory, TAutoInsuranceType } from './types';

export const autoApiUrl = 'http://172.17.1.36:8765/api/v1/auto-service/';

export const autoCategory: { [key in TAutoCategory]: string } = {
  CAR: 'Легковой автомобиль',
  CARGO: 'Грузовой автомобиль',
  BUS: 'Микроавтобус',
  TRAILER: 'Прицеп',
  MOTORBIKE: 'Мотоцикл',
};

export const autoInsuranceType: { [key in TAutoInsuranceType]: string } = {
  BLUE: 'Голубая карта',
  CASCO: 'КАСКО',
  GREEN: 'Зеленая карта',
  OSAGO: 'ОСАГО',
};

export const TITLE = 'Заявление на страховую выплату (авто)';
