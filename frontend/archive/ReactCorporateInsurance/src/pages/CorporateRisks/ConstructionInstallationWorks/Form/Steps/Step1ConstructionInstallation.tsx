import { Box, Button, Typography } from '@mui/material';
import { useFormContext } from 'react-hook-form';
import { FC, useContext } from 'react';

import {
  CommonRadioGroup,
  CommonSelectField,
  CommonNumberField,
} from 'shared/ui/FormFields/FormFields';
import { FORM_FIELD_LABELS } from 'shared/ui/FormFields/const';
import { ModalContext } from 'providers/ModalProvider';
import { NotAuthorized } from 'shared/ui/ModalContent/NotAuthorized/NotAuthorized';
import { useSaveFormValuesToSessionStorage } from 'shared/hooks/useSaveFormValuesToSessionStorage';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';

import { SESSION_STORAGE_DATA_KEY } from 'pages/FinancialRisks/ApplicationFilling/const';
import {
  TYPE_RISK,
  TYPES_WORK,
  PAYMENT_FREQUENCIES,
  CITIES,
} from 'pages/CorporateRisks/ConstructionInstallationWorks/Form/const';
import styles from '../../../../FinancialRisks/ApplicationFilling/components/FormBlock/components/Step1/Step1.module.scss';
interface Props {
  moveForward: () => void;
}

export const StepOneConstructionInstallation: FC<Props> = ({ moveForward }) => {
  const form = useFormContext();
  const { handleOpen, handleClose, setContent } = useContext(ModalContext);
  const isAuthorized = true;

  const handleForward = async () => {
    const isValidated = await form.trigger([
      'insuranceCity',
      'insuranceSquare',
      'insuranceSum',
      'insuranceType',
    ]);
    if (!isAuthorized) {
      setContent(NotAuthorized(handleClose));
      handleOpen();
    }
    if (isValidated) {
      moveForward();
    }
  };

  useSaveFormValuesToSessionStorage(form.getValues, SESSION_STORAGE_DATA_KEY);

  return (
    <section id="personal" className={styles.block}>
      <fieldset>
        <Typography color="text.secondary" fontWeight="bold" mb={3} component="legend" variant="h6">
          Выберите параметры страховки
        </Typography>
        <InputWrapper
          LeftInput={
            <CommonSelectField
              control={form.control}
              name="insuranceCity"
              rules={{ required: true }}
              options={CITIES}
              label={FORM_FIELD_LABELS.insuranceCity}
            />
          }
          RightInput={
            <CommonNumberField
              control={form.control}
              name="insuranceSquare"
              rules={{ required: true }}
              label={FORM_FIELD_LABELS.constructionSquare}
            />
          }
        />
        <InputWrapper
          LeftInput={
            <CommonSelectField
              control={form.control}
              name="insuranceType"
              rules={{ required: true }}
              options={TYPES_WORK}
              label={FORM_FIELD_LABELS.insuranceType}
            />
          }
        />
      </fieldset>
      <fieldset>
        <Typography color="text.secondary" mb={3} component="legend" variant="subtitle1">
          Тип риска
        </Typography>
        <CommonRadioGroup
          control={form.control}
          name="typeRisk"
          options={TYPE_RISK}
          defaultValue={TYPE_RISK.find((el) => el.value === 'Базовый').value}
        />
        <InputWrapper
          LeftInput={
            <CommonNumberField
              control={form.control}
              name="insuranceSum"
              rules={{ required: true }}
              label={FORM_FIELD_LABELS.insuranceSum}
            />
          }
        />
      </fieldset>
      <fieldset>
        <Typography color="text.secondary" mb={3} component="legend" variant="subtitle1">
          Периодичность оплаты
        </Typography>
        <CommonRadioGroup
          control={form.control}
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
