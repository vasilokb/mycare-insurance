import { Typography } from '@mui/material';
import { Input } from '@packages/shared/src/components';
import { useFormContext } from 'react-hook-form';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';

export const LegalAdressCompanyBlock = () => {
  const { control } = useFormContext();

  return (
    <fieldset>
      <Typography color='text.secondary' fontWeight='bold' mb={3} component='legend' variant='h6'>
        Юридический адрес компании:
      </Typography>
      <InputWrapper
        LeftInput={
          <Input
            control={control}
            name='country'
            rules={{ required: true }}
            defaultValue='Россия'
            disabled={true}
          />
        }
        RightInput={<Input control={control} name='region' rules={{ required: true }} />}
      />
      <InputWrapper
        LeftInput={<Input control={control} name='city' rules={{ required: true }} />}
        RightInput={<Input control={control} name='district' rules={{ required: false }} />}
      />
      <InputWrapper
        LeftInput={<Input control={control} name='street' rules={{ required: true }} />}
        RightInput={<Input control={control} name='houseNumber' rules={{ required: true }} />}
      />

      <InputWrapper
        LeftInput={<Input control={control} name='buildNumber' rules={{ required: true }} />}
        RightInput={<Input control={control} name='apartNumber' rules={{ required: true }} />}
      />
    </fieldset>
  );
};
