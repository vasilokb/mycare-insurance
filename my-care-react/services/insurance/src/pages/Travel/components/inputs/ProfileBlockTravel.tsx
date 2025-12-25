import { Typography } from '@mui/material';
import { CommonTextField, CommonDatePicker } from 'shared/ui/FormFields/FormFields';
import { useFormContext } from 'react-hook-form';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';

export const ProfileBlockTravel = () => {
  const { control, getValues } = useFormContext();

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
            rules={{ required: true }}
          />
        }
        RightInput={
          <CommonDatePicker
            control={control}
            label="Дата рождения"
            name="dateOfBirth"
            rules={{ required: true }}
            defaultValue={getValues('insuredBirthDate')}
            isDisabled={true}
          />
        }
      />
    </fieldset>
  );
};
