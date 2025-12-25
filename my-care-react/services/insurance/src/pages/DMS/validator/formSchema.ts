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
import { DMSFormErrorMap } from './errorMap';
import { DMSnameSchema } from './fieldSchemas';

const dateOfBirth = z.date({
  errorMap: (issue) => ({
    message: issue.code === 'invalid_date' ? 'Некорректная дата' : 'Пожалуйста, заполните поле',
  }),
});

export const DmsSchema = z
  .object({
    firstNameOfInsured: DMSnameSchema,
    lastNameOfInsured: DMSnameSchema,
    middleNameOfInsured: middleNameSchema,
    genderOfInsured: z.string({ errorMap: DMSFormErrorMap }),
    dateOfBirthOfInsured: dateOfBirth
      .min(getNYearsAgoDate(70), 'Максимальный возраст - 70 лет')
      .max(getNMonthAgoDate(18), 'Для вашего возраста пока нет доступных программ'),
    insuranceCity: z.string({ errorMap: DMSFormErrorMap }),
    polyclinicServices: z.boolean(),
    dentalCare: z.boolean().optional(),
    emergencyHospitalization: z.boolean().optional(),
    emergencyMedicalCare: z.boolean().optional(),
    callingDoctorAtHome: z.boolean(),
    paymentFrequency: z.string(),
    insuranceStartDate: z
      .date({ errorMap: DMSFormErrorMap })
      .min(
        getDateNDaysAfterDate(new Date(), 14),
        'Дата начала не может быть раньше чем 14 дней после оформления заявки'
      ),
    insuranceEndDate: z.date({ errorMap: DMSFormErrorMap }).optional(),

    agreement: z.boolean({ errorMap: DMSFormErrorMap }).refine((isAgreement) => isAgreement, {
      message: 'Необходимо дать согласие на обработку данных',
    }),
  })
  .merge(AddressSchema)
  .merge(ContactsSchema)
  .merge(PassportSchema)
  .merge(PolicyHolderSchema);
