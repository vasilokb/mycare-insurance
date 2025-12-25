import { getDmsInsurance } from 'pages/DMS/api/getDmsInsurance';
import { SESSION_STORAGE_DATA_KEY } from 'pages/DMS/const';
import { IFormDms } from 'pages/DMS/types/types';
import { useFormContext } from 'react-hook-form';
import { useSaveFormValuesToSessionStorage } from 'shared/hooks/useSaveFormValuesToSessionStorage';
import { CommonCheckboxField } from 'shared/ui/FormFields/FormFields';
import { FORM_FIELD_LABELS } from 'shared/ui/FormFields/const';
import { AddressBlock } from 'shared/ui/FormFillingPageBlocks/AddressBlock/AddressBlock';
import { ContactsBlock } from 'shared/ui/FormFillingPageBlocks/ContactsBlock/ContactsBlock';
import { Navigation } from 'shared/ui/FormFillingPageBlocks/Navigation/Navigation';
import { PassportDataBlock } from 'shared/ui/FormFillingPageBlocks/PassportDataBlock/PassportDataBlock';
import { PolicyholderBlock } from 'shared/ui/FormFillingPageBlocks/PolicyholderBlock/PolicyholderBlock';
import styles from './Step2.module.scss';
import { InsurancePeriod } from './components/InsurancePeriod/InsurancePeriod';
import { InsuredBlock } from './components/InsuredBlock/InsuredBlock';

interface Props {
  moveBackward: () => void;
}

export const Step2 = ({ moveBackward }: Props) => {
  const { control, getValues } = useFormContext();

  useSaveFormValuesToSessionStorage(getValues, SESSION_STORAGE_DATA_KEY);

  const handleBackward = () => {
    moveBackward();
  };

  const handleClick = async () => {
    const values = getValues();
    await getDmsInsurance(values as IFormDms);
  };

  return (
    <section id="personal" className={styles.block}>
      <PolicyholderBlock />
      <InsuredBlock />
      <AddressBlock
        watchedFieldsArrForMount={['firstNameOfInsured', 'lastNameOfInsured', 'genderOfInsured']}
      />
      <ContactsBlock watchedFieldsArrForMount={['region', 'city', 'street', 'houseNumber']} />
      <PassportDataBlock watchedFieldsArrForMount={['email', 'phoneNumber']} />
      <InsurancePeriod />
      <CommonCheckboxField
        control={control}
        name="agreement"
        rules={{ required: true }}
        label={FORM_FIELD_LABELS.agreement}
      />
      <Navigation handleBackward={handleBackward} handleSubmit={handleClick} />
    </section>
  );
};
