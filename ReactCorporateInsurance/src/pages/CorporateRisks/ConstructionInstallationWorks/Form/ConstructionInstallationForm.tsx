import { Box } from '@mui/material';
import { InfoBlockConstructionInstallation } from 'pages/CorporateRisks/ConstructionInstallationWorks/Form/InfoBlockConstructionInstallation';
import { FormBlock } from 'pages/components/FormBlock/FormBlock';
import { FormProvider, SubmitHandler, useForm } from 'react-hook-form';
import { LINKS, TITLE } from 'pages/CorporateRisks/ConstructionInstallationWorks/Form/const';
import { ConstructionForm } from 'pages/CorporateRisks/ConstructionInstallationWorks/Form/types';
import { zodResolver } from '@hookform/resolvers/zod';
import { createContext, useContext, useState } from 'react';
import { PageWithAnimation } from 'shared/ui/PageWithAnimation/PageWithAnimation';
import { ModalContext } from 'providers/ModalProvider';
import { RequestSuccess } from 'shared/ui/ModalContent/RequestSuccess/RequestSuccess';
import { FormFillingPageContainer } from 'shared/ui/FormFillingPageBlocks/FormFillingPageContainer/FormFillingPageContainer';
import { ConstructionInstallationSchema } from 'pages/CorporateRisks/ConstructionInstallationWorks/Form/validation/ConstructionInstallationSchema';
import { StepOneConstructionInstallation } from 'pages/CorporateRisks/ConstructionInstallationWorks/Form/Steps/Step1ConstructionInstallation';
import { StepTwoConstructionInstallation } from 'pages/CorporateRisks/ConstructionInstallationWorks/Form/Steps/StepTwoConstructionInstallation';

export const FormStateContext = createContext(false);
export const ConstructionInstallationForm = () => {
  const [isLoading, setLoading] = useState(false);
  const { handleOpen, handleClose, setContent } = useContext(ModalContext);

  const methods = useForm<ConstructionForm>({
    resolver: zodResolver(ConstructionInstallationSchema),
    mode: 'all',
  });

  const onSubmit: SubmitHandler<ConstructionForm> = () => {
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
            <FormFillingPageContainer links={LINKS} title={TITLE}>
              <FormBlock
                StepOne={StepOneConstructionInstallation}
                StepTwo={StepTwoConstructionInstallation}
              />
              <InfoBlockConstructionInstallation />
            </FormFillingPageContainer>
          </Box>
        </FormProvider>
      </PageWithAnimation>
    </FormStateContext.Provider>
  );
};
