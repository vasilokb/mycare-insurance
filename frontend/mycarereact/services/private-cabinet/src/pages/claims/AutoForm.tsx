import { zodResolver } from '@hookform/resolvers/zod';
import { Box, Button } from '@mui/material';
import { TITLE } from 'entities/auto';
import AutoPaymentForm from 'entities/auto/form/AutoPaymentForm';
import { TAutoForm } from 'entities/auto/form/types/typesAuto';
import { schemeAuto } from 'entities/auto/form/validation/schemeAuto';
import { createContext, FC, useState } from 'react';
import { FormProvider, SubmitHandler, useForm } from 'react-hook-form';
import { useNavigate } from 'react-router-dom';
import { FormFillingPageContainer } from 'shared/ui/FormFillingPageBlocks/FormFillingPageContainer/FormFillingPageContainer';
import PageWithAnimation from 'shared/ui/PageWithAnimation';

const FormStateContext = createContext(false);

export const AutoForm: FC = () => {
  const [isLoading, setLoading] = useState(false);
  const navigate = useNavigate();

  // const { handleOpen, handleClose, setContent } = useContext(ModalContext);

  const handleGoBack = () => navigate(-1);

  const methods = useForm<TAutoForm>({
    resolver: zodResolver(schemeAuto),
    mode: 'all',
  });

  const onSubmit: SubmitHandler<TAutoForm> = () => {
    setLoading(true);
    setTimeout(() => {
      setLoading(false);
    }, 2000);
  };

  return (
    <FormStateContext.Provider value={isLoading}>
      <PageWithAnimation>
        <FormProvider {...methods}>
          <Button variant='outlined' onClick={handleGoBack}>
            Назад
          </Button>
          <Box
            bgcolor='background.paper'
            color='text.primary'
            onSubmit={methods.handleSubmit(onSubmit)}
            component='form'
          >
            <FormFillingPageContainer title={TITLE}>
              <AutoPaymentForm />
            </FormFillingPageContainer>
          </Box>
        </FormProvider>
      </PageWithAnimation>
    </FormStateContext.Provider>
  );
};
