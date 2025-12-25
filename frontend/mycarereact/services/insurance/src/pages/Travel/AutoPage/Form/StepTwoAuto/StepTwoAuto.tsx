import { DocumentBlock } from 'components/DocumentBlock';
import { ProfileBlock } from 'components/ProfileBlock';
import { getAutoInsurance } from 'pages/Travel/AutoPage/api/getAutoInsurance';
import { useFormContext } from 'react-hook-form';
import { Checkbox } from '@packages/shared/src/components';
import { IFormInsurance } from '../../types/types';
import { FormNavigation } from 'shared/ui/FormFillingPageBlocks/FormNavigation/FormNavigation';

interface Props {
  moveBackward: () => void;
}

export const StepTwoAuto = ({ moveBackward }: Props) => {
  const { control, getValues } = useFormContext();

  const handleBackward = () => {
    moveBackward();
  };

  const handleClick = async () => {
    const values = getValues();
    await getAutoInsurance(values as IFormInsurance);
  };

  return (
    <div>
      <ProfileBlock />
      <DocumentBlock />
      <Checkbox
        control={control}
        label='Даю согласие на сбор и обработку персональных данных'
        name='agreement'
        rules={{ required: true }}
      />
      <FormNavigation handleBackward={handleBackward} handleClick={handleClick} />
    </div>
  );
};
