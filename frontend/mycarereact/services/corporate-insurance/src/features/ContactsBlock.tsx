import { Typography } from '@mui/material';
import { Input, PhoneNumberField } from '@packages/shared/src/components';
import { useFormContext } from 'react-hook-form';
import { InputWrapper } from 'shared/ui';

export const ContactsBlock = () => {
  const { control } = useFormContext();

  return (
    <fieldset>
      <Typography color='text.secondary' fontWeight='bold' mb={3} component='legend' variant='h6'>
        Контактные данные:
      </Typography>
      <InputWrapper
        LeftInput={
          <Input
            defaultValue='blabla@mail.ru'
            control={control}
            name='email'
            rules={{ required: true }}
          />
        }
        RightInput={
          <PhoneNumberField
            defaultValue='+7(312)333-33-33'
            control={control}
            name='phoneNumber'
            rules={{ required: true }}
          />
        }
      />
    </fieldset>
  );
};
