import { Typography } from '@mui/material';
import { FC } from 'react';
import { useFormContext } from 'react-hook-form';

import { InputWrapper } from 'shared/ui';
import { Input } from '@packages/shared/src/components';

export const LegalAdressCompanyBlock: FC = () => {
  const { control } = useFormContext();

  return (
    <fieldset>
      <Typography color='text.secondary' fontWeight='bold' mb={3} component='legend' variant='h6'>
        Юридический адрес компании:
      </Typography>
      <InputWrapper
        LeftInput={<Input control={control} name='country' rules={{ required: true }} />}
        RightInput={
          <Input
            defaultValue='Московский'
            control={control}
            name='region'
            rules={{ required: true }}
          />
        }
      />
      <InputWrapper
        LeftInput={
          <Input defaultValue='Москва' control={control} name='city' rules={{ required: true }} />
        }
        RightInput={
          <Input
            defaultValue='Лужники'
            control={control}
            name='district'
            rules={{ required: false }}
          />
        }
      />
      <InputWrapper
        LeftInput={
          <Input defaultValue='Ленина' control={control} name='street' rules={{ required: true }} />
        }
        RightInput={
          <Input
            defaultValue='15'
            control={control}
            name='houseNumber'
            rules={{ required: true }}
          />
        }
      />

      <InputWrapper
        LeftInput={
          <Input defaultValue='1' control={control} name='buildNumber' rules={{ required: true }} />
        }
        RightInput={
          <Input
            defaultValue='15'
            control={control}
            name='apartNumber'
            rules={{ required: true }}
          />
        }
      />
    </fieldset>
  );
};
