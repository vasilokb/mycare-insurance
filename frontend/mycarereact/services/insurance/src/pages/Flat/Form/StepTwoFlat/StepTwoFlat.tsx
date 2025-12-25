import { ApplicationBlock } from 'components/ApplicationBlock';
import { ContactsBlock } from 'components/ContactsBlock';
import { DocumentBlock } from 'components/DocumentBlock';
import { InsurancePeriod } from 'components/InsurancePeriod';
import { LegalAdressCompanyBlock } from 'components/LegalAdressCompanyBlock';
import { ProfileBlock } from 'components/ProfileBlock';
import { getFlatInsurance } from 'pages/Flat/api/getFlatInsurance';
import { useFormContext } from 'react-hook-form';
import { Checkbox } from '@packages/shared/src/components';
import { FormNavigation } from 'shared/ui/FormFillingPageBlocks/FormNavigation/FormNavigation';

interface Props {
  moveBackward: () => void;
}

export const StepTwoFlat = ({ moveBackward }: Props) => {
  const { control, getValues, trigger } = useFormContext();

  const handleBackward = () => {
    moveBackward();
  };

  const handleClick = async () => {
    try {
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
        'seriesPassport',
        'numberPassport',
        'nameFacilityIssued',
      ]);
      if (isValidated) {
        const values = getValues();
        const data = await getFlatInsurance(values);
        if (!data.propertyInsuranceId) {
          throw new Error('NoInsuranceId');
        }
      } else {
        throw new Error('noValidation');
      }
    } catch (err) {
      throw new Error('noValidation');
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
      <Checkbox
        control={control}
        label='Даю согласие на сбор и обработку персональных данных'
        name='agreement'
        rules={{ required: true }}
      />
      <FormNavigation handleClick={handleClick} handleBackward={handleBackward} />
    </div>
  );
};
