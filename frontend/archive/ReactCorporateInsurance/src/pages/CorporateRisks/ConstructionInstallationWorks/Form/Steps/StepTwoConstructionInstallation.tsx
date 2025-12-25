import { FC } from 'react';
import { ProfileRepresentativeCompanyBlock } from 'pages/CorporateRisks/inputs/ProfileRepresentativeCompanyBlock';
import { useFormContext } from 'react-hook-form';
import { useSaveFormValuesToSessionStorage } from 'shared/hooks/useSaveFormValuesToSessionStorage';
import { SESSION_STORAGE_DATA_KEY } from 'pages/FinancialRisks/ApplicationFilling/const';
import { DocumentRepresentativeCompanyBlock } from '../../../inputs/DocumentRepresentativeCompanyBlock';
import { BasisDocumentBlock } from 'pages/CorporateRisks/inputs/BasisDocumentBlock';
import { ProfileCompanyBlock } from 'pages/CorporateRisks/inputs/ProfileCompanyBlock';
import { LegalAdressCompanyBlock } from '../../../inputs/LegalAdressCompanyBlock';
import { ContactsBlock } from '../../../inputs/ContactsBlock';
import { InsurancePeriod } from '../../../inputs/InsurancePeriod';
import { Navigation } from 'shared/ui/FormFillingPageBlocks/Navigation/Navigation';
import { ApplicationBlock } from 'pages/CorporateRisks/ConstructionInstallationWorks/Form/components/ApplicationBlock';
import { FORM_FIELD_LABELS } from 'shared/ui/FormFields/const';
import { CommonCheckboxField } from 'shared/ui/FormFields/FormFields';
import styles from 'pages/FinancialRisks/ApplicationFilling/components/FormBlock/components/Step2/Step2.module.scss';

interface Props {
  moveBackward: () => void;
}

export const StepTwoConstructionInstallation: FC<Props> = ({ moveBackward }) => {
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
      <ApplicationBlock />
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
