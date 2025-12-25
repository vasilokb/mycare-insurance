import { FC } from 'react';
import { useFormContext } from 'react-hook-form';
import { Typography } from '@mui/material';

import { CommonTextField, InputWrapper } from 'shared/ui';
import { FORM_FIELD_LABELS } from 'shared/ui/FormFields/const';

export const LegalAdressCompanyBlock: FC = () => {
  const { control } = useFormContext();

  return (
    <fieldset>
      <Typography color="text.secondary" fontWeight="bold" mb={3} component="legend" variant="h6">
        Юридический адрес компании:
      </Typography>
      <InputWrapper
        LeftInput={
          <CommonTextField
            control={control}
            name="country"
            rules={{ required: true }}
            label={FORM_FIELD_LABELS.country}
            defaultValue="Россия"
            disabled
          />
        }
        RightInput={
          <CommonTextField
            control={control}
            name="region"
            rules={{ required: true }}
            label={FORM_FIELD_LABELS.region}
          />
        }
      />
      <InputWrapper
        LeftInput={
          <CommonTextField
            control={control}
            name="city"
            rules={{ required: true }}
            label={FORM_FIELD_LABELS.city}
          />
        }
        RightInput={
          <CommonTextField
            control={control}
            name="district"
            rules={{ required: false }}
            label={FORM_FIELD_LABELS.district}
          />
        }
      />
      <InputWrapper
        LeftInput={
          <CommonTextField
            control={control}
            name="street"
            rules={{ required: true }}
            label={FORM_FIELD_LABELS.street}
          />
        }
        RightInput={
          <CommonTextField
            control={control}
            name="houseNumber"
            rules={{ required: true }}
            label={FORM_FIELD_LABELS.houseNumber}
          />
        }
      />

      <InputWrapper
        LeftInput={
          <CommonTextField
            control={control}
            name="buildNumber"
            rules={{ required: true }}
            label={FORM_FIELD_LABELS.buildNumber}
          />
        }
        RightInput={
          <CommonTextField
            control={control}
            name="apartNumber"
            rules={{ required: true }}
            label={FORM_FIELD_LABELS.apartNumber}
          />
        }
      />
    </fieldset>
  );
};
