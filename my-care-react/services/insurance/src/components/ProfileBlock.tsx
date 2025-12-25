import { Typography } from '@mui/material';
import { CommonTextField, CommonDatePicker } from 'shared/ui/FormFields/FormFields';
import { useFormContext } from 'react-hook-form';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';
import { getNYearsAgoDate } from 'shared/utils/Date/dateUtils';

export const ProfileBlock = () => {
  const { control } = useFormContext();

  return (
    <fieldset>
      <Typography color="text.secondary" fontWeight="bold" mb={3} component="legend" variant="h6">
        Личные данные:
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
            name="middleName"
            rules={{ required: false }}
          />
        }
        RightInput={
          <CommonDatePicker
            control={control}
            minDate={getNYearsAgoDate(124)}
            label="Дата рождения"
            name="dateOfBirth"
            rules={{ required: true }}
          />
        }
      />
    </fieldset>
  );
};
