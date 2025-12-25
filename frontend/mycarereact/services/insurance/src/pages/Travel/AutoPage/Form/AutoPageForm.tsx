import { zodResolver } from '@hookform/resolvers/zod';
import { Box } from '@mui/material';
import { InfoBlockCarInsurance } from 'pages/Travel/AutoPage/Form/InfoBlockCarInsurance';
import { StepTwoAuto } from 'pages/Travel/AutoPage/Form/StepTwoAuto/StepTwoAuto';
import { FormProvider, useForm } from 'react-hook-form';
import { FormBlock } from 'shared/ui/FormFillingPageBlocks/FormBlock';
import { FormFillingPageContainer } from 'shared/ui/FormFillingPageBlocks/FormFillingPageContainer';
import { PageWithAnimation } from 'shared/ui/PageWithAnimation';
import { AutoForm } from '../types/AutoTypes';

import { AutoSchema } from '../validator/AutoSchema';
import { StepOneAuto } from './StepOneAuto/StepOneAuto';

export const AutoPageForm = () => {
  const onSubmit = () => {};

  const methods = useForm<AutoForm>({
    resolver: zodResolver(AutoSchema),
    mode: 'all',
  });

  return (
    <PageWithAnimation>
      <FormProvider {...methods}>
        <Box
          bgcolor='background.paper'
          color='text.primary'
          onSubmit={methods.handleSubmit(onSubmit)}
          component='form'
        />
        <FormFillingPageContainer title='Страхование Авто' subTitle=''>
          <FormBlock
            Calculation={StepOneAuto}
            Application={StepTwoAuto}
            fields={[
              'carMake',
              'carModel',
              'carNumber',
              'carBirth',
              'carCountryRegistration',
              'dateDeparture',
              'dateReturn',
              'autoTypes',
              'paymentFrequency',
              'passportCar',
              'VIN',
              'typeCar',
              'typeBodyCar',
              'horsePower',
            ]}
          />
          <InfoBlockCarInsurance />
        </FormFillingPageContainer>
      </FormProvider>
    </PageWithAnimation>
  );
};
