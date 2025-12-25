import { ApplicationBlock } from 'components/ApplicationBlock';
import { ContactsBlock } from 'components/ContactsBlock';
import { DocumentBlock } from 'components/DocumentBlock';
import { InsurancePeriod } from 'components/InsurancePeriod';
import { LegalAdressCompanyBlock } from 'components/LegalAdressCompanyBlock';
import { ProfileBlock } from 'components/ProfileBlock';
import { getFlatInsurance } from 'pages/Flat/api/getFlatInsurance';
import { useFormContext } from 'react-hook-form';
import { CommonCheckboxField } from 'shared/ui/FormFields/FormFields';
import { Navigation } from 'shared/ui/FormFillingPageBlocks/Navigation/Navigation';

interface Props {
  moveBackward: () => void;
}

export const StepTwoFlat = ({ moveBackward }: Props) => {
  const { control, getValues, trigger } = useFormContext();

  const handleBackward = () => {
    moveBackward();
  };

  const handleClick = async () => {
    const isValidated = await trigger([
      'firstName',
      'lastName',
      'middleName',
      'dateOfBirth',
      'email',
      'phoneNumber',
      'region',
      'city',
      'district',
      'street',
      'houseNumber',
      'buildNumber',
      'apartNumber',
      'insuranceStartDate',
      'insuranceEndDate',
    ]);
    if (isValidated) {
      const values = getValues();
      console.log(values);
      await getFlatInsurance(values);
    }
  };

  return (
    <div>
      <ProfileBlock />
      <DocumentBlock />
      <ContactsBlock />
      <LegalAdressCompanyBlock />
      <InsurancePeriod />
      <ApplicationBlock />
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
