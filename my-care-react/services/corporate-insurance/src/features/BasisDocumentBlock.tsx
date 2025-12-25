import { Typography } from '@mui/material';
import { CommonTextField, CommonSelectField, CommonAllDatePicker, InputWrapper } from 'shared/ui';
import { useFormContext } from 'react-hook-form';
import { TYPE_BASIC_DOCUMENT } from 'entities/ciw/lib/const';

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
          <CommonAllDatePicker
            control={control}
            label="Дата начала действия"
            name="startDateDocument"
            rules={{ required: true }}
          />
        }
        RightInput={
          <CommonAllDatePicker
            control={control}
            label="Дата окончания действия"
            name="endDateDocument"
            rules={{ required: true }}
          />
        }
      />
    </fieldset>
  );
};
