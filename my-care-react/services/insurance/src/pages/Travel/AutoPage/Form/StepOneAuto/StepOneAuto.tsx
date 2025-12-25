import { Box, Button, Typography } from '@mui/material';
import { useSetDefaultValues } from 'pages/DMS/ApplicationFilling/components/FormBlock/components/Step1/hooks/useSetDefaultValues';
import styles from 'pages/DMS/ApplicationFilling/components/FormBlock/components/Step1/Step1.module.scss';
import {
  AUTO_TYPES,
  CAR_TYPE_INSURANCE,
  CITIES_CAR_INSURANCE,
  TYPE_INSURANCE,
} from 'pages/DMS/const';
import { useFormContext } from 'react-hook-form';
import { PAYMENT_FREQUENCIES } from 'shared/consts';
import {
  CommonNumberField,
  CommonRadioGroup,
  CommonSelectField,
  CommonSwitchField,
  CommonTextField,
  DatePickerForReturnedDateCarInsurance,
  DatePickerFromCurrentDate,
  DatePickerOnlyYear,
} from 'shared/ui/FormFields/FormFields';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';
import { RadioGroupCarInsurance } from './components/RadioGroupCarInsurance';

interface Props {
  moveForward: () => void;
}

export const StepOneAuto = ({ moveForward }: Props) => {
  const { control, setValue, getValues, watch } = useFormContext();

  useSetDefaultValues({ setValue, getValues });

  return (
    <section id="personal" className={styles.block}>
      <fieldset>
        <Typography color="text.secondary" fontWeight="bold" mb={3} component="legend" variant="h6">
          Выберите параметры страховки
        </Typography>
        <InputWrapper
          LeftInput={
            <CommonTextField control={control} name="carMake" rules={{ required: true }} />
          }
          RightInput={
            <CommonTextField control={control} name="carModel" rules={{ required: true }} />
          }
        />
        <InputWrapper
          LeftInput={
            <CommonTextField control={control} name="carNumber" rules={{ required: true }} />
          }
          RightInput={
            <DatePickerOnlyYear
              control={control}
              name="carBirth"
              rules={{ required: true }}
              minDate={new Date(1000, 0, 1)}
            />
          }
        />
        <InputWrapper
          LeftInput={
            <CommonSelectField
              control={control}
              name="carCountryRegistration"
              rules={{ required: true }}
              options={CITIES_CAR_INSURANCE}
              label="Место регистрации автомобиля"
            />
          }
          RightInput={
            <CommonTextField control={control} name="VIN" rules={{ required: true }} label="VIN" />
          }
        />
      </fieldset>
      <fieldset>
        <InputWrapper
          LeftInput={
            <DatePickerFromCurrentDate name="dateDeparture" label="Дата начала действия полиса" />
          }
          RightInput={
            <DatePickerForReturnedDateCarInsurance
              label="Дата окончания действия полиса"
              name="dateReturn"
              minDate={(() => {
                const today = watch('dateDeparture')
                  ? new Date(watch('dateDeparture'))
                  : new Date();
                today.setHours(0, 0, 0, 0);
                return new Date(today.setDate(today.getDate() + 1));
              })()}
            />
          }
        />
        <InputWrapper
          LeftInput={
            <CommonSwitchField control={control} name="registeredCar" label="Поставлен на учет" />
          }
        />
        <InputWrapper
          LeftInput={
            <CommonSelectField
              control={control}
              name="typeCar"
              label="Тип автомобиля"
              rules={{ required: true }}
              options={CAR_TYPE_INSURANCE}
            />
          }
          RightInput={
            <CommonTextField
              control={control}
              name="typeBodyCar"
              label="Тип кузова автомобиля"
              rules={{ required: true }}
            />
          }
        />
        <InputWrapper
          LeftInput={
            <CommonNumberField
              control={control}
              name="horsePower"
              label="Мощность в л/с"
              rules={{ required: true }}
            />
          }
        />
      </fieldset>
      <fieldset>
        <Typography color="text.secondary" fontWeight="bold" mb={3} component="legend" variant="h6">
          ПТС
        </Typography>
        <InputWrapper
          LeftInput={
            <CommonTextField
              control={control}
              name="passportCar"
              label="Первая часть"
              rules={{ required: true }}
            />
          }
        />
      </fieldset>
      <fieldset>
        <Typography color="text.secondary" fontWeight="bold" mb={3} component="legend" variant="h6">
          Вид страхования
        </Typography>
        <InputWrapper
          LeftInput={
            <CommonRadioGroup
              control={control}
              name="typeInsurance"
              options={TYPE_INSURANCE}
              defaultValue={TYPE_INSURANCE.find((el) => el.label === 'КАСКО').label}
            />
          }
        />
      </fieldset>
      <fieldset>
        <Typography color="text.secondary" fontWeight="bold" mb={3} component="legend" variant="h6">
          Программа страхования
        </Typography>
        <RadioGroupCarInsurance
          control={control}
          name="autoTypes"
          options={AUTO_TYPES}
          defaultValue={AUTO_TYPES.find((el) => el.label === 'BASIC').label}
        />
      </fieldset>
      <fieldset>
        <Typography color="text.secondary" fontWeight="bold" mb={3} component="legend" variant="h6">
          Периодичность оплаты
        </Typography>
        <CommonRadioGroup control={control} name="paymentFrequency" options={PAYMENT_FREQUENCIES} />
      </fieldset>
      <Box mt={3} textAlign="right">
        <Button className={styles.sendButton} variant="contained" onClick={moveForward}>
          Оформить заявку
        </Button>
      </Box>
    </section>
  );
};
