import { createContext, FC, useContext, useMemo, useState } from 'react';
import { Box } from '@mui/material';
import { FormProvider, SubmitHandler, useForm } from 'react-hook-form';
import { zodResolver } from '@hookform/resolvers/zod';

import { FormBlock, PageWithAnimation } from 'shared/ui';
import { ModalContext } from 'shared/providers/ModalProvider';
import { RequestSuccess } from 'shared/ui/ModalContent/RequestSuccess/RequestSuccess';
import { FormFillingPageContainer } from 'shared/ui/FormFillingPageBlocks/FormFillingPageContainer/FormFillingPageContainer';

import { LINKS, SESSION_STORAGE_DATA_KEY, SUBTITLE, TITLE } from 'entities/financialRisks/const';
import { DmsForm } from 'entities/financialRisks/types/formTypes';
import { adaptFormValues, adaptDataToBackend } from 'entities/financialRisks/utils';
import { DmsSchema } from 'entities/financialRisks/validation/formSchema';
import { Step1, Step2, InfoBlock } from 'entities/financialRisks/components';

const FormStateContext = createContext(false);
const defaultValues = { isPolicyHolderInsurer: false };

export const FinancialRisksPromoForm: FC = () => {
  const [isLoading, setLoading] = useState(false);
  const { handleOpen, handleClose, setContent } = useContext(ModalContext);

  const adaptedFormValues = useMemo(() => {
    const formValues = sessionStorage.getItem(SESSION_STORAGE_DATA_KEY)
      ? JSON.parse(sessionStorage.getItem(SESSION_STORAGE_DATA_KEY))
      : defaultValues;
    return adaptFormValues(formValues);
  }, []);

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
