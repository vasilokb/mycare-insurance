import { Box, Button, Typography } from '@mui/material';
import styles from 'pages/DMS/ApplicationFilling/components/FormBlock/components/Step1/Step1.module.scss';
import { CITIES } from 'pages/DMS/const';
import { ProgramHouseInsurance } from 'pages/House/components/ProgramInsurance';

import { CommonRadioGroup } from '@packages/shared/src/components';
import { useSetDefaultValues } from 'pages/DMS/ApplicationFilling/components/FormBlock/components/Step1/hooks/useSetDefaultValues';
import { useFormContext } from 'react-hook-form';
import { PAYMENT_FREQUENCIES } from 'shared/consts';
import { FORM_FIELD_LABELS } from 'shared/ui/FormFields/const';
import {
  CommonDatePicker,
  CommonSelectField,
  DatePickerOnlyYear,
} from 'shared/ui/FormFields/FormFields';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';
import { getNYearsAgoDate } from 'shared/utils/Date/dateUtils';
import { BUILDING_MATERIALS, LOCATION, OLD_BUILDING } from './const';

interface Props {
  moveForward: () => void;
}

export const StepOneHouse = ({ moveForward }: Props) => {
  const { control, setValue, getValues } = useFormContext();

  useSetDefaultValues({ setValue, getValues });

  return (
    <section id='personal' className={styles.block}>
      <fieldset>
        <Typography color='text.secondary' fontWeight='bold' mb={3} component='legend' variant='h6'>
          Владелец дома
        </Typography>
        <InputWrapper
          LeftInput={
            <CommonDatePicker
              name='dateOfBirth'
              minDate={getNYearsAgoDate(70)}
              maxDate={getNYearsAgoDate(18)}
            />
          }
        />
      </fieldset>
      <fieldset>
        <Typography color='text.secondary' fontWeight='bold' mb={3} component='legend' variant='h6'>
          Жилой дом
        </Typography>
        <InputWrapper
          LeftInput={
            <CommonSelectField
              control={control}
              name='cityFlat'
              rules={{ required: true }}
              options={CITIES}
              label={FORM_FIELD_LABELS.city}
            />
          }
          RightInput={
            <DatePickerOnlyYear
              control={control}
              name='flatBirth'
              rules={{ required: true }}
              minDate={new Date(1930, 0, 1)}
              maxDate={new Date()}
              label='Год постройки дома'
            />
          }
        />
        <InputWrapper
          LeftInput={
            <CommonSelectField
              control={control}
              name='walls'
              rules={{ required: true }}
              options={BUILDING_MATERIALS}
              label={FORM_FIELD_LABELS.walls}
            />
          }
          RightInput={
            <CommonSelectField
              control={control}
              name='location'
              rules={{ required: true }}
              options={LOCATION}
              label={FORM_FIELD_LABELS.location}
            />
          }
        />
        <InputWrapper
          LeftInput={
            <CommonSelectField
              control={control}
              name='oldBuilding'
              rules={{ required: true }}
              options={OLD_BUILDING}
              label={FORM_FIELD_LABELS.oldBuilding}
            />
          }
        />
      </fieldset>
      <fieldset>
        <Typography color='text.secondary' fontWeight='bold' mb={3} component='legend' variant='h6'>
          Программа страхования
        </Typography>
        <ProgramHouseInsurance />
      </fieldset>
      <fieldset>
        <Typography color='text.secondary' fontWeight='bold' mb={3} component='legend' variant='h6'>
          Периодичность оплаты
        </Typography>
        <CommonRadioGroup control={control} name='paymentFrequency' options={PAYMENT_FREQUENCIES} />
      </fieldset>
      <Box mt={3} textAlign='right'>
        <Button className={styles.sendButton} variant='contained' onClick={moveForward}>
          Оформить заявку
        </Button>
      </Box>
    </section>
  );
};
