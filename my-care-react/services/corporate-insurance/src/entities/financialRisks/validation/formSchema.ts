import {
  getDateNDaysAfterDate,
  getNMonthAgoDate,
  getNYearsAgoDate,
} from 'shared/utils/Date/dateUtils';
import { AddressSchema } from 'shared/validation/schemes/AddressSchema';
import { ContactsSchema } from 'shared/validation/schemes/ContactsSchema';
import { middleNameSchema } from 'shared/validation/schemes/fieldSchemas';
import { PassportSchema } from 'shared/validation/schemes/PassportSchema';
import { PolicyHolderSchema } from 'shared/validation/schemes/PolicyHolderSchema';
import z from 'zod';
import { FormErrorMap } from './errorMap';
import { nameSchema } from './NameSchema';

export const DmsSchema = z
  .object({
    firstNameOfInsured: nameSchema,
    lastNameOfInsured: nameSchema,
    genderOfInsured: z.string({ errorMap: FormErrorMap }),
    middleNameOfInsured: middleNameSchema,
    dateOfBirthOfInsured: z
      .date({ errorMap: FormErrorMap })
      .min(getNYearsAgoDate(70), 'Максимальный возраст - 70 лет')
      .max(getNMonthAgoDate(1), 'Минимальный возраст - 1 месяц с даты рождения'),
    insuranceCity: z.string({ errorMap: FormErrorMap }),
    polyclinicServices: z.boolean(),
    dentalCare: z.boolean().optional(),
    emergencyHospitalization: z.boolean().optional(),
    emergencyMedicalCare: z.boolean().optional(),
    callingDoctorAtHome: z.boolean(),
    paymentFrequency: z.string(),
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
    insuranceStartDate: z
      .date({ errorMap: FormErrorMap })
      .min(
        getDateNDaysAfterDate(new Date(), 14),
        'Дата начала не может быть раньше чем 14 дней после оформления заявки'
      ),
    insuranceEndDate: z.date({ errorMap: FormErrorMap }).optional(),

    agreement: z.boolean({ errorMap: FormErrorMap }).refine((isAgreement) => isAgreement, {
      message: 'Необходимо дать согласие на обработку данных',
    }),
  })
  .merge(AddressSchema)
  .merge(ContactsSchema)
  .merge(PassportSchema)
  .merge(PolicyHolderSchema);
