import { Box } from '@mui/material';
import { InfoBlock } from './components/InfoBlock/InfoBlock';
import { FormBlock } from '../../components/FormBlock/FormBlock';
import { FormProvider, SubmitHandler, useForm } from 'react-hook-form';
import { LINKS, SESSION_STORAGE_DATA_KEY, SUBTITLE, TITLE } from './const';
import { DmsForm } from './types/formTypes';
import { zodResolver } from '@hookform/resolvers/zod';
import { adaptFormValues } from './utils/adaptFormValues';
import { createContext, useContext, useState } from 'react';
import { PageWithAnimation } from 'shared/ui/PageWithAnimation/PageWithAnimation';
import { ModalContext } from 'providers/ModalProvider';
import { RequestSuccess } from 'shared/ui/ModalContent/RequestSuccess/RequestSuccess';
import { adaptDataToBackend } from './utils/adaptDataToBackend';
import { FormFillingPageContainer } from 'shared/ui/FormFillingPageBlocks/FormFillingPageContainer/FormFillingPageContainer';
import { DmsSchema } from './validation/formSchema';
import { Step1 } from 'pages/FinancialRisks/ApplicationFilling/components/FormBlock/components/Step1/Step1';
import { Step2 } from 'pages/FinancialRisks/ApplicationFilling/components/FormBlock/components/Step2/Step2';

export const FormStateContext = createContext(false);
const defaultValues = { isPolicyHolderInsurer: false };

export const FinancialRisksApplicationFilling = () => {
  const [isLoading, setLoading] = useState(false);
  const formValues = sessionStorage.getItem(SESSION_STORAGE_DATA_KEY)
    ? JSON.parse(sessionStorage.getItem(SESSION_STORAGE_DATA_KEY))
    : defaultValues;

  const adaptedFormValues = adaptFormValues(formValues);

  const { handleOpen, handleClose, setContent } = useContext(ModalContext);

  const methods = useForm<DmsForm>({
    resolver: zodResolver(DmsSchema),
    mode: 'all',
    defaultValues: adaptedFormValues,
  });

  const onSubmit: SubmitHandler<DmsForm> = (data) => {
    // eslint-disable-next-line no-console
    console.log('submit-----------', data);
    //  adapt data to backend
    const preparedData = adaptDataToBackend(data);
    // eslint-disable-next-line no-console
    console.log('preparedData------------', preparedData);
    setLoading(true);
    setTimeout(() => {
      setLoading(false);
      setContent(RequestSuccess(handleClose, 'ДМС'));
      handleOpen();
    }, 2000);
  };

  return (
    <FormStateContext.Provider value={isLoading}>
      <PageWithAnimation>
        <FormProvider {...methods}>
          <Box
            bgcolor="background.paper"
            color="text.primary"
            onSubmit={methods.handleSubmit(onSubmit)}
            component="form"
          >
            <FormFillingPageContainer links={LINKS} title={TITLE} subTitle={SUBTITLE}>
              <FormBlock StepOne={Step1} StepTwo={Step2} />
              <InfoBlock title="Укажите данные страхового полиса, чтобы узнать цену" />
            </FormFillingPageContainer>
          </Box>
        </FormProvider>
      </PageWithAnimation>
    </FormStateContext.Provider>
  );
};
