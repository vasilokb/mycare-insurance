import { PageWithAnimation } from 'shared/ui/PageWithAnimation/PageWithAnimation';
import { FormProvider, SubmitHandler, useForm } from 'react-hook-form';
import { FormStateContext } from 'pages/CorporateRisks/ConstructionInstallationWorks/Form/ConstructionInstallationForm';
import { useContext, useState } from 'react';
import { zodResolver } from '@hookform/resolvers/zod';
import { Box } from '@mui/material';
import { FormFillingPageContainer } from 'shared/ui/FormFillingPageBlocks/FormFillingPageContainer/FormFillingPageContainer';
import { LINKS, TITLE } from './const/const';
import { FormBlock } from 'pages/components/FormBlock/FormBlock';
import { ModalContext } from 'providers/ModalProvider';
import { CargoForm } from 'pages/CorporateRisks/InsuranceCargo/Form/types';
import { RequestSuccess } from 'shared/ui/ModalContent/RequestSuccess/RequestSuccess';
import { InfoBlockCommrcial } from 'pages/RealProperties/Commercial/Form/InfoBlockCommrcial';
import { StepOneCommercial } from 'pages/RealProperties/Commercial/Form/Steps/StepOneCommercial';
import { StepTwoCommercial } from 'pages/RealProperties/Commercial/Form/Steps/StepTwoCommercial';
import { CommercialForm } from 'pages/RealProperties/Commercial/Form/validation/CommercialForm';
import { CommercialSchema } from 'pages/RealProperties/Commercial/Form/validation/CommerciaShema';

export const InsuranceCommercialForm = () => {
  const [isLoading, setLoading] = useState(false);

  const { handleOpen, handleClose, setContent } = useContext(ModalContext);

  const methods = useForm<CommercialForm>({
    resolver: zodResolver(CommercialSchema),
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
              <FormBlock StepOne={StepOneCommercial} StepTwo={StepTwoCommercial} />
              <InfoBlockCommrcial />
            </FormFillingPageContainer>
          </Box>
        </FormProvider>
      </PageWithAnimation>
    </FormStateContext.Provider>
  );
};
