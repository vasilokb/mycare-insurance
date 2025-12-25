import { Box, Button, Typography } from '@mui/material';
import { FC, memo, useContext } from 'react';
import { useFormContext } from 'react-hook-form';

import { useSaveFormValuesToSessionStorage } from 'shared/hooks/useSaveFormValuesToSessionStorage';
import { ModalContext } from 'shared/providers/ModalProvider';
import { InputWrapper } from 'shared/ui';
import { Input, CommonRadioGroup, CommonSelectField } from '@packages/shared/src/components';
import { NotAuthorized } from 'shared/ui/ModalContent/NotAuthorized/NotAuthorized';

import { CITIES, PAYMENT_FREQUENCIES, TYPE_RISK, TYPES_WORK } from 'entities/ciw/lib/const';
import { SESSION_STORAGE_DATA_KEY } from 'entities/financialRisks/const';

import styles from 'entities/financialRisks/components/Step1/Step1.module.scss';

interface Props {
  moveForward: () => void;
}

const StepOneConstructionInstallation: FC<Props> = ({ moveForward }) => {
  const { trigger, getValues, control } = useFormContext();
  const { handleOpen, handleClose, setContent } = useContext(ModalContext);
  const isAuthorized = true;

  const handleForward = async () => {
    const isValidated = await trigger([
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
            <Input
              control={control}
              name='insuranceSquare'
              rules={{ required: true }}
              onlyNumber={true}
            />
          }
        />
        <CommonSelectField
          control={control}
          name='insuranceType'
          rules={{ required: true }}
          options={TYPES_WORK}
        />
      </fieldset>
      <fieldset style={{ marginTop: '20px' }}>
        <Typography color='text.secondary' mb={3} component='legend' variant='subtitle1'>
          Тип риска
        </Typography>
        <CommonRadioGroup
          control={control}
          name='typeRisk'
          options={TYPE_RISK}
          defaultValue={TYPE_RISK.find((el) => el.value === 'COMPREHENSIVE').value}
        />
        <InputWrapper
          LeftInput={
            <Input
              control={control}
              name='insuranceSum'
              rules={{ required: true }}
              onlyNumber={true}
            />
          }
        />
      </fieldset>
      <fieldset>
        <Typography color='text.secondary' mb={3} component='legend' variant='subtitle1'>
          Периодичность оплаты
        </Typography>
        <CommonRadioGroup
          control={control}
          name='paymentFrequency'
          options={PAYMENT_FREQUENCIES}
          defaultValue={PAYMENT_FREQUENCIES.find((el) => el.value === '12').backendValue}
        />
      </fieldset>
      <Box mt={3} textAlign='right'>
        <Button className={styles.sendButton} variant='contained' onClick={handleForward}>
          Оформить заявку
        </Button>
      </Box>
    </section>
  );
};

export default memo(StepOneConstructionInstallation);
