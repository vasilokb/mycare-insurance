import { FC, memo, useContext } from 'react';
import { useFormContext } from 'react-hook-form';
import { Box, Button, Typography } from '@mui/material';

import { ModalContext } from 'shared/providers/ModalProvider';
import { useSaveFormValuesToSessionStorage } from 'shared/hooks/useSaveFormValuesToSessionStorage';
import {
  CommonCheckboxField,
  CommonNumberField,
  CommonRadioGroup,
  CommonSelectField,
  InputWrapper,
} from 'shared/ui';
import { FORM_FIELD_LABELS } from 'shared/ui/FormFields/const';
import { NotAuthorized } from 'shared/ui/ModalContent/NotAuthorized/NotAuthorized';

import { CITIES, PAYMENT_FREQUENCIES } from 'entities/ciw/lib/const';
import { SESSION_STORAGE_DATA_KEY } from 'entities/financialRisks/const';
import { OFFICE } from 'entities/commercialProperty/lib/const';

import styles from 'entities/financialRisks/components/Step1/Step1.module.scss';

interface Props {
  moveForward: () => void;
}

const StepOneCommercial: FC<Props> = ({ moveForward }) => {
  const { trigger, watch, control, getValues } = useFormContext();
  const { handleOpen, handleClose, setContent } = useContext(ModalContext);
  const isAuthorized = true;

  const handleForward = async () => {
    const isValidated = await trigger([
      'insuranceCity',
      'typeOffice',
      'insuranceSquare',
      'typeRisk',
      'moveAbleTransport.insuranceSumMoveable',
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
            <CommonNumberField
              control={control}
              name="insuranceSquare"
              rules={{ required: true }}
              label={FORM_FIELD_LABELS.constructionSquare}
            />
          }
        />
        <InputWrapper
          LeftInput={
            <CommonSelectField
              control={control}
              name="typeOffice"
              rules={{ required: true }}
              options={OFFICE}
              label={FORM_FIELD_LABELS.typeOffice}
            />
          }
        />
      </fieldset>
      <fieldset>
        <Typography color="text.secondary" mb={2} component="legend" variant="subtitle1">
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
        <InputWrapper
          LeftInput={
            <Box>
              <CommonCheckboxField
                control={control}
                name="moveAbleTransport.moveAble"
                label="Движимое имущество"
              />
            </Box>
          }
          RightInput={
            <CommonNumberField
              control={control}
              name="moveAbleTransport.insuranceSumMoveable"
              rules={{ required: true }}
              label="Страховая сумма для движимого имущества"
              disabled={!watch('moveAbleTransport.moveAble')}
            />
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

export default memo(StepOneCommercial);
