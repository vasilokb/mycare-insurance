import { Typography } from '@mui/material';
import { CommonTextField, CommonDatePicker } from 'shared/ui/FormFields/FormFields';
import { useFormContext } from 'react-hook-form';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';

export const DocumentRepresentativeCompanyBlock = () => {
  const { control } = useFormContext();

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
          <CommonDatePicker
            control={control}
            label="Действителен до"
            name="dateIssuedDocument"
            rules={{ required: true }}
          />
        }
      />
    </fieldset>
  );
};
