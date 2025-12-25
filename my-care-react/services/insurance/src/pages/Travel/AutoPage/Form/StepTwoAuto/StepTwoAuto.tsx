import { DocumentBlock } from 'components/DocumentBlock';
import { ProfileBlock } from 'components/ProfileBlock';
import { getAutoInsurance } from 'pages/Travel/AutoPage/api/getAutoInsurance';
import { useFormContext } from 'react-hook-form';
import { CommonCheckboxField } from 'shared/ui/FormFields/FormFields';
import { Navigation } from 'shared/ui/FormFillingPageBlocks/Navigation/Navigation';
import { IFormInsurance } from '../../types/types';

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
      <CommonCheckboxField
        control={control}
        label="Даю согласие на сбор и обработку персональных данных"
        name="agreement"
        rules={{ required: true }}
      />
      <Navigation handleBackward={handleBackward} handleSubmit={handleClick} />
    </div>
  );
};
