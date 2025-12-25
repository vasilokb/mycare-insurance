import { Typography } from '@mui/material';
import { useFormContext } from 'react-hook-form';
import { InputWrapper } from 'shared/ui';
import { Input } from '@packages/shared/src/components';

export const ProfileCompanyBlock = () => {
  const { control } = useFormContext();

  return (
    <fieldset>
      <Typography color='text.secondary' fontWeight='bold' mb={3} component='legend' variant='h6'>
        Данные компании:
      </Typography>
      <InputWrapper
        LeftInput={
          <Input
            defaultValue='Яндекс'
            control={control}
            name='fullNameCompany'
            rules={{ required: true }}
          />
        }
        RightInput={
          <Input
            defaultValue='Я'
            control={control}
            name='shortNameCompany'
            rules={{ required: true }}
          />
        }
      />
      <InputWrapper
        LeftInput={
          <Input
            defaultValue='312312312312'
            control={control}
            name='inn'
            rules={{ required: true }}
          />
        }
        RightInput={
          <Input
            defaultValue='3123213123111'
            control={control}
            name='ogrn'
            rules={{ required: true }}
          />
        }
      />
      <InputWrapper
        LeftInput={
          <Input defaultValue='123333333' control={control} name='kpp' rules={{ required: true }} />
        }
      />
    </fieldset>
  );
};
