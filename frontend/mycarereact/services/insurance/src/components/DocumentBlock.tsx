import { Typography } from '@mui/material';
import { Input } from '@packages/shared/src/components';
import { useFormContext } from 'react-hook-form';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';

export const DocumentBlock = () => {
  const { control } = useFormContext();

  return (
    <fieldset>
      <Typography color='text.secondary' fontWeight='bold' mb={3} component='legend' variant='h6'>
        Паспортные данные:
      </Typography>
      <InputWrapper
        LeftInput={<Input control={control} name='seriesPassport' rules={{ required: true }} />}
        RightInput={<Input control={control} name='numberPassport' rules={{ required: true }} />}
      />
      <InputWrapper
        LeftInput={<Input control={control} name='nameFacilityIssued' rules={{ required: true }} />}
      />
    </fieldset>
  );
};
