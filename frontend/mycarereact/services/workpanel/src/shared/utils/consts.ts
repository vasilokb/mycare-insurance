import { AlertColor } from '@mui/material';
import { TInsuranceStatus, TPaymentFrequency, TPaymentStatus, TProgramType } from './../types';

export const CYRILLIC_LABELS = {
  policyId: 'Номер полиса',
  policyDuration: 'Срок действия',
  insuredPerson: 'Застрахованный',
  insuredPeople: 'Застрахованные',
  rate: 'Тариф',
  propertyAddress: 'Адрес недвижимости',
  insuredSum: 'Страховая сумма',
  annualPayment: 'Ежегодный платеж',
  legalAddress: 'Юридический адрес',
  DMS: 'ДМС',
  travel: 'Путешествие',
  apartment: 'Квартира',
  Risks: 'Риски',
  insuranceType: 'Вид страхования',
  insuranceCode: 'Код страхования',
};

export const FORM_FIELD_LABELS: Record<string, string> = {
  'addressPost.country': 'Страна',
  'addressPost.district': 'Район',
  'addressPost.city': 'Город',
  'addressPost.street': 'Улица',
  'addressPost.house': 'Дом',
  'addressPost.porch': 'Подъезд',
  'addressPost.apartment': 'Квартира',
  'addressRegistration.country': 'Страна',
  'addressRegistration.district': 'Район',
  'addressRegistration.city': 'Город',
  'addressRegistration.street': 'Улица',
  'addressRegistration.house': 'Дом',
  'addressRegistration.porch': 'Подъезд',
  'addressRegistration.apartment': 'Квартира',
  email: 'Email',
  password: 'Пароль',
  repeatPassword: 'Повторите пароль',
  firstName: 'Имя',
  lastName: 'Фамилия',
  middleName: 'Отчество',
  position: 'Должность',
  dateOfBirth: 'Дата рождения',
  phone: 'Номер телефона',
  companyName: 'Название компании',
  INN: 'ИНН',
  OGRN: 'ОГРН',
  KPP: 'КПП',
  bank: 'Банк',
  accountNumber: 'Номер счета',
  fullName: 'Полное наименование',
  shortName: 'Сокращенное наименомание',
  documentSeries: 'Серия',
  documentNumber: 'Номер',
  issuedBy: 'Кем выдан',
  issuedDate: 'Дата выдачи',
  expirationDate: 'Срок действия',
  documentDuration: 'Срок действия',
  country: 'Страна',
  region: 'Область',
  district: 'Район',
  locality: 'Населенный пункт',
  city: 'Город',
  office: 'Офис',
  street: 'Улица',
  house: 'Дом',
  porch: 'Подъезд',
  apartment: 'Квартира',
  sameAddress: 'Адрес проживания совпадает с адресом регистрации',
  basisType: 'Тип документа',
  basisNumber: 'Номер документа',
  basisStartDate: 'Начало действия',
  basisEndDate: 'Окончание действия',
};

export type TFormFieldLabel = keyof typeof FORM_FIELD_LABELS;

export const paymentFrequency: { [key in TPaymentFrequency]: string } = {
  ONCE_IN_MONTH: 'Раз в месяц',
  ONCE_IN_THREE_MONTHS: 'Раз в три месяца',
  ONCE_IN_SIX_MONTHS: 'Раз в полгода',
  ONCE_IN_TWELVE_MONTHS: 'Раз в год',
};
export const insuranceStatuses: { [key in TInsuranceStatus]: string } = {
  APPROVED: 'Одобрено',
  CANCELLED: 'Отменено',
  PENDING: 'На рассмотрении',
  REJECTED: 'Отклонено',
};

export const PoliciesStatuses: { [key in TPaymentStatus]: string } = {
  PAID: 'Оплачено',
  PENDING: 'Ожидает оплаты',
  FAILED: 'Неудачная оплата',
};

export const alertStatusColorMap: Record<TInsuranceStatus, AlertColor> = {
  APPROVED: 'success',
  CANCELLED: 'warning',
  PENDING: 'info',
  REJECTED: 'error',
};

export const programType: Record<TProgramType, string> = {
  BASIC: 'Базовая',
  CLASSIC: 'Полная',
  MAXIMUM: 'Максимальная',
};
