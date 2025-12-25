import { zodResolver } from '@hookform/resolvers/zod';
import { FormProvider, useForm } from 'react-hook-form';
import '../index.scss';
import { BlockFormAviation } from '../utils/BlockForm';
import { AviationScheme } from '../validator/AviationSchema';
import { InfoBlockAviation } from './InfoBlockAviation';
import { StepOneAviation } from './StepOneAviation/StepOneAviation';
import { StepThreeAviation } from './StepThreeAviation/StepThreeAviation';
import { StepTwoAviation } from './StepTwoAviation/StepTwoAviation';
import { Card } from '@packages/shared/src/components';

export const AviationForm = () => {
  const methods = useForm({
    defaultValues: {
      crewCount: 0,
      passengersCount: 0,
      paymentFrequency: '1',
      flightPurpose: [],
    },
    resolver: zodResolver(AviationScheme),
    mode: 'all',
  });

  const Submit = () => {
    // TODO когда будет готов эндпоинт, доделать рест
  };

  return (
    <FormProvider {...methods}>
      <Card onSubmit={methods.handleSubmit(Submit)} className='form-aviation' component='form'>
        <BlockFormAviation
          Step1={StepOneAviation}
          Step2={StepTwoAviation}
          Step3={StepThreeAviation}
          fields={[
            'aircraftType',
            'pilotQualification',
            'flightPurpose',
            'sumInsured',
            'crewCount',
            'amountOneCrew',
            'passengersCount',
            'amountOnePass',
            'startDate',
            'endDate',
            'paymentFrequency',
            'policyStartDate',
            'policyDate.endDate',
            'policyDate.startDate',
          ]}
        />
        <InfoBlockAviation />
      </Card>
    </FormProvider>
  );
};
