import { Typography } from '@mui/material';
import {
  CommonTextField,
  CommonDatePicker,
  CommonSelectField,
} from 'shared/ui/FormFields/FormFields';
import { useFormContext } from 'react-hook-form';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';
import { getNYearsAgoDate } from 'shared/utils/Date/dateUtils';
import { TYPE_BASIC_DOCUMENT } from 'pages/CorporateRisks/ConstructionInstallationWorks/Form/const';

export const BasisDocumentBlock = () => {
  const { control } = useFormContext();

  return (
    <fieldset>
      <Typography color="text.secondary" fontWeight="bold" mb={3} component="legend" variant="h6">
        Документ-основания:
      </Typography>
      <InputWrapper
        LeftInput={
          <CommonSelectField
            control={control}
            name="typeDocument"
            label="Тип документа"
            rules={{ required: true }}
            options={TYPE_BASIC_DOCUMENT}
          />
        }
        RightInput={
          <CommonTextField
            control={control}
            name="numberDocument"
            label="Номер документа"
            rules={{ required: true }}
          />
        }
      />
      <InputWrapper
        LeftInput={
          <CommonDatePicker
            control={control}
            minDate={getNYearsAgoDate(70)}
            maxDate={getNYearsAgoDate(18)}
            label="Дата начала действия"
            name="startDateDocument"
            rules={{ required: true }}
          />
        }
        RightInput={
          <CommonDatePicker
            control={control}
            minDate={getNYearsAgoDate(70)}
            maxDate={getNYearsAgoDate(18)}
            label="Дата окончания действия"
            name="endDateDocument"
            rules={{ required: true }}
          />
        }
      />
    </fieldset>
  );
};
