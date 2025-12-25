import styles from './Step2.module.scss';
import { FC } from 'react';
import { InsuredBlock } from './components/InsuredBlock/InsuredBlock';
import { InsurancePeriod } from './components/InsurancePeriod/InsurancePeriod';
import { useFormContext } from 'react-hook-form';
import { CommonCheckboxField } from 'shared/ui/FormFields/FormFields';
import { FORM_FIELD_LABELS } from 'shared/ui/FormFields/const';
import { useSaveFormValuesToSessionStorage } from 'shared/hooks/useSaveFormValuesToSessionStorage';
import { AddressBlock } from 'shared/ui/FormFillingPageBlocks/AddressBlock/AddressBlock';
import { PolicyholderBlock } from 'shared/ui/FormFillingPageBlocks/PolicyholderBlock/PolicyholderBlock';
import { ContactsBlock } from 'shared/ui/FormFillingPageBlocks/ContactsBlock/ContactsBlock';
import { PassportDataBlock } from 'shared/ui/FormFillingPageBlocks/PassportDataBlock/PassportDataBlock';
import { Navigation } from 'shared/ui/FormFillingPageBlocks/Navigation/Navigation';
import { SESSION_STORAGE_DATA_KEY } from 'pages/FinancialRisks/ApplicationFilling/const';

interface Props {
  moveBackward: () => void;
}

export const Step2: FC<Props> = ({ moveBackward }) => {
  const { control, getValues } = useFormContext();

  useSaveFormValuesToSessionStorage(getValues, SESSION_STORAGE_DATA_KEY);

  const handleBackward = () => {
    moveBackward();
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

      <Navigation handleBackward={handleBackward} />
    </section>
  );
};
