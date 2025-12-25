import { FormProvider, useForm } from 'react-hook-form';
import { FC } from 'react';

type Props = {
  children: React.ReactElement;
  defaultValues?: Record<string, string>;
};

type Inputs = {
  testName: string;
  testSurname: string;
  testEmail: string;
};

export const FormWrapper: FC<Props> = ({ children, defaultValues }) => {
  const formMethods = useForm<Inputs>({
    defaultValues: defaultValues ?? {
      testName: 'string',
      testSurname: 'string',
      testEmail: 'string',
    },
  });

  return <FormProvider {...formMethods}>{children}</FormProvider>;
};

export const formWrapperCreator = (defaultValues?: Record<string, string>) => {
  const Wrapper: FC<Props> = ({ children }) => {
    return <FormWrapper defaultValues={defaultValues}>{children}</FormWrapper>;
  };

  return Wrapper;
};
