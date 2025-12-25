import { Box, Button, Typography } from '@mui/material';
import {
  Checkbox,
  CommonRadioGroup,
  CommonSelectField,
  Input,
} from '@packages/shared/src/components';
import { useSetDefaultValues } from 'pages/DMS/ApplicationFilling/components/FormBlock/components/Step1/hooks/useSetDefaultValues';
import styles from 'pages/DMS/ApplicationFilling/components/FormBlock/components/Step1/Step1.module.scss';
import { CITIES } from 'pages/DMS/const';
import { PRICE_FINISHING, PRICE_FLAT, RISK_FLAT_ARRAY, USE_OBJECT } from 'pages/Flat/Form/const';
import { useFormContext } from 'react-hook-form';
import { PAYMENT_FREQUENCIES } from 'shared/consts';
import { DatePickerOnlyYear } from 'shared/ui/FormFields/FormFields';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';

interface Props {
  moveForward: () => void;
}

export const StepOneFlat = ({ moveForward }: Props) => {
  const { control, setValue, getValues } = useFormContext();

  useSetDefaultValues({ setValue, getValues });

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
              name='cityFlat'
              rules={{ required: true }}
              options={CITIES}
              label='Город'
            />
          }
          RightInput={
            <Input
              control={control}
              name='squareFlat'
              rules={{ required: true }}
              label='Площадь квартиры (м2)'
            />
          }
        />
        <InputWrapper
          LeftInput={
            <CommonSelectField
              control={control}
              name='priceFlat'
              rules={{ required: true }}
              options={PRICE_FLAT}
              label='Стоимость имущества'
            />
          }
          RightInput={
            <DatePickerOnlyYear
              control={control}
              name='flatBirth'
              rules={{ required: true }}
              minDate={new Date(1930, 0, 1)}
              label='Год постройки дома'
            />
          }
        />
        <InputWrapper
          LeftInput={
            <CommonSelectField
              control={control}
              name='priceFinishing'
              rules={{ required: true }}
              options={PRICE_FINISHING}
              label='Стоимость отделки'
            />
          }
          RightInput={
            <CommonSelectField
              control={control}
              name='riskFlat'
              rules={{ required: true }}
              options={RISK_FLAT_ARRAY}
              label='Покрываемые риски'
            />
          }
        />
        <InputWrapper
          LeftInput={
            <CommonSelectField
              control={control}
              name='usageFlat'
              rules={{ required: true }}
              options={USE_OBJECT}
              label='Использование объекта'
            />
          }
        />
      </fieldset>
      <Checkbox
        control={control}
        label='Ответственность перед третьими лицами(соседи)'
        name='thirdLiability'
        rules={{ required: false }}
      />
      <fieldset>
        <Typography color='text.secondary' fontWeight='bold' mb={3} component='legend' variant='h6'>
          Периодичность оплаты
        </Typography>
        <CommonRadioGroup control={control} name='paymentFrequency' options={PAYMENT_FREQUENCIES} />
      </fieldset>
      <Box mt={3} textAlign='right'>
        <Button className={styles.sendButton} variant='contained' onClick={moveForward}>
          Оформить заявку
        </Button>
      </Box>
    </section>
  );
};
