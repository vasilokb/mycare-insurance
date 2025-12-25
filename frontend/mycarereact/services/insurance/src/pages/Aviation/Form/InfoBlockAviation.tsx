import { InfoBlockFilledInput } from 'pages/Travel/AutoPage/components/InfoBlockFilledInput';
import { useFormContext } from 'react-hook-form';
import { PriceInsurance } from '../utils/PriceInsurance';

export const InfoBlockAviation = () => {
  const { watch } = useFormContext();

  const [
    aircraftType,
    pilotQualification,
    sumInsured,
    crewCount,
    amountOneCrew,
    passengersCount,
    amountOnePass,
    paymentFrequency,
    medicine,
    personalItems,
    policyDate,
    flightPurpose,
  ] = watch([
    'aircraftType',
    'pilotQualification',
    'sumInsured',
    'crewCount',
    'amountOneCrew',
    'passengersCount',
    'amountOnePass',
    'paymentFrequency',
    'medicine',
    'personalItems',
    'policyDate',
    'flightPurpose',
  ]);

  const startDate = policyDate?.startDate;
  const endDate = policyDate?.endDate;

  const isFeildForm =
    !!aircraftType &&
    pilotQualification &&
    !!sumInsured &&
    !!crewCount &&
    !!amountOneCrew &&
    !!passengersCount &&
    !!amountOnePass &&
    !!startDate &&
    !!endDate &&
    !!flightPurpose &&
    !!paymentFrequency;

  return (
    <div className='aviation-info'>
      {isFeildForm && (
        <>
          <InfoBlockFilledInput title='Тип воздушного судна' label={aircraftType} />
          <InfoBlockFilledInput title='Количество экипажа' label={crewCount} />
          <InfoBlockFilledInput
            title='Страховая сумма на одного члена экипажа'
            label={amountOneCrew}
          />
          <InfoBlockFilledInput title='Количество пассажиров' label={passengersCount} />
          <InfoBlockFilledInput title='Страховая сумма на одного пассажира' label={amountOnePass} />
          {PriceInsurance({
            aircraftType,
            sumInsured,
            crewCount,
            amountOneCrew,
            passengersCount,
            amountOnePass,
            startDate,
            endDate,
            paymentFrequency,
            medicine,
            personalItems,
            flightPurpose,
          })}
        </>
      )}
    </div>
  );
};
