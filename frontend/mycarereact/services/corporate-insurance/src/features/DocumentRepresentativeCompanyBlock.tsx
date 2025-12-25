import { Typography } from '@mui/material';
import { useFormContext } from 'react-hook-form';
import { CommonDatePicker, DatePickerForEndDateOfInsurance, InputWrapper } from 'shared/ui';
import { Input } from '@packages/shared/src/components';

export const DocumentRepresentativeCompanyBlock = () => {
  const { control, watch } = useFormContext();

  return (
    <fieldset>
      <Typography color='text.secondary' fontWeight='bold' mb={3} component='legend' variant='h6'>
        Паспортные данные представителя компании:
      </Typography>
      <InputWrapper
        LeftInput={
          <Input
            defaultValue='1234'
            control={control}
            name='seriesPassport'
            rules={{ required: true }}
          />
        }
        RightInput={
          <Input
            defaultValue='321223'
            control={control}
            name='numberPassport'
            rules={{ required: true }}
          />
        }
      />
      <InputWrapper
        LeftInput={
          <Input
            defaultValue='РФ'
            control={control}
            name='nameFacilityIssued'
            rules={{ required: true }}
          />
        }
        RightInput={
          <CommonDatePicker
            control={control}
            label='Дата выдачи'
            name='dateOfBirthIssued'
            rules={{ required: true }}
          />
        }
      />
      <InputWrapper
        LeftInput={
          <DatePickerForEndDateOfInsurance
            label='Действителен до'
            name='dateIssuedDocument'
            minDate={(() => {
              const today = watch('dateDeparture') ? new Date(watch('dateDeparture')) : new Date();
              today.setHours(0, 0, 0, 0);
              return new Date(today.setDate(today.getDate() + 1));
            })()}
          />
        }
      />
    </fieldset>
  );
};
