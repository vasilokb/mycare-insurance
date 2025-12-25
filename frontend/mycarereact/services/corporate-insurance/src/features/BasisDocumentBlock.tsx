import { Typography } from '@mui/material';
import { CommonSelectField, Input } from '@packages/shared/src/components';
import { TYPE_BASIC_DOCUMENT } from 'entities/ciw/lib/const';
import { useFormContext } from 'react-hook-form';
import { CommonAllDatePicker, InputWrapper } from 'shared/ui';

export const BasisDocumentBlock = () => {
  const { control } = useFormContext();

  return (
    <fieldset>
      <Typography color='text.secondary' fontWeight='bold' mb={3} component='legend' variant='h6'>
        Документ-основания:
      </Typography>
      <InputWrapper
        LeftInput={
          <CommonSelectField
            control={control}
            name='typeDocument'
            rules={{ required: true }}
            options={TYPE_BASIC_DOCUMENT}
          />
        }
        RightInput={
          <Input
            defaultValue='ДА'
            control={control}
            name='numberDocument'
            rules={{ required: true }}
          />
        }
      />
      <InputWrapper
        LeftInput={
          <CommonAllDatePicker
            control={control}
            label='Дата начала действия'
            name='startDateDocument'
            rules={{ required: true }}
          />
        }
        RightInput={
          <CommonAllDatePicker
            control={control}
            label='Дата окончания действия'
            name='endDateDocument'
            rules={{ required: true }}
          />
        }
      />
    </fieldset>
  );
};
