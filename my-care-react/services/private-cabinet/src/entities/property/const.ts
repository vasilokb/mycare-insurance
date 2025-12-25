import { TPropertyType, TPropertyUsageType, TPropertyWallMaterial } from './types';

export const propertyApiUrl = 'http://172.17.1.36:7005/api/v1/property-service/';

export const propertyUsageType: { [key in TPropertyUsageType]: string } = {
  SELF: 'Собственное проживание',
  FOR_RENT: 'Сдача в аренду',
  PERSONAL_NON_RESIDENTIAL: 'Личное нежилое строение',
  OFFICE: 'Офис',
  RETAIL: 'Торговые помещения',
  PRODUCTION: 'Производственные помещения',
  STOCK: 'Склад',
  ENTERTAINMENT: 'Помещения для досуга',
};

export const propertyType: { [key in TPropertyType]: string } = {
  HOUSE_PROPERTY: 'Дом',
  APARTMENT_PROPERTY: 'Квартира',
  COMMERCIAL_PROPERTY: 'Коммерческая недвижимость',
  BUILDING_PROPERTY: 'Здание',
};
export const propertyTypeWallMaterial: { [key in TPropertyWallMaterial]: string } = {
  WOODEN: 'Деревянное',
  BRICK: 'Кирпич',
  FERROCONCRETE: 'Железобетон',
  GKBLOCK: 'Газосиликатный блок',
  MIXED: 'Смешанное',
};
