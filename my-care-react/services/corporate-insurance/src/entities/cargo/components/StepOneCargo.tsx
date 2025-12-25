import { FC, memo, useContext, useState } from 'react';
import { Box, Button, Typography } from '@mui/material';
import { useFormContext } from 'react-hook-form';

import { ModalContext } from 'shared/providers/ModalProvider';
import { CommonNumberField, CommonRadioGroup, CommonSelectField, InputWrapper } from 'shared/ui';
import { FORM_FIELD_LABELS } from 'shared/ui/FormFields/const';
import { NotAuthorized } from 'shared/ui/ModalContent/NotAuthorized/NotAuthorized';

import { useSetDefaultValues } from 'entities/financialRisks/hooks/useSetDefaultValues';
import {
  CARGO_TYPES,
  PAYMENT_FREQUENCIES,
  REGION_DELIVERY,
  TRANSPORT_TYPE,
  TYPE_PERIOD,
} from 'entities/cargo/lib/const';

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
    <section id="personal" className={styles.block}>
      <fieldset>
        <Typography color="text.secondary" fontWeight="bold" mb={3} component="legend" variant="h6">
          Периодичность грузоперевозок
        </Typography>
        <CommonRadioGroup
          control={control}
          name="typePeriod"
          options={TYPE_PERIOD}
          defaultValue={TYPE_PERIOD.find((el) => el.value === 'Разовая').value}
        />
        <Typography color="text.secondary" fontWeight="bold" mb={3} component="legend" variant="h6">
          Параметры страховки
        </Typography>
        <InputWrapper
          LeftInput={
            <CommonNumberField
              control={control}
              name="cargoCost"
              rules={{ required: true }}
              label={FORM_FIELD_LABELS.cargoCost}
            />
          }
          RightInput={
            <CommonSelectField
              control={control}
              name="cargoType"
              rules={{ required: true }}
              options={CARGO_TYPES}
              label={FORM_FIELD_LABELS.cargoType}
            />
          }
        />
        <InputWrapper
          LeftInput={
            <CommonSelectField
              control={control}
              name="regionDelivery"
              rules={{ required: true }}
              options={REGION_DELIVERY}
              label={FORM_FIELD_LABELS.regionDelivery}
            />
          }
          RightInput={
            <CommonSelectField
              control={control}
              name="transportType"
              rules={{ required: true }}
              options={TRANSPORT_TYPE}
              label={FORM_FIELD_LABELS.transportType}
            />
          }
        />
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

export default memo(StepOneCargo);
