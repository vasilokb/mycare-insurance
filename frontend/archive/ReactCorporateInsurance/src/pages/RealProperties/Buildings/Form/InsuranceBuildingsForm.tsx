import { PageWithAnimation } from 'shared/ui/PageWithAnimation/PageWithAnimation';
import { FormProvider, SubmitHandler, useForm } from 'react-hook-form';
import { Box } from '@mui/material';
import { FormFillingPageContainer } from 'shared/ui/FormFillingPageBlocks/FormFillingPageContainer/FormFillingPageContainer';
import { LINKS, TITLE } from './const';
import { FormBlock } from 'pages/components/FormBlock/FormBlock';
import { FormStateContext } from 'pages/CorporateRisks/ConstructionInstallationWorks/Form/ConstructionInstallationForm';
import { useContext, useState } from 'react';
import { ModalContext } from 'providers/ModalProvider';
import { CargoForm } from 'pages/CorporateRisks/InsuranceCargo/Form/types';
import { zodResolver } from '@hookform/resolvers/zod';
import { RequestSuccess } from 'shared/ui/ModalContent/RequestSuccess/RequestSuccess';
import { InfoBlockBuilding } from 'pages/RealProperties/Buildings/Form/InfoBlockBuilding';
import { BuildingForm } from 'pages/RealProperties/Buildings/Form/validation/BuidingForm';
import { BuildingSchema } from 'pages/RealProperties/Buildings/Form/validation/BuildingSchema';
import { StepOneBuildings } from 'pages/RealProperties/Buildings/Steps/StepOne/StepOneBuildings';
import { StepTwoBuildings } from 'pages/RealProperties/Buildings/Steps/StepTwo/StepTwoBuldings';

export const InsuranceBuildingsForm = () => {
  const [isLoading, setLoading] = useState(false);

  const { handleOpen, handleClose, setContent } = useContext(ModalContext);

  const methods = useForm<BuildingForm>({
    resolver: zodResolver(BuildingSchema),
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
              <FormBlock StepOne={StepOneBuildings} StepTwo={StepTwoBuildings} />
              <InfoBlockBuilding />
            </FormFillingPageContainer>
          </Box>
        </FormProvider>
      </PageWithAnimation>
    </FormStateContext.Provider>
  );
};
