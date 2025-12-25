import { createContext, FC, useContext, useState } from 'react';
import { Box } from '@mui/material';
import { FormProvider, SubmitHandler, useForm } from 'react-hook-form';
import { zodResolver } from '@hookform/resolvers/zod';

import { PageWithAnimation, FormBlock } from 'shared/ui';
import { ModalContext } from 'shared/providers/ModalProvider';
import { RequestSuccess } from 'shared/ui/ModalContent/RequestSuccess/RequestSuccess';
import { FormFillingPageContainer } from 'shared/ui/FormFillingPageBlocks/FormFillingPageContainer/FormFillingPageContainer';

import { LINKS, TITLE } from 'entities/cargo/lib/const';
import { CargoForm } from 'entities/cargo/lib/cargo.types';
import { CargoSchema } from 'entities/cargo/lib/validation/CargoSchema';

import { InfoBlockCargo, StepOneCargo, StepTwoCargo } from 'entities/cargo/components';

export const FormStateContext = createContext(false);

export const InsuranceCargoForm: FC = () => {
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
              {/* # TODO сюда вставить рассчет вычислений */}
              <InfoBlockCargo title="" />
            </FormFillingPageContainer>
          </Box>
        </FormProvider>
      </PageWithAnimation>
    </FormStateContext.Provider>
  );
};
