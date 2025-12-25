import z from 'zod';
import { AddressSchema } from 'shared/validation/schemes/AddressSchema';
import { ContactsSchema } from 'shared/validation/schemes/ContactsSchema';
import { FormErrorMap } from 'pages/FinancialRisks/ApplicationFilling/validation/errorMap';
import { getNYearsAgoDate } from 'shared/utils/Date/dateUtils';

import { DocumentRepresentativeCompanySchema } from 'pages/CorporateRisks/ConstructionInstallationWorks/Form/validation/helperSchema/DocumentRepresentativeCompanySchema';
import { BasicDocumentShema } from 'pages/CorporateRisks/ConstructionInstallationWorks/Form/validation/helperSchema/BasicDocumentShema';
import { ProfileCompanySchema } from 'pages/CorporateRisks/ConstructionInstallationWorks/Form/validation/helperSchema/ProfileCompanySchema';
import { InsuredPeriodSchema } from 'pages/CorporateRisks/ConstructionInstallationWorks/Form/validation/helperSchema/InsuredPeriodSchema';
import customStringSchema from 'pages/CorporateRisks/ConstructionInstallationWorks/Form/validation/helperSchema/profileNameConstructionSchema';

export const ConstructionInstallationSchema = z
  .object({
    insuranceCity: z.string({ errorMap: FormErrorMap }),
    insuranceSquare: z
      .string({ required_error: 'Поле обязательно к заполнению' })
      .regex(
        /^\d{1,5}(\.\d{1,2})?$/,
        'Введите число в формате: до 5 цифр и максимум 2 знака после запятой'
      )
      .refine((val) => {
        const parts = val.split('.');
        return parts[0].length + (parts[1] ? parts[1].length : 0) <= 5;
      }, 'Общая длина (целая + дробная часть) не должна превышать 5 цифр')
      .refine((value) => {
        return !value.startsWith('0');
      }, 'Значение не может начинаться с 0')
      .transform((val) => parseFloat(val)),
    typeRisk: z.boolean(),
    paymentFrequency: z.string({ required_error: 'Пожалуйста, заполните поле' }),
    insuranceSum: z
      .string({ required_error: 'Поле обязательно к заполнению' })
      .regex(
        /^\d{1,13}(\.\d{1,2})?$/,
        'Введите число в формате: до 13 цифр и максимум 2 знака после запятой'
      )
      .refine((val) => {
        const parts = val.split('.');
        return parts[0].length + (parts[1] ? parts[1].length : 0) <= 13;
      }, 'Общая длина (целая + дробная часть) не должна превышать 13 цифр')
      .refine((value) => {
        return !value.startsWith('0');
      }, 'Значение не может начинаться с 0')
      .transform((val) => parseFloat(val)),
    insuranceType: z.string({ required_error: 'Поле обязательно к заполнению' }),
    firstName: customStringSchema,
    lastName: customStringSchema,
    middle: customStringSchema,
    dateOfBirth: z
      .date({ errorMap: FormErrorMap })
      .min(getNYearsAgoDate(70), 'Максимальный возраст - 70 лет')
      .max(getNYearsAgoDate(18), 'Минимальный возраст - 18 лет'),
    jobTitle: z
      .string({ required_error: 'Поле обязательно к заполнению' })
      .max(50, 'Не может быть длинее 50 символов')
      .regex(/^[А-ЯЁа-яё]+(-[А-ЯЁа-яё]+){0,}$/, 'Используйте только кирилицу')
      .refine(
        (value) => !/(--|\s{2,})/.test(value),
        'Не допускаются подряд два или более тире или пробелов.'
      ),
    applicationDocument: z.instanceof(FileList, { message: 'Загрузите файл' }),
    agreement: z.boolean({ errorMap: FormErrorMap }).refine((isAgreement) => isAgreement, {
      message: 'Необходимо дать согласие на обработку данных',
    }),
    typePeriod: z.string({ required_error: 'Пожалуйста, заполните поле' }),
  })
  .merge(DocumentRepresentativeCompanySchema)
  .merge(BasicDocumentShema)
  .merge(ProfileCompanySchema)
  .merge(AddressSchema)
  .merge(ContactsSchema)
  .merge(InsuredPeriodSchema);
