import { FC, memo } from 'react';
import { useFormContext } from 'react-hook-form';

import { CommonCheckboxField } from 'shared/ui';
import { FORM_FIELD_LABELS } from 'shared/ui/FormFields/const';
import { ProfileRepresentativeCompanyBlock } from 'features/ProfileRepresentativeCompanyBlock';
import { DocumentRepresentativeCompanyBlock } from 'features/DocumentRepresentativeCompanyBlock';
import { ProfileCompanyBlock } from 'features/ProfileCompanyBlock';
import { LegalAdressCompanyBlock } from 'features/LegalAdressCompanyBlock';
import { ContactsBlock } from 'features/ContactsBlock';
import { InsurancePeriod } from 'features/InsurancePeriod';
import { useSaveFormValuesToSessionStorage } from 'shared/hooks/useSaveFormValuesToSessionStorage';
import { Navigation } from 'shared/ui/FormFillingPageBlocks/Navigation/Navigation';
import { BasisDocumentBlock } from 'features/BasisDocumentBlock';

import { SESSION_STORAGE_DATA_KEY } from 'entities/financialRisks/const';

import styles from 'entities/financialRisks/components/Step1/Step1.module.scss';

interface Props {
  moveBackward: () => void;
}

const StepTwoCargo: FC<Props> = ({ moveBackward }) => {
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
      <InsurancePeriod
        minDateStart={new Date()}
        minDateEnd={(() => {
          const today = form.watch('insuranceStartDate')
            ? new Date(form.watch('insuranceStartDate'))
            : new Date();
          today.setHours(0, 0, 0, 0);
          return new Date(today.setDate(today.getDate() + 1));
        })()}
      />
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

export default memo(StepTwoCargo);
