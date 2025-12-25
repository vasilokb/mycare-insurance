import { zodResolver } from '@hookform/resolvers/zod';
import { Box } from '@mui/material';
import { InfoBlockFlatInsurance } from 'pages/Flat/Form/InfoBlockFlatInsurance';
import { StepOneFlat } from 'pages/Flat/Form/StepOneFlat/StepOneFlat';
import { StepTwoFlat } from 'pages/Flat/Form/StepTwoFlat/StepTwoFlat';
import { FlatScheme } from 'pages/Flat/validator/FlatShema';
import { FormProvider, useForm } from 'react-hook-form';
import { FormBlock } from 'shared/ui/FormFillingPageBlocks/FormBlock';
import { FormFillingPageContainer } from 'shared/ui/FormFillingPageBlocks/FormFillingPageContainer';
import { PageWithAnimation } from 'shared/ui/PageWithAnimation';
import { FlatFormType } from '../types/TypesFlat';

export const FlatForm = () => {
  const onSubmit = () => {};

  const methods = useForm<FlatFormType>({
    resolver: zodResolver(FlatScheme),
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
        <FormFillingPageContainer title="Страхование квартиры" subTitle="">
          <FormBlock
            Calculation={StepOneFlat}
            Application={StepTwoFlat}
            fields={[
              'squareFlat',
              'cityFlat',
              'flatBirth',
              'priceFlat',
              'priceFinishing',
              'riskFlat',
            ]}
          />
          <InfoBlockFlatInsurance />
        </FormFillingPageContainer>
      </FormProvider>
    </PageWithAnimation>
  );
};
