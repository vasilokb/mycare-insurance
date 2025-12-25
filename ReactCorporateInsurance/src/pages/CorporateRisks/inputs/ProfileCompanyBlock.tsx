import { Typography } from '@mui/material';
import { CommonTextField } from 'shared/ui/FormFields/FormFields';
import { useFormContext } from 'react-hook-form';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';

export const ProfileCompanyBlock = () => {
  const { control } = useFormContext();

  return (
    <fieldset>
      <Typography color="text.secondary" fontWeight="bold" mb={3} component="legend" variant="h6">
        Данные компании:
      </Typography>
      <InputWrapper
        LeftInput={
          <CommonTextField
            control={control}
            name="fullNameCompany"
            label="Полное наименование"
            rules={{ required: true }}
          />
        }
        RightInput={
          <CommonTextField
            control={control}
            name="shortNameCompany"
            label="Сокращенное наименование"
            rules={{ required: true }}
          />
        }
      />
      <InputWrapper
        LeftInput={
          <CommonTextField control={control} name="inn" label="ИНН" rules={{ required: true }} />
        }
        RightInput={
          <CommonTextField control={control} name="ogrn" label="ОГРН" rules={{ required: true }} />
        }
      />
      <InputWrapper
        LeftInput={
          <CommonTextField control={control} name="kpp" label="КПП" rules={{ required: true }} />
        }
      />
    </fieldset>
  );
};
