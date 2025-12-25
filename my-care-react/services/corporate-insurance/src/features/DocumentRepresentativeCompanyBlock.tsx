import { Typography } from '@mui/material';
import {
  CommonTextField,
  CommonDatePicker,
  DatePickerForEndDateOfInsurance,
  InputWrapper,
} from 'shared/ui';
import { useFormContext } from 'react-hook-form';

export const DocumentRepresentativeCompanyBlock = () => {
  const { control, watch } = useFormContext();

  return (
    <fieldset>
      <Typography color="text.secondary" fontWeight="bold" mb={3} component="legend" variant="h6">
        Паспортные данные представителя компании:
      </Typography>
      <InputWrapper
        LeftInput={
          <CommonTextField
            control={control}
            name="seriesPassport"
            label="Серия"
            rules={{ required: true }}
          />
        }
        RightInput={
          <CommonTextField
            control={control}
            name="numberPassport"
            label="Номер"
            rules={{ required: true }}
          />
        }
      />
      <InputWrapper
        LeftInput={
          <CommonTextField control={control} name="nameFacilityIssued" rules={{ required: true }} />
        }
        RightInput={
          <CommonDatePicker
            control={control}
            label="Дата выдачи"
            name="dateOfBirthIssued"
            rules={{ required: true }}
          />
        }
      />
      <InputWrapper
        LeftInput={
          <DatePickerForEndDateOfInsurance
            label="Действителен до"
            name="dateIssuedDocument"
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
