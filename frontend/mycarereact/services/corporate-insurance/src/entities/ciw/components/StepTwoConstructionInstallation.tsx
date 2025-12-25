import { ApplicationBlock } from 'entities/ciw/components';
import styles from 'entities/financialRisks/components/Step2/Step2.module.scss';
import { SESSION_STORAGE_DATA_KEY } from 'entities/financialRisks/const';
import { BasisDocumentBlock } from 'features/BasisDocumentBlock';
import { ContactsBlock } from 'features/ContactsBlock';
import { DocumentRepresentativeCompanyBlock } from 'features/DocumentRepresentativeCompanyBlock';
import { InsurancePeriod } from 'features/InsurancePeriod';
import { LegalAdressCompanyBlock } from 'features/LegalAdressCompanyBlock';
import { ProfileCompanyBlock } from 'features/ProfileCompanyBlock';
import { ProfileRepresentativeCompanyBlock } from 'features/ProfileRepresentativeCompanyBlock';
import { FC, memo, useCallback } from 'react';
import { useFormContext } from 'react-hook-form';
import { useSaveFormValuesToSessionStorage } from 'shared/hooks/useSaveFormValuesToSessionStorage';
import { Checkbox } from '@packages/shared/src/components';
import { FORM_FIELD_LABELS } from 'shared/ui/FormFields/const';
import { Navigation } from 'shared/ui/FormFillingPageBlocks/Navigation/Navigation';
import { createRequestBody, getCiwInsurance } from '../api';
import { IFormCiwInsurance } from '../lib/types';

interface Props {
  moveBackward: () => void;
}

const StepTwoConstructionInstallation: FC<Props> = ({ moveBackward }) => {
  const { getValues, watch, control } = useFormContext();
  useSaveFormValuesToSessionStorage(getValues, SESSION_STORAGE_DATA_KEY);

  const handleBackward = () => {
    moveBackward();
  };

  const handleSubmit = useCallback(async () => {
    const values = getValues() as IFormCiwInsurance;
    const requestBody = createRequestBody(values);
    await getCiwInsurance(requestBody);
  }, [getValues]);

  return (
    <section id='personal' className={styles.block}>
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
      <Checkbox
        control={control}
        name='agreement'
        rules={{ required: true }}
        label={FORM_FIELD_LABELS.agreement}
      />
      <Navigation handleBackward={handleBackward} handleSubmit={handleSubmit} />
    </section>
  );
};

export default memo(StepTwoConstructionInstallation);
