import { FC } from 'react';
import { useFormContext } from 'react-hook-form';
import { getAviationInsurance } from '../api/getAviationInsurance';
import { FormNavigation } from 'shared/ui/FormFillingPageBlocks/FormNavigation/FormNavigation';

type Props = {
  handleBackward: () => void;
};

export const AviationNavigate: FC<Props> = ({ handleBackward }) => {
  const { trigger, getValues } = useFormContext();

  const handleClick = async () => {
    try {
      const isValidated = await trigger([
        'registrationNumber',
        'operatorName',
        'certificateNumber',
        'policyDate.certificateValidity',
      ]);
      if (isValidated) {
        const values = getValues();
        console.log(values, 'valueS');
        const data = await getAviationInsurance(values);
        if (!data.travelInsuranceId) {
          throw new Error('NoInsuranceId');
        }
      } else {
        throw new Error('noValidation');
      }
    } catch (err) {
      throw new Error('noValidation');
    }
  };

  return <FormNavigation handleClick={handleClick} handleBackward={handleBackward} />;
};
