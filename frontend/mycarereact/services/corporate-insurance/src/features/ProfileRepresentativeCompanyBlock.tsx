import { Typography } from '@mui/material';
import { useFormContext } from 'react-hook-form';

import { CommonDatePicker, InputWrapper } from 'shared/ui';
import { Input } from '@packages/shared/src/components';
import { getNYearsAgoDate } from 'shared/utils/Date/dateUtils';
import { FORM_FIELD_LABELS } from 'shared/ui/FormFields/const';

export const ProfileRepresentativeCompanyBlock = () => {
  const { control } = useFormContext();

  return (
    <fieldset>
      <Typography color='text.secondary' fontWeight='bold' mb={3} component='legend' variant='h6'>
        Данные представителя компании:
      </Typography>
      <InputWrapper
        LeftInput={
          <Input
            defaultValue='Вася'
            control={control}
            name='firstName'
            rules={{ required: true }}
          />
        }
        RightInput={
          <Input
            defaultValue='Пупкин'
            control={control}
            name='lastName'
            rules={{ required: true }}
          />
        }
      />
      <InputWrapper
        LeftInput={
          <Input
            defaultValue='Викторович'
            control={control}
            name='middle'
            rules={{ required: true }}
          />
        }
        RightInput={
          <CommonDatePicker
            control={control}
            minDate={getNYearsAgoDate(70)}
            maxDate={getNYearsAgoDate(18)}
            label={FORM_FIELD_LABELS.dateOfBirth}
            name='dateOfBirth'
            rules={{ required: true }}
          />
        }
      />
      <InputWrapper
        LeftInput={
          <Input
            defaultValue='Программист'
            control={control}
            name='jobTitle'
            rules={{ required: true }}
          />
        }
      />
    </fieldset>
  );
};
