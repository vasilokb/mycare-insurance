export const SESSION_STORAGE_DATA_KEY = 'dms-form-data';
import { insuranceRoutes } from 'shared/utils/routes/insurance';

export const OPTIONS_PERIOD = [
  { value: 'perMonth', title: 'Раз в месяц', period: 1, templates: 'ONCE_IN_MONTH' },
  { value: 'perThreeMonth', title: 'Раз в 3 месяца', period: 3, templates: 'ONCE_IN_THREE_MONTHS' },
  { value: 'perSixMonth', title: 'Раз в 6 месяцев', period: 6, templates: 'ONCE_IN_SIX_MONTHS' },
  {
    value: 'perTwelveMonth',
    title: 'Раз в 12 месяцев',
    period: 12,
    templates: 'ONCE_IN_TWELVE_MONTHS',
  },
];

export const PAYMENT_FREQUENCY = {
  1: 'ONCE_IN_MONTH',
  3: 'ONCE_IN_THREE_MONTHS',
  6: 'ONCE_IN_SIX_MONTHS',
  12: 'ONCE_IN_TWELVE_MONTHS',
};

export const DMS_TYPE = {
  Максимальный: 'MAXIMUM',
  Полный: 'FULL',
  Базовый: 'BASE',
};

export const LINKS = [
  { text: 'Домашняя страница', to: '/' },
  { text: 'Ваш ДМС', to: insuranceRoutes.health.dms.promo },
  { text: 'Оформление ДМС', to: '' },
];

export const CITIES = [
  { value: 'Москва', label: 'Москва' },
  { value: 'Санкт-Петербург', label: 'Санкт-Петербург' },
  { value: 'Нижний Новгород', label: 'Нижний Новгород' },
  { value: 'Екатеринбург', label: 'Екатеринбург' },
  { value: 'Новосибирск', label: 'Новосибирск' },
  { value: 'Ростов-на-Дону', label: 'Ростов-на-Дону' },
  { value: 'Казань', label: 'Казань' },
  { value: 'Саратов', label: 'Саратов' },
  { value: 'Самара', label: 'Самара' },
  { value: 'Челябинск', label: 'Челябинск' },
  { value: 'Красноярск', label: 'Красноярск' },
  { value: 'Хабаровск', label: 'Хабаровск' },
  { value: 'Владивосток', label: 'Владивосток' },
];

export const TYPE_INSURANCE = [
  {
    label: 'КАСКО',
    value: 'CASCO',
  },
  {
    label: 'ОСАГО',
    value: 'OSAGO',
  },
  {
    label: 'Green card',
    value: 'GREEN',
  },
  {
    label: 'Blue card',
    value: 'BLUE',
  },
];

export type ServicesName =
  | 'polyclinicServices'
  | 'dentalCare'
  | 'emergencyHospitalization'
  | 'callingDoctorAtHome'
  | 'emergencyMedicalCare';

type Service = {
  label: string;
  name: ServicesName;
  checked: boolean;
};

export const SERVICES: Record<ServicesName, Service> = {
  polyclinicServices: {
    label: 'Поликлиническое обслуживание*',
    name: 'polyclinicServices',
    checked: true,
  },
  dentalCare: {
    label: 'Стоматологическое обслуживание',
    name: 'dentalCare',
    checked: false,
  },
  emergencyHospitalization: {
    label: 'Экстренная госпитализация',
    name: 'emergencyHospitalization',
    checked: false,
  },
  emergencyMedicalCare: {
    label: 'Скорая медицинская помощь',
    name: 'emergencyMedicalCare',
    checked: false,
  },
  callingDoctorAtHome: {
    label: 'Вызов врача на дом*',
    name: 'callingDoctorAtHome',
    checked: true,
  },
};

export const TITLE = 'Добровольное медицинское страхование';

export const SUBTITLE = `Полис ДМС позволит вам пользоваться качественной медицинской помощью, включая
поликлиническое обслуживание, телемедицину, скорую помощь и экстренную госпитализацию
в лучших клиниках и стационарах. Купите онлайн и начните пользоваться`;

export const AUTO_TYPES = [
  { label: 'BASIC', value: 'ДТП, угон' },
  { label: 'COMPREHENSIVE', value: 'BASIC + вандализм, возгорание, природные катаклизмы' },
  { label: 'MAXIMUM', value: 'COMPREHENSIVE + столкновение с животными, падение деревьев' },
];

export const CITIES_CAR_INSURANCE = [
  { value: 'Москва, Санкт-Петербург', label: 'Москва, Санкт-Петербург' },
  { value: 'Столицы регионов', label: 'Столицы регионов' },
  { value: 'Другие города', label: 'Другие города' },
];

export const CAR_TYPE_INSURANCE = [
  { label: 'Легковой автомобиль', value: 'CAR' },
  { label: 'Грузовой автомобиль', value: 'CARGO' },
  { label: 'Микроавтобус', value: 'BUS' },
  { label: 'Прицеп', value: 'TRAILER' },
  { label: 'Мотоцикл', value: 'MOTORBIKE' },
];
