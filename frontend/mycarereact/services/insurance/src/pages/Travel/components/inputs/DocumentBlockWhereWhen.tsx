import { Typography } from '@mui/material';
import { CommonDatePicker } from 'shared/ui/FormFields/FormFields';
import { Input } from '@packages/shared/src/components';
import { useFormContext } from 'react-hook-form';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';

export const DocumentBlockWhereWhen = () => {
  const { control } = useFormContext();

  return (
    <fieldset>
      <Typography color='text.secondary' fontWeight='bold' mb={3} component='legend' variant='h6'>
        Паспортные данные:
      </Typography>
      <InputWrapper
        LeftInput={<Input control={control} name='documentSeries' rules={{ required: true }} />}
        RightInput={<Input control={control} name='documentNumber' rules={{ required: true }} />}
      />
      <InputWrapper
        LeftInput={<Input control={control} name='issuedBy' rules={{ required: true }} />}
        RightInput={
          <CommonDatePicker
            control={control}
            name='whereFacilityIssued'
            rules={{ required: true }}
            label='Дата выдачи'
          />
        }
      />
    </fieldset>
  );
};
