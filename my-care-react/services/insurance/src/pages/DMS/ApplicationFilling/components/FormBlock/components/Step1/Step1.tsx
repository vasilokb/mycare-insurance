import { Box, Button, Typography } from '@mui/material';
import { CITIES, SERVICES, SESSION_STORAGE_DATA_KEY } from 'pages/DMS/const';
import { type SyntheticEvent } from 'react';
import { useFormContext } from 'react-hook-form';
import { PAYMENT_FREQUENCIES } from 'shared/consts';
import { useSaveFormValuesToSessionStorage } from 'shared/hooks/useSaveFormValuesToSessionStorage';
import {
  CommonDatePicker,
  CommonRadioGroup,
  CommonSelectField,
  CommonSwitchField,
} from 'shared/ui/FormFields/FormFields';
import { FORM_FIELD_LABELS } from 'shared/ui/FormFields/const';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';
import { getNMonthAgoDate, getNYearsAgoDate } from 'shared/utils/Date/dateUtils';
import styles from './Step1.module.scss';
import { useSetDefaultValues } from './hooks/useSetDefaultValues';

interface Props {
  moveForward: () => void;
}

export const Step1 = ({ moveForward }: Props) => {
  const { control, setValue, getValues } = useFormContext();

  useSetDefaultValues({ setValue, getValues });

  const handleClick = (e: SyntheticEvent) => {
    const target = e.target as HTMLInputElement;

    if (target.name === 'dentalCare') {
      setValue('dentalCare', target.checked);
    }

    if (target.name === 'emergencyMedicalCare') {
      setValue('emergencyMedicalCare', target.checked);
    }

    if (target.name === 'emergencyHospitalization') {
      setValue('emergencyHospitalization', target.checked);
    }
  };

  useSaveFormValuesToSessionStorage(getValues, SESSION_STORAGE_DATA_KEY);

  return (
    <section id="personal" className={styles.block}>
      <fieldset>
        <Typography color="text.secondary" fontWeight="bold" mb={3} component="legend" variant="h6">
          Выберите параметры страховки
        </Typography>
        <InputWrapper
          LeftInput={
            <CommonDatePicker
              control={control}
              minDate={getNYearsAgoDate(70)}
              maxDate={getNMonthAgoDate(1)}
              label={FORM_FIELD_LABELS.dateOfBirth}
              name="dateOfBirthOfInsured"
              rules={{ required: true }}
            />
          }
          RightInput={
            <CommonSelectField
              control={control}
              name="insuranceCity"
              rules={{ required: true }}
              options={CITIES}
              label={FORM_FIELD_LABELS.insuranceCity}
            />
          }
        />
      </fieldset>
      <fieldset>
        <Typography color="text.secondary" fontWeight="bold" mb={3} component="legend" variant="h6">
          Выберите медицинские услуги
        </Typography>
        <div className={styles.inputWrapper} onClick={handleClick} onKeyDown={handleClick}>
          {Object.keys(SERVICES).map((service: keyof typeof SERVICES) => {
            const { label, name } = SERVICES[service];
            return <CommonSwitchField key={label} control={control} name={name} label={label} />;
          })}
        </div>
      </fieldset>
      <fieldset>
        <Typography color="text.secondary" fontWeight="bold" mb={3} component="legend" variant="h6">
          Периодичность оплаты
        </Typography>
        <CommonRadioGroup control={control} name="paymentFrequency" options={PAYMENT_FREQUENCIES} />
      </fieldset>
      <Box mt={3} textAlign="right">
        <Button className={styles.sendButton} variant="contained" onClick={moveForward}>
          Оформить заявку
        </Button>
      </Box>
    </section>
  );
};
