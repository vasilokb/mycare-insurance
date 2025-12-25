import { Box, Button, Typography } from '@mui/material';
import { useFormContext } from 'react-hook-form';
import styles from './Step1.module.scss';
import { FC, useContext } from 'react';

import {
  CheckedSwitchField,
  CommonDatePicker,
  CommonRadioGroup,
  CommonSelectField,
  CommonSwitchField,
} from 'shared/ui/FormFields/FormFields';
import { FORM_FIELD_LABELS } from 'shared/ui/FormFields/const';
import { ModalContext } from 'providers/ModalProvider';
import { NotAuthorized } from 'shared/ui/ModalContent/NotAuthorized/NotAuthorized';
import { useSaveFormValuesToSessionStorage } from 'shared/hooks/useSaveFormValuesToSessionStorage';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';
import { useSetDefaultValues } from './hooks/useSetDefaultValues';
import { getNMonthAgoDate, getNYearsAgoDate } from 'shared/utils/Date/dateUtils';
import {
  CITIES,
  PAYMENT_FREQUENCIES,
  SERVICES,
  SESSION_STORAGE_DATA_KEY,
} from 'pages/FinancialRisks/ApplicationFilling/const';

interface Props {
  moveForward: () => void;
}

export const Step1: FC<Props> = ({ moveForward }) => {
  const { control, trigger, setValue, getValues } = useFormContext();

  const { handleOpen, handleClose, setContent } = useContext(ModalContext);

  const isAuthorized = true;

  useSetDefaultValues({ setValue, getValues });

  const handleForward = async () => {
    const isValidated = await trigger(['dateOfBirthOfInsured', 'insuranceCity']);
    if (!isValidated) {
      return;
    }

    if (!isAuthorized) {
      setContent(NotAuthorized(handleClose));
      handleOpen();
    } else {
      moveForward();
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
        <div className={styles.inputWrapper}>
          {Object.keys(SERVICES).map((service: keyof typeof SERVICES) => {
            const { label, name, checked } = SERVICES[service];
            if (checked) {
              return <CheckedSwitchField key={label} control={control} name={name} label={label} />;
            }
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
        <Button className={styles.sendButton} variant="contained" onClick={handleForward}>
          Оформить заявку
        </Button>
      </Box>
    </section>
  );
};
