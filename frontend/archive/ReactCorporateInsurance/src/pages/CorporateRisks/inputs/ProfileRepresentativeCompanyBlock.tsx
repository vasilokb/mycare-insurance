import { Typography } from '@mui/material';
import { CommonTextField, CommonDatePicker } from 'shared/ui/FormFields/FormFields';
import { useFormContext } from 'react-hook-form';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';
import { getNYearsAgoDate } from 'shared/utils/Date/dateUtils';

export const ProfileRepresentativeCompanyBlock = () => {
  const { control } = useFormContext();

  return (
    <fieldset>
      <Typography color="text.secondary" fontWeight="bold" mb={3} component="legend" variant="h6">
        Данные представителя компании:
      </Typography>
      <InputWrapper
        LeftInput={
          <CommonTextField control={control} name="firstName" rules={{ required: true }} />
        }
        RightInput={
          <CommonTextField control={control} name="lastName" rules={{ required: true }} />
        }
      />
      <InputWrapper
        LeftInput={
          <CommonTextField
            label="Отчество"
            control={control}
            name="middle"
            rules={{ required: true }}
          />
        }
        RightInput={
          <CommonDatePicker
            control={control}
            minDate={getNYearsAgoDate(70)}
            maxDate={getNYearsAgoDate(18)}
            label="Дата рождения"
            name="dateOfBirth"
            rules={{ required: true }}
          />
        }
      />
      <InputWrapper
        LeftInput={
          <CommonTextField
            label="Должность"
            control={control}
            name="jobTitle"
            rules={{ required: true }}
          />
        }
      />
    </fieldset>
  );
};
