import { createContext, FC, useContext, useState } from 'react';
import { Box } from '@mui/material';
import { FormProvider, SubmitHandler, useForm } from 'react-hook-form';
import { zodResolver } from '@hookform/resolvers/zod';

import { PageWithAnimation, FormBlock } from 'shared/ui';
import { FormFillingPageContainer } from 'shared/ui/FormFillingPageBlocks/FormFillingPageContainer/FormFillingPageContainer';
import { ModalContext } from 'shared/providers/ModalProvider';
import { RequestSuccess } from 'shared/ui/ModalContent/RequestSuccess/RequestSuccess';

import { LINKS, TITLE } from 'entities/buildings/lib/const';
import { CargoForm } from 'entities/cargo/lib/cargo.types';
import {
  InfoBlockBuilding,
  StepOneBuildings,
  StepTwoBuildings,
} from 'entities/buildings/components';
import { BuildingForm } from 'entities/buildings/validation/BuidingForm';
import { BuildingSchema } from 'entities/buildings/validation/BuildingSchema';

const FormStateContext = createContext(false);

export const InsuranceBuildingsForm: FC = () => {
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
