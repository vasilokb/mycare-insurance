import { Box, Button, Typography } from '@mui/material';
import { FC, memo, useContext, useState } from 'react';
import { useFormContext } from 'react-hook-form';

import { ModalContext } from 'shared/providers/ModalProvider';
import { InputWrapper } from 'shared/ui';
import { NotAuthorized } from 'shared/ui/ModalContent/NotAuthorized/NotAuthorized';
import { CommonRadioGroup, Input, CommonSelectField } from '@packages/shared/src/components';

import {
  CARGO_TYPES,
  PAYMENT_FREQUENCIES,
  REGION_DELIVERY,
  TRANSPORT_TYPE,
  TYPE_PERIOD,
} from 'entities/cargo/lib/const';
import { useSetDefaultValues } from 'entities/financialRisks/hooks/useSetDefaultValues';

import styles from 'entities/financialRisks/components/Step1/Step1.module.scss';

interface Props {
  moveForward: () => void;
}

const StepOneCargo: FC<Props> = ({ moveForward }) => {
  const { control, trigger, setValue, getValues } = useFormContext();

  const { handleOpen, handleClose, setContent } = useContext(ModalContext);

  const [isAuthorized] = useState<boolean>(true);

  useSetDefaultValues({ setValue, getValues });

  const handleForward = async () => {
    const isValidated = await trigger([
      'cargoCost',
      'cargoType',
      'regionDelivery',
      'transportType',
    ]);
    if (!isAuthorized) {
      setContent(NotAuthorized(handleClose));
      handleOpen();
    }
    if (isValidated) {
      moveForward();
    }
  };

  return (
    <section id='personal' className={styles.block}>
      <fieldset>
        <Typography color='text.secondary' fontWeight='bold' mb={3} component='legend' variant='h6'>
          Периодичность грузоперевозок
        </Typography>
        <CommonRadioGroup
          control={control}
          name='typePeriod'
          options={TYPE_PERIOD}
          defaultValue={TYPE_PERIOD.find((el) => el.value === 'ONE_TIME').value}
        />
        <Typography color='text.secondary' fontWeight='bold' mb={3} component='legend' variant='h6'>
          Параметры страховки
        </Typography>
        <InputWrapper
          LeftInput={
            <Input
              control={control}
              name='cargoCost'
              rules={{ required: true }}
              onlyNumber={true}
            />
          }
          RightInput={
            <CommonSelectField
              control={control}
              name='cargoType'
              rules={{ required: true }}
              options={CARGO_TYPES}
            />
          }
        />
        <InputWrapper
          LeftInput={
            <CommonSelectField
              control={control}
              name='regionDelivery'
              rules={{ required: true }}
              options={REGION_DELIVERY}
            />
          }
          RightInput={
            <CommonSelectField
              control={control}
              name='transportType'
              rules={{ required: true }}
              options={TRANSPORT_TYPE}
            />
          }
        />
      </fieldset>
      <fieldset>
        <Typography color='text.secondary' fontWeight='bold' mb={3} component='legend' variant='h6'>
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

export default memo(StepOneCargo);
