import { Typography } from '@mui/material';
import { Input, PhoneNumberField } from '@packages/shared/src/components';
import { useFormContext } from 'react-hook-form';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';

export const ContactsBlock = () => {
  const { control } = useFormContext();

  return (
    <fieldset>
      <Typography color='text.secondary' fontWeight='bold' mb={3} component='legend' variant='h6'>
        Контактные данные:
      </Typography>
      <InputWrapper
        LeftInput={<Input control={control} name='email' rules={{ required: true }} />}
        RightInput={
          <PhoneNumberField control={control} name='phoneNumber' rules={{ required: true }} />
        }
      />
    </fieldset>
  );
};
