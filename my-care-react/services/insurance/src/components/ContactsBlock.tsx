import { Typography } from '@mui/material';
import { CommonTextField, PhoneNumberField } from 'shared/ui/FormFields/FormFields';
import { useFormContext } from 'react-hook-form';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';

export const ContactsBlock = () => {
  const { control } = useFormContext();

  return (
    <fieldset>
      <Typography color="text.secondary" fontWeight="bold" mb={3} component="legend" variant="h6">
        Контактные данные:
      </Typography>
      <InputWrapper
        LeftInput={<CommonTextField control={control} name="email" rules={{ required: true }} />}
        RightInput={
          <PhoneNumberField
            control={control}
            name="phoneNumber"
            label="Телефон"
            rules={{ required: true }}
          />
        }
      />
    </fieldset>
  );
};
