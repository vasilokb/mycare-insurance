import { FC, memo } from 'react';
import { useFormContext } from 'react-hook-form';

import { BasisDocumentBlock } from 'features/BasisDocumentBlock';
import { ProfileCompanyBlock } from 'features/ProfileCompanyBlock';
import { ProfileRepresentativeCompanyBlock } from 'features/ProfileRepresentativeCompanyBlock';
import { useSaveFormValuesToSessionStorage } from 'shared/hooks/useSaveFormValuesToSessionStorage';
import { FORM_FIELD_LABELS } from 'shared/ui/FormFields/const';
import { Navigation } from 'shared/ui/FormFillingPageBlocks/Navigation/Navigation';
import { CommonCheckboxField } from 'shared/ui';
import { ContactsBlock } from 'features/ContactsBlock';
import { DocumentRepresentativeCompanyBlock } from 'features/DocumentRepresentativeCompanyBlock';
import { InsurancePeriod } from 'features/InsurancePeriod';
import { LegalAdressCompanyBlock } from 'features/LegalAdressCompanyBlock';

import { ApplicationBlock } from 'entities/ciw/components';
import { SESSION_STORAGE_DATA_KEY } from 'entities/financialRisks/const';

import styles from 'entities/financialRisks/components/Step2/Step2.module.scss';

interface Props {
  moveBackward: () => void;
}

const StepTwoConstructionInstallation: FC<Props> = ({ moveBackward }) => {
  const { getValues, watch, control } = useFormContext();
  useSaveFormValuesToSessionStorage(getValues, SESSION_STORAGE_DATA_KEY);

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
      <ApplicationBlock />
      <InsurancePeriod
        minDateStart={new Date()}
        minDateEnd={(() => {
          const today = watch('insuranceStartDate')
            ? new Date(watch('insuranceStartDate'))
            : new Date();
          today.setHours(0, 0, 0, 0);
          return new Date(today.setDate(today.getDate() + 1));
        })()}
      />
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

export default memo(StepTwoConstructionInstallation);
