import { Box, Button, Typography } from '@mui/material';
import { useFormContext } from 'react-hook-form';
import { FC, memo, useContext, useEffect } from 'react';

import { DatePickerOnlyYear, InputWrapper } from 'shared/ui';
import { FORM_FIELD_LABELS, TYPE_RISK } from 'shared/ui/FormFields/const';
import { ModalContext } from 'shared/providers/ModalProvider';
import { NotAuthorized } from 'shared/ui/ModalContent/NotAuthorized/NotAuthorized';
import { useSaveFormValuesToSessionStorage } from 'shared/hooks/useSaveFormValuesToSessionStorage';

import { SESSION_STORAGE_DATA_KEY } from 'entities/financialRisks/const';
import { PAYMENT_FREQUENCIES, CITIES } from 'entities/ciw/lib/const';

import styles from 'entities/financialRisks/components/Step1/Step1.module.scss';
import {
  CommonRadioGroup,
  CommonSelectField,
  Checkbox,
  Input,
} from '@packages/shared/src/components';

interface Props {
  moveForward: () => void;
}

const StepOneBuildings: FC<Props> = ({ moveForward }) => {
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
    <section id='personal' className={styles.block}>
      <fieldset>
        <Typography color='text.secondary' fontWeight='bold' mb={3} component='legend' variant='h6'>
          Выберите параметры страховки
        </Typography>
        <InputWrapper
          LeftInput={
            <CommonSelectField
              control={control}
              name='insuranceCity'
              rules={{ required: true }}
              options={CITIES}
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
              rules={{ required: true }}
              label={FORM_FIELD_LABELS.yearOfConstruction}
            />
          }
        />
        <InputWrapper
          LeftInput={
            <Input
              control={control}
              name='buildingsSquare'
              rules={{ required: true }}
              onlyNumber={true}
            />
          }
        />
      </fieldset>
      <fieldset>
        <Typography color='text.secondary' mb={3} component='legend' variant='subtitle1'>
          Страховые риски:
        </Typography>
        <InputWrapper
          LeftInput={
            <Box>
              <Checkbox control={control} name='typeRisk.water' label={TYPE_RISK.water} />
              <Checkbox control={control} name='typeRisk.fire' label={TYPE_RISK.fire} />
            </Box>
          }
        />
      </fieldset>
      <fieldset>
        <Typography color='text.secondary' mb={3} component='legend' variant='subtitle1'>
          Периодичность оплаты
        </Typography>
        <CommonRadioGroup control={control} name='paymentFrequency' options={PAYMENT_FREQUENCIES} />
      </fieldset>
      <Box mt={3} textAlign='right'>
        <Button className={styles.sendButton} variant='contained' onClick={handleForward}>
          Оформить заявку
        </Button>
      </Box>
    </section>
  );
};

export default memo(StepOneBuildings);
