import { useFormContext } from 'react-hook-form';
import { FC } from 'react';
import { CommonCheckboxField } from 'shared/ui/FormFields/FormFields';
import { FORM_FIELD_LABELS } from 'shared/ui/FormFields/const';
import { ProfileRepresentativeCompanyBlock } from 'pages/CorporateRisks/inputs/ProfileRepresentativeCompanyBlock';
import { DocumentRepresentativeCompanyBlock } from 'pages/CorporateRisks/inputs/DocumentRepresentativeCompanyBlock';
import { ProfileCompanyBlock } from 'pages/CorporateRisks/inputs/ProfileCompanyBlock';
import { LegalAdressCompanyBlock } from 'pages/CorporateRisks/inputs/LegalAdressCompanyBlock';
import { ContactsBlock } from 'pages/CorporateRisks/inputs/ContactsBlock';
import { InsurancePeriod } from 'pages/CorporateRisks/inputs/InsurancePeriod';
import { useSaveFormValuesToSessionStorage } from 'shared/hooks/useSaveFormValuesToSessionStorage';
import { SESSION_STORAGE_DATA_KEY } from 'pages/FinancialRisks/ApplicationFilling/const';
import { Navigation } from 'shared/ui/FormFillingPageBlocks/Navigation/Navigation';
import { BasisDocumentBlock } from 'pages/CorporateRisks/inputs/BasisDocumentBlock';
import styles from '../../../../FinancialRisks/ApplicationFilling/components/FormBlock/components/Step1/Step1.module.scss';
interface Props {
  moveBackward: () => void;
}

export const StepTwoCargo: FC<Props> = ({ moveBackward }) => {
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
