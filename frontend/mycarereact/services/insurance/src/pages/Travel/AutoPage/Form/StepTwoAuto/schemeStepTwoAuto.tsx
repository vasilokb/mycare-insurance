import { getNYearsAgoDate } from 'shared/utils/Date/dateUtils';
import { z } from 'zod';
import { DocumentSchema } from '../../validator/DocumentSchema';
import profileSchema from '../../validator/ProfileSchema';

const defaultValidationSchema = z.date({
  errorMap: (issue) => {
    return {
      message: issue.code === 'invalid_date' ? 'Некорректная дата' : 'Пожалуйста, заполните поле',
    };
  },
});

export const schemeStepTwoAuto = z
  .object({
    countryTravel: z.string({ required_error: 'Необходимо заполнить форму' }),
    agreement: z
      .boolean({ required_error: 'Необходимо дать согласие на обработку данных' })
      .refine((isAgreement) => isAgreement, {
        message: 'Необходимо дать согласие на обработку данных',
      }),
    firstName: profileSchema,
    lastName: profileSchema,
    middleName: profileSchema,
    dateOfBirth: defaultValidationSchema
      .max(getNYearsAgoDate(18), 'Минимальный возраст - 18 лет')
      .min(getNYearsAgoDate(70), 'Максимальный возраст - 70 лет'),
  })
  .merge(DocumentSchema);
