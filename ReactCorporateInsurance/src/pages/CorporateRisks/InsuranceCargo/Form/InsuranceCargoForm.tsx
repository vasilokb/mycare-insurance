import { Box } from '@mui/material';
import { FormBlock } from 'pages/components/FormBlock/FormBlock';
import { FormProvider, SubmitHandler, useForm } from 'react-hook-form';
import { LINKS, TITLE } from 'pages/CorporateRisks/InsuranceCargo/Form/const';
import { CargoForm } from 'pages/CorporateRisks/InsuranceCargo/Form/types';
import { zodResolver } from '@hookform/resolvers/zod';
import { createContext, useContext, useState } from 'react';
import { PageWithAnimation } from 'shared/ui/PageWithAnimation/PageWithAnimation';
import { ModalContext } from 'providers/ModalProvider';
import { RequestSuccess } from 'shared/ui/ModalContent/RequestSuccess/RequestSuccess';
import { FormFillingPageContainer } from 'shared/ui/FormFillingPageBlocks/FormFillingPageContainer/FormFillingPageContainer';
import { CargoSchema } from 'pages/CorporateRisks/InsuranceCargo/Form/validation/CargoSchema';
import { InfoBlock } from 'pages/CorporateRisks/InsuranceCargo/Form/InfoBlock';
import { StepOneCargo } from 'pages/CorporateRisks/InsuranceCargo/Form/Steps/StepOneCargo';
import { StepTwoCargo } from 'pages/CorporateRisks/InsuranceCargo/Form/Steps/StepTwoCargo';

export const FormStateContext = createContext(false);

export const InsuranceCargoForm = () => {
  const [isLoading, setLoading] = useState(false);

  const { handleOpen, handleClose, setContent } = useContext(ModalContext);

  const methods = useForm<CargoForm>({
    resolver: zodResolver(CargoSchema),
    mode: 'all',
  });

  const onSubmit: SubmitHandler<CargoForm> = () => {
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
              <FormBlock StepOne={StepOneCargo} StepTwo={StepTwoCargo} />
              <InfoBlock />
            </FormFillingPageContainer>
          </Box>
        </FormProvider>
      </PageWithAnimation>
    </FormStateContext.Provider>
  );
};
