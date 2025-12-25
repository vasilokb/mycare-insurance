import { zodResolver } from '@hookform/resolvers/zod';
import { Box } from '@mui/material';
import { ModalContext } from 'providers/ModalProvider';
import { createContext, useContext, useState } from 'react';
import { FormProvider, type SubmitHandler, useForm } from 'react-hook-form';
import { FormBlock } from 'shared/ui/FormFillingPageBlocks/FormBlock';
import { FormFillingPageContainer } from 'shared/ui/FormFillingPageBlocks/FormFillingPageContainer';
import { RequestSuccess } from 'shared/ui/ModalContent/RequestSuccess/RequestSuccess';
import { PageWithAnimation } from 'shared/ui/PageWithAnimation';
import { SESSION_STORAGE_DATA_KEY, SUBTITLE, TITLE } from '../const';
import { DmsForm } from '../types/formTypes';
import { adaptFormValues } from '../utils/adaptFormValues';
import { DmsSchema } from '../validator/formSchema';
import { Step1 } from './components/FormBlock/components/Step1/Step1';
import { Step2 } from './components/FormBlock/components/Step2/Step2';
import { InfoBlock } from './components/InfoBlock/InfoBlock';

export const FormStateContext = createContext(false);
const defaultValues = { isPolicyHolderInsurer: false };

export const DMSApplicationFilling = () => {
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

  const onSubmit: SubmitHandler<DmsForm> = () => {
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
            <FormFillingPageContainer title={TITLE} subTitle={SUBTITLE}>
              <FormBlock
                Calculation={Step1}
                Application={Step2}
                fields={['dateOfBirthOfInsured', 'insuranceCity']}
              />
              <InfoBlock />
            </FormFillingPageContainer>
          </Box>
        </FormProvider>
      </PageWithAnimation>
    </FormStateContext.Provider>
  );
};
