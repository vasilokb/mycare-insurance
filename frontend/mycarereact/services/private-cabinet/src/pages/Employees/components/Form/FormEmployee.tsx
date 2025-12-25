import { zodResolver } from '@hookform/resolvers/zod';
import { FormProvider, useForm } from 'react-hook-form';
import { Box } from '@mui/material';
import { BlockFormEmployee } from '../BlockFormEmployee/BlockFormEmployee';
import { StepOneEmployee } from './StepOneEmployee/StepOneEmployee';
import { StepTwoEmployee } from './StepTwoEmployee/StepTwoEmployee';
import { EmployeeScheme } from 'shared/validation/EmployeeScheme';

interface IProps {
  method?: string;
}

export const FIRST_STEP_FIELDS: string[] = [
  'lastName',
  'firstName',
  'middleName',
  'dateOfBirth',
  'phone',
];
export const SECOND_STEP_FIELDS: string[] = ['email', 'password', 'repeatPassword'];

export const FormEmployee = ({ method }: IProps) => {
  const methods = useForm({
    resolver: zodResolver(EmployeeScheme),
    mode: 'all',
  });

  return (
    <FormProvider {...methods}>
      <Box component='form'>
        <BlockFormEmployee
          StepOne={StepOneEmployee}
          StepTwo={StepTwoEmployee}
          fieldsStepOne={FIRST_STEP_FIELDS}
          fieldsStepTwo={SECOND_STEP_FIELDS}
          method={method}
        />
      </Box>
    </FormProvider>
  );
};
