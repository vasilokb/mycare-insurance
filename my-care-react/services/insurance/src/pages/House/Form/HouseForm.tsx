import { zodResolver } from '@hookform/resolvers/zod';
import { Box } from '@mui/material';
import { StepOneHouse } from 'pages/House/Form/StepOneHouse/StepOneHouse';
import { StepTwoHouse } from 'pages/House/Form/StepTwoHouse/StepTwoHouse';
import { InfoBlockHouseInsurance } from 'pages/House/components/InfoBlockHouseInsurance';
import { HouseSchema } from 'pages/House/validator/HouseSchema';
import { FormProvider, useForm } from 'react-hook-form';
import { FormBlock } from 'shared/ui/FormFillingPageBlocks/FormBlock';
import { FormFillingPageContainer } from 'shared/ui/FormFillingPageBlocks/FormFillingPageContainer';
import { PageWithAnimation } from 'shared/ui/PageWithAnimation';
import { HouseFormType } from './StepTwoHouse/schemeStepTwoHouse';

export const HouseForm = () => {
  const onSubmit = () => {};

  const methods = useForm<HouseFormType>({
    defaultValues: {
      program: 'БАЗОВАЯ, РУБ.',
    },
    resolver: zodResolver(HouseSchema),
    mode: 'all',
  });

  return (
    <PageWithAnimation>
      <FormProvider {...methods}>
        <Box
          bgcolor="background.paper"
          color="text.primary"
          onSubmit={methods.handleSubmit(onSubmit)}
          component="form"
        />
        <FormFillingPageContainer title="Страхование дома" subTitle="">
          <FormBlock
            Calculation={StepOneHouse}
            Application={StepTwoHouse}
            fields={[
              'dateOfBirth',
              'cityFlat',
              'flatBirth',
              'walls',
              'location',
              'oldBuilding',
              'program',
              'paymentFrequency',
            ]}
          />
          <InfoBlockHouseInsurance />
        </FormFillingPageContainer>
      </FormProvider>
    </PageWithAnimation>
  );
};
