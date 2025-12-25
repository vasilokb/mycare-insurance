import { FC, memo } from 'react';
import { useFormContext } from 'react-hook-form';

import { ProfileRepresentativeCompanyBlock } from 'features/ProfileRepresentativeCompanyBlock';
import { useSaveFormValuesToSessionStorage } from 'shared/hooks/useSaveFormValuesToSessionStorage';
import { DocumentRepresentativeCompanyBlock } from 'features/DocumentRepresentativeCompanyBlock';
import { BasisDocumentBlock } from 'features/BasisDocumentBlock';
import { ProfileCompanyBlock } from 'features/ProfileCompanyBlock';
import { LegalAdressCompanyBlock } from 'features/LegalAdressCompanyBlock';
import { ContactsBlock } from 'features/ContactsBlock';
import { InsurancePeriod } from 'features/InsurancePeriod';
import { Navigation } from 'shared/ui/FormFillingPageBlocks/Navigation/Navigation';
import { FORM_FIELD_LABELS } from 'shared/ui/FormFields/const';
import { CommonCheckboxField } from 'shared/ui';

import { SESSION_STORAGE_DATA_KEY } from 'entities/financialRisks/const';
import styles from 'entities/financialRisks/components/Step2/Step2.module.scss';

interface Props {
  moveBackward: () => void;
}

const StepTwoBuildings: FC<Props> = ({ moveBackward }) => {
  const form = useFormContext();
  useSaveFormValuesToSessionStorage(form.getValues, SESSION_STORAGE_DATA_KEY);

  const handleBackward = () => {
    moveBackward();
  };

  return (
    <section id="personal" className={styles.block}>
      <ProfileRepresentativeCompanyBlock />
      <DocumentRepresentativeCompanyBlock />
      <BasisDocumentBlock />
      <ProfileCompanyBlock />
      <LegalAdressCompanyBlock />
      <ContactsBlock />
      <InsurancePeriod />
      <CommonCheckboxField
        control={form.control}
        name="agreement"
        rules={{ required: true }}
        label={FORM_FIELD_LABELS.agreement}
      />
      <Navigation handleBackward={handleBackward} />
    </section>
  );
};

export default memo(StepTwoBuildings);
