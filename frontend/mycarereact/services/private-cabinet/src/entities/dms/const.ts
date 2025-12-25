import { TDmsType } from './types';

export const dmsApiUrl: string = 'http://172.17.1.36:8765/api/v1/dms-service/';

export const dmsType: Record<TDmsType, string> = {
  BASIC: 'Базовый',
  COMPREHENSIVE: 'Полный',
  MAXIMUM: 'Максимальный',
};

export const TITLE = 'Заявление на страховую выплату (ДМС)';
