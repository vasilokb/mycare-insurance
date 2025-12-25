import { createContext, FC, useContext, useState } from 'react';
import { FormProvider, SubmitHandler, useForm } from 'react-hook-form';
import { Box } from '@mui/material';
import { zodResolver } from '@hookform/resolvers/zod';

import { FormBlock, PageWithAnimation } from 'shared/ui';
import { ModalContext } from 'shared/providers/ModalProvider';
import { RequestSuccess } from 'shared/ui/ModalContent/RequestSuccess/RequestSuccess';
import { FormFillingPageContainer } from 'shared/ui/FormFillingPageBlocks/FormFillingPageContainer/FormFillingPageContainer';

import {
  InfoBlockConstructionInstallation,
  StepOneConstructionInstallation,
  StepTwoConstructionInstallation,
} from 'entities/ciw/components';
import { LINKS, TITLE } from 'entities/ciw/lib/const';
import { ConstructionForm } from 'entities/ciw/lib/ciw.types';
import { ConstructionInstallationSchema } from 'entities/ciw/lib/validation/ConstructionInstallationSchema';

const FormStateContext = createContext(false);

export const ConstructionInstallationForm: FC = () => {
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
