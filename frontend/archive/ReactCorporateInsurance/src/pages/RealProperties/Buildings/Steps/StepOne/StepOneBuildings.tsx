import { Box, Button, Typography } from '@mui/material';
import { useFormContext } from 'react-hook-form';
import { FC, useContext, useEffect } from 'react';

import {
  CommonCheckboxField,
  CommonNumberField,
  CommonRadioGroup,
  CommonSelectField,
  DatePickerOnlyYear,
} from 'shared/ui/FormFields/FormFields';
import { FORM_FIELD_LABELS } from 'shared/ui/FormFields/const';
import { ModalContext } from 'providers/ModalProvider';
import { NotAuthorized } from 'shared/ui/ModalContent/NotAuthorized/NotAuthorized';
import { useSaveFormValuesToSessionStorage } from 'shared/hooks/useSaveFormValuesToSessionStorage';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';

import { SESSION_STORAGE_DATA_KEY } from 'pages/FinancialRisks/ApplicationFilling/const';
import {
  PAYMENT_FREQUENCIES,
  CITIES,
} from 'pages/CorporateRisks/ConstructionInstallationWorks/Form/const';
import styles from '../../../../FinancialRisks/ApplicationFilling/components/FormBlock/components/Step1/Step1.module.scss';
interface Props {
  moveForward: () => void;
}

export const StepOneBuildings: FC<Props> = ({ moveForward }) => {
  const { trigger, watch, control, getValues } = useFormContext();
  const { handleOpen, handleClose, setContent } = useContext(ModalContext);
  const isAuthorized = true;

  const handleForward = async () => {
    const isValidated = await trigger([
      'insuranceCity',
      'yearOfConstruction',
      'buildingsSquare',
      'typeRisk',
      'paymentFrequency',
    ]);
    if (!isAuthorized) {
      setContent(NotAuthorized(handleClose));
      handleOpen();
    }
    if (isValidated) {
      moveForward();
    }
  };

  useEffect(() => {
    if (watch('typeRisk')) {
      trigger('typeRisk');
    }
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [watch('typeRisk.fire'), watch('typeRisk.water')]);
  useSaveFormValuesToSessionStorage(getValues, SESSION_STORAGE_DATA_KEY);

  return (
    <section id="personal" className={styles.block}>
      <fieldset>
        <Typography color="text.secondary" fontWeight="bold" mb={3} component="legend" variant="h6">
          Выберите параметры страховки
        </Typography>
        <InputWrapper
          LeftInput={
            <CommonSelectField
              control={control}
              name="insuranceCity"
              rules={{ required: true }}
              options={CITIES}
              label={FORM_FIELD_LABELS.insuranceCity}
            />
          }
          RightInput={
            <DatePickerOnlyYear
              minDate={(() => {
                const past = new Date();
                past.setFullYear(1930);
                return past;
              })()}
              control={control}
              name="yearOfConstruction"
              rules={{ required: true }}
              label={FORM_FIELD_LABELS.yearOfConstruction}
            />
          }
        />
        <InputWrapper
          LeftInput={
            <CommonNumberField
              control={control}
              name="buildingsSquare"
              rules={{ required: true }}
              label={FORM_FIELD_LABELS.buildingsSquare}
            />
          }
        />
      </fieldset>
      <fieldset>
        <Typography color="text.secondary" mb={3} component="legend" variant="subtitle1">
          Страховые риски:
        </Typography>
        <InputWrapper
          LeftInput={
            <Box>
              <CommonCheckboxField control={control} name="typeRisk.water" label="Затопление" />
              <CommonCheckboxField control={control} name="typeRisk.fire" label="Пожар" />
            </Box>
          }
        />
      </fieldset>
      <fieldset>
        <Typography color="text.secondary" mb={3} component="legend" variant="subtitle1">
          Периодичность оплаты
        </Typography>
        <CommonRadioGroup
          control={control}
          name="paymentFrequency"
          options={PAYMENT_FREQUENCIES}
          defaultValue={PAYMENT_FREQUENCIES.find((el) => el.value === '12').value}
        />
      </fieldset>
      <Box mt={3} textAlign="right">
        <Button className={styles.sendButton} variant="contained" onClick={handleForward}>
          Оформить заявку
        </Button>
      </Box>
    </section>
  );
};
