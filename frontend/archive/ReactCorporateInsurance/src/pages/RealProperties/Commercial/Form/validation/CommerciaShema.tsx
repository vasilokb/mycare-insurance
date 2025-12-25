import z from 'zod';
import { FormErrorMap } from 'pages/FinancialRisks/ApplicationFilling/validation/errorMap';
import customStringSchema from 'pages/CorporateRisks/ConstructionInstallationWorks/Form/validation/helperSchema/profileNameConstructionSchema';
import { getNYearsAgoDate } from 'shared/utils/Date/dateUtils';
import { DocumentRepresentativeCompanySchema } from 'pages/CorporateRisks/ConstructionInstallationWorks/Form/validation/helperSchema/DocumentRepresentativeCompanySchema';
import { BasicDocumentShema } from 'pages/CorporateRisks/ConstructionInstallationWorks/Form/validation/helperSchema/BasicDocumentShema';
import { ProfileCompanySchema } from 'pages/CorporateRisks/ConstructionInstallationWorks/Form/validation/helperSchema/ProfileCompanySchema';
import { AddressSchema } from 'shared/validation/schemes/AddressSchema';
import { ContactsSchema } from 'shared/validation/schemes/ContactsSchema';
import { InsuredPeriodSchema } from 'pages/CorporateRisks/ConstructionInstallationWorks/Form/validation/helperSchema/InsuredPeriodSchema';

//const mikroApSchema = z.object({
//     accessMode: AccessModeEnum.extract(['mikrotikApi']), // only mikrotikApi
//     apiUsername: z.string(),
//     apiPassword: z.string(),
//     apiVersion: ApiVersionEnum,
//     community: z.string(),
// })
//
// const otherApSchema = z.object({
//     accessMode: AccessModeEnum.exclude(['mikrotikApi']), // everything but mikrotikApi
//     apiUsername: z.string().optional(),
//     apiPassword: z.string().optional(),
//     apiVersion: ApiVersionEnum,
//     community: z.string().optional(),
// })
//
// const createApSchema = z.union([mikroApSchema, otherApSchema])

export const CommercialSchema = z
  .object({
    insuranceCity: z.string({ required_error: 'Заполните поля' }),
    insuranceSquare: z
      .string({ required_error: 'Поле обязательно к заполнению' })
      .regex(/^\d{1,5}?$/, 'Максимум 5 цифр')
      .refine((square) => parseInt(square) > 0, {
        message: 'Площадь должна быть положительной',
      }),
    typeOffice: z.string({ required_error: 'Заполните поля' }),

    agreement: z.boolean({ errorMap: FormErrorMap }).refine((isAgreement) => isAgreement, {
      message: 'Необходимо дать согласие на обработку данных',
    }),

    moveAbleTransport: z
      .object({
        moveAble: z.boolean().optional(),
        insuranceSumMoveable: z
          .string({ required_error: 'Поле обязательно к заполнению' })
          .regex(/^\d{1,10}?$/, 'Максимум 10 цифр')
          .refine((square) => parseInt(square) > 0, {
            message: 'Сумма должна быть положительной',
          })
          .optional(),
      })
      .refine(
        (value) =>
          (value.moveAble && value.insuranceSumMoveable) ||
          (!value.moveAble && !value.insuranceSumMoveable),
        {
          message: 'Заполните поле',
          path: ['insuranceSumMoveable'],
        }
      ),

    typeRisk: z
      .object({
        fire: z.boolean(),
        water: z.boolean(),
      })
      .partial()
      .refine((data) => !!data.fire || !!data.water, {
        message: 'Необходимо заполнить хотя бы 1 чекбокс',
        path: ['fire'],
      }),

    firstName: customStringSchema,
    lastName: customStringSchema,
    middle: customStringSchema,
    dateOfBirth: z
      .date({ errorMap: FormErrorMap })
      .min(getNYearsAgoDate(70), 'Максимальный возраст - 70 лет')
      .max(getNYearsAgoDate(18), 'Минимальный возраст - 18 лет'),
    jobTitle: z
      .string({ required_error: 'Поле обязательно к заполнению' })
      .min(1, 'Минимум - 1 символ')
      .max(50, 'Не может быть длинее 50 символов')
      .regex(/^[А-ЯЁа-яё]+(-[А-ЯЁа-яё\s-]+)*$/, 'Используйте только кирилицу')
      .refine(
        (value) => !/(--|\s{2,})/.test(value),
        'Не допускаются подряд два или более тире или пробелов.'
      ),
  })
  .merge(DocumentRepresentativeCompanySchema)
  .merge(BasicDocumentShema)
  .merge(ProfileCompanySchema)
  .merge(AddressSchema)
  .merge(ContactsSchema)
  .merge(InsuredPeriodSchema);
