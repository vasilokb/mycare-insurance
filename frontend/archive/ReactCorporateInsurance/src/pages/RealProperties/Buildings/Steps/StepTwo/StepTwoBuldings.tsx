import { FC } from 'react';
import { ProfileRepresentativeCompanyBlock } from 'pages/CorporateRisks/inputs/ProfileRepresentativeCompanyBlock';
import { useFormContext } from 'react-hook-form';
import { useSaveFormValuesToSessionStorage } from 'shared/hooks/useSaveFormValuesToSessionStorage';
import { SESSION_STORAGE_DATA_KEY } from 'pages/FinancialRisks/ApplicationFilling/const';
import { DocumentRepresentativeCompanyBlock } from 'pages/CorporateRisks/inputs/DocumentRepresentativeCompanyBlock';
import { BasisDocumentBlock } from 'pages/CorporateRisks/inputs/BasisDocumentBlock';
import { ProfileCompanyBlock } from 'pages/CorporateRisks/inputs/ProfileCompanyBlock';
import { LegalAdressCompanyBlock } from 'pages/CorporateRisks/inputs/LegalAdressCompanyBlock';
import { ContactsBlock } from 'pages/CorporateRisks/inputs/ContactsBlock';
import { InsurancePeriod } from 'pages/CorporateRisks/inputs/InsurancePeriod';
import { Navigation } from 'shared/ui/FormFillingPageBlocks/Navigation/Navigation';
import { FORM_FIELD_LABELS } from 'shared/ui/FormFields/const';
import { CommonCheckboxField } from 'shared/ui/FormFields/FormFields';
import styles from 'pages/FinancialRisks/ApplicationFilling/components/FormBlock/components/Step2/Step2.module.scss';

interface Props {
  moveBackward: () => void;
}

export const StepTwoBuildings: FC<Props> = ({ moveBackward }) => {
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
