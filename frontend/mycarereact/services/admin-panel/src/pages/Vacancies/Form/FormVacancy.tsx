import { zodResolver } from '@hookform/resolvers/zod';
import { FormProvider, useForm } from 'react-hook-form';
import { VacancyScheme } from '../validator/schemeVacancy';
import { Box } from '@mui/material';
import { BlockFormVacancies } from '../components/BlockFormVacancy/BlockFormVacancy';
import { StepOneVacancies } from './StepOneVacancy/StepOneVacancy';
import { StepTwoVacancies } from './StepTwoVacancy/StepTwoVacancy';
import { StepThreeVacancies } from './StepThreeVacancy/StepThreeVacancy';
import { IVacancy } from '@packages/shared/src/entities/info';
import { formatDateToBackend } from 'shared/utils/Date/formatDateToBack';
import { FIRST_STEP_FIELDS, SECOND_STEP_FIELDS, THIRD_STEP_FIELDS } from '../types/const';

interface FormVacanciesProps {
  vacancy?: IVacancy;
  method: string;
}

export const FormVacancies = (props: FormVacanciesProps) => {
  const methods = useForm({
    defaultValues: {
      ...props.vacancy,
      education: props.method === 'POST' ? props.vacancy?.education : 'Описание образования',
      experience: props.method === 'POST' ? props.vacancy?.experience : 'Описание опыта',
      skills: props.method === 'POST' ? props.vacancy?.skills : 'Описание навыков',
      publicationDate: formatDateToBackend(Date()),
      contact: {
        contactId: 'contactId',
        firstName: 'firstName',
        lastName: 'lastName',
        email: 'qweqwe@mail.ru',
        phoneNumber: 'qweqweqwe',
        telegram: 'telegram',
      },
      contactName: 'contactName',
      contactDto: {
        firstName: 'firstName',
        lastName: 'lastName',
        email: 'mail@mail.ru',
        phoneNumber: '+123123',
        telegram: 'telegram',
      },
      updateVacancyToOfficeRequestDto: {
        officeName: 'Офис на Немиге',
      },
      updateVacancyToContactRequestDto: {
        lastName: 'Колесников Ю.П.',
      },
    },
    resolver: zodResolver(VacancyScheme),
    mode: 'all',
  });

  return (
    <FormProvider {...methods}>
      <Box component='form'>
        <BlockFormVacancies
          StepOne={StepOneVacancies}
          StepTwo={StepTwoVacancies}
          StepThree={StepThreeVacancies}
          fieldsStepOne={FIRST_STEP_FIELDS}
          fieldsStepTwo={SECOND_STEP_FIELDS}
          fieldsStepThree={THIRD_STEP_FIELDS}
          method={props.method}
        />
      </Box>
    </FormProvider>
  );
};
