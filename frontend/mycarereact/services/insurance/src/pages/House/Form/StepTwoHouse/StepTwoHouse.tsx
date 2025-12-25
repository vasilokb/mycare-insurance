import { Checkbox } from '@packages/shared/src/components';
import { ContactsBlock } from 'components/ContactsBlock';
import { InsurancePeriod } from 'components/InsurancePeriod';
import { ProfileBlock } from 'components/ProfileBlock';
import { getHouseInsurance } from 'pages/House/api/getHouseInsurance';
import { AdressHouse } from 'pages/House/components/AdressHouse';
import { IFormHouse } from 'pages/House/types/types';
import { DocumentBlockWhereWhen } from 'pages/Travel/components/inputs/DocumentBlockWhereWhen';
import { useFormContext } from 'react-hook-form';
import { FormNavigation } from 'shared/ui/FormFillingPageBlocks/FormNavigation/FormNavigation';

interface Props {
  moveBackward: () => void;
}

export const StepTwoHouse = ({ moveBackward }: Props) => {
  const { control, getValues } = useFormContext();

  const handleBackward = () => {
    moveBackward();
  };

  const handleClick = async () => {
    const values = getValues();
    console.log(values);
    await getHouseInsurance(values as IFormHouse);
  };

  return (
    <div>
      <ProfileBlock />
      <DocumentBlockWhereWhen />
      <AdressHouse />
      <ContactsBlock />
      <InsurancePeriod />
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
