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
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';
import { useSetDefaultValues } from 'pages/FinancialRisks/ApplicationFilling/components/FormBlock/components/Step1/hooks/useSetDefaultValues';
import {
  PAYMENT_FREQUENCIES,
  TYPE_PERIOD,
  CARGO_TYPES,
  REGION_DELIVERY,
  TRANSPORT_TYPE,
} from '../const';
import styles from '../../../../FinancialRisks/ApplicationFilling/components/FormBlock/components/Step1/Step1.module.scss';
interface Props {
  moveForward: () => void;
}

export const StepOneCargo: FC<Props> = ({ moveForward }) => {
  const { control, trigger, setValue, getValues } = useFormContext();

  const { handleOpen, handleClose, setContent } = useContext(ModalContext);

  const isAuthorized = true;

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
          Выбирете периодичность грузоперевозок
        </Typography>
        <CommonRadioGroup
          control={control}
          name="typePeriod"
          options={TYPE_PERIOD}
          defaultValue={TYPE_PERIOD.find((el) => el.value === 'Разовая').value}
        />
        <Typography color="text.secondary" fontWeight="bold" mb={3} component="legend" variant="h6">
          Выбирете параметры страховки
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
          Выбирете периодичность оплаты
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
