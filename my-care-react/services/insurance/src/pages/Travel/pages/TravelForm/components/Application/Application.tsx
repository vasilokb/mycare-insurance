import { ContactsBlock } from 'pages/Travel/components/inputs/ContactsBlock';
import { ProfileAddressBlock } from 'pages/Travel/components/inputs/ProfileAddressBlock';
import { CommonCheckboxField } from 'shared/ui/FormFields/FormFields';
import { useFormContext } from 'react-hook-form';
import { FORM_FIELD_LABELS } from 'shared/ui/FormFields/const';
import { ProfileBlockTravel } from 'pages/Travel/components/inputs/ProfileBlockTravel';
import { DocumentBlockWhereWhen } from 'pages/Travel/components/inputs/DocumentBlockWhereWhen';
import { NavigatTravel } from './NavigateTravel';

type Props = {
  moveBackward: () => void;
  fields2: string[];
  setActiveStep: React.Dispatch<React.SetStateAction<number>>;
};

export const Application = ({ moveBackward, fields2, setActiveStep }: Props) => {
  const form = useFormContext();
  return (
    <div>
      <ProfileBlockTravel />
      <DocumentBlockWhereWhen />
      <ContactsBlock />
      <ProfileAddressBlock />
      <CommonCheckboxField
        control={form.control}
        name="agreement"
        rules={{ required: true }}
        label={FORM_FIELD_LABELS.agreement}
      />
      <NavigatTravel
        handleBackward={moveBackward}
        fields2={fields2}
        setActiveStep={setActiveStep}
      />
    </div>
  );
};
