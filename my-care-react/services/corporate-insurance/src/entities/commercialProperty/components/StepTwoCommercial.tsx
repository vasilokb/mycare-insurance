import { FC, memo, useCallback } from 'react';
import { useFormContext } from 'react-hook-form';

import { BasisDocumentBlock } from 'features/BasisDocumentBlock';
import { ContactsBlock } from 'features/ContactsBlock';
import { DocumentRepresentativeCompanyBlock } from 'features/DocumentRepresentativeCompanyBlock';
import { InsurancePeriod } from 'features/InsurancePeriod';
import { LegalAdressCompanyBlock } from 'features/LegalAdressCompanyBlock';
import { ProfileCompanyBlock } from 'features/ProfileCompanyBlock';
import { ProfileRepresentativeCompanyBlock } from 'features/ProfileRepresentativeCompanyBlock';
import { useSaveFormValuesToSessionStorage } from 'shared/hooks/useSaveFormValuesToSessionStorage';
import { FORM_FIELD_LABELS } from 'shared/ui/FormFields/const';
import { CommonCheckboxField } from 'shared/ui';
import { Navigation } from 'shared/ui/FormFillingPageBlocks/Navigation/Navigation';

import { SESSION_STORAGE_DATA_KEY } from 'entities/financialRisks/const';
import { getCommercialInsurance } from 'entities/commercialProperty/api';
import { IFormInsurance } from 'entities/commercialProperty/lib/types';

import styles from 'entities/financialRisks/components/Step2/Step2.module.scss';

interface Props {
  moveBackward: () => void;
}

const StepTwoCommercial: FC<Props> = ({ moveBackward }) => {
  const { getValues, watch, control } = useFormContext();
  useSaveFormValuesToSessionStorage(getValues, SESSION_STORAGE_DATA_KEY);

  const handleBackward = useCallback(() => {
    moveBackward();
  }, [moveBackward]);

  const handleSubmit = useCallback(async () => {
    const values = getValues();
    await getCommercialInsurance(values as IFormInsurance);
  }, [getValues]);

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
      <Navigation handleBackward={handleBackward} handleSubmit={handleSubmit} />
    </section>
  );
};

export default memo(StepTwoCommercial);
