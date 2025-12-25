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

const defaultValidationSchema = z.date({
  errorMap: (issue) => {
    return {
      message: issue.code === 'invalid_date' ? 'Некорректная дата' : 'Пожалуйста, заполните поле',
    };
  },
});

export const BuildingSchema = z
  .object({
    insuranceCity: z.string({ required_error: 'Заполните поля' }),
    yearOfConstruction: defaultValidationSchema.superRefine((year, ctx) => {
      const past = new Date();
      past.setFullYear(1929);
      if (year < past) {
        ctx.addIssue({
          code: z.ZodIssueCode.custom,
          message: 'Год должен быть больше 1930',
        });
      }
      if (year > new Date()) {
        ctx.addIssue({
          code: z.ZodIssueCode.custom,
          message: 'Год должен быть не больше текущего года',
        });
      }
    }),
    buildingsSquare: z
      .string({ required_error: 'Поле обязательно к заполнению' })
      .regex(/^\d{1,5}?$/, 'Максимум 5 цифр')
      .refine((square) => parseInt(square) > 0, {
        message: 'Площадь должна быть положительной',
      }),
    agreement: z.boolean({ errorMap: FormErrorMap }).refine((isAgreement) => isAgreement, {
      message: 'Необходимо дать согласие на обработку данных',
    }),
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
      .max(50, 'Не может быть длинее 50 символов')
      .regex(/^[А-ЯЁа-яё]+(-[А-ЯЁа-яё]+){0,}$/, 'Используйте только кирилицу')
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
