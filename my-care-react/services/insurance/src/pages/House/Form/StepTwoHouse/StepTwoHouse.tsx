import { ContactsBlock } from 'components/ContactsBlock';
import { InsurancePeriod } from 'components/InsurancePeriod';
import { ProfileBlock } from 'components/ProfileBlock';
import { getHouseInsurance } from 'pages/House/api/getHouseInsurance';
import { AdressHouse } from 'pages/House/components/AdressHouse';
import { IFormHouseInsurance } from 'pages/House/types/types';
import { DocumentBlockWhereWhen } from 'pages/Travel/components/inputs/DocumentBlockWhereWhen';
import { useFormContext } from 'react-hook-form';
import { CommonCheckboxField } from 'shared/ui/FormFields/FormFields';
import { Navigation } from 'shared/ui/FormFillingPageBlocks/Navigation/Navigation';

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
    await getHouseInsurance(values as IFormHouseInsurance);
  };

  return (
    <div>
      <ProfileBlock />
      <DocumentBlockWhereWhen />
      <AdressHouse />
      <ContactsBlock />
      <InsurancePeriod />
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
