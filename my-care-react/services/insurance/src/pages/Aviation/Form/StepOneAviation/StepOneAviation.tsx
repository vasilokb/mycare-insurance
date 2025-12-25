import { Box, Button, Typography } from '@mui/material';
import { CounterAviation } from 'pages/Aviation/utils/CounterAviation/CounterAviation';
import { GroupCheckbox } from 'pages/Aviation/utils/GroupCheckbox/GroupCheckbox';
import { useFormContext } from 'react-hook-form';
import { DatePickerAviationInsurance } from 'shared/ui/FormAviationInsurance/DatePickerAviationInsurance';
import {
  CommonCheckboxField,
  CommonRadioGroup,
  CommonSelectField,
  DatePickerFromCurrentDate,
} from 'shared/ui/FormFields/FormFields';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';
import { AircraftType } from '../../utils/AircraftType/AircraftType';
import { ContenierTitel } from '../../utils/ContenierTitel';
import { DEF_FACE, NUMBER_SUMM, PAYMENT_AVIATION } from './const_stepOne';

interface Props {
  moveForward: () => void;
}

export const StepOneAviation = ({ moveForward }: Props) => {
  const { control, watch } = useFormContext();

  const getMinDate = () => {
    const today = watch('startDate') ? new Date(watch('startDate')) : new Date();
    today.setHours(0, 0, 0, 0);
    return new Date(today.setDate(today.getDate() + 30));
  };
  const getMaxDate = () => {
    const today = new Date();
    today.setFullYear(today?.getFullYear() + 3);
    return today;
  };

  return (
    <div className="step">
      <ContenierTitel title="Выберите тип воздушного судна" />
      <AircraftType control={control} name="aircraftType" />
      <Box>
        <ContenierTitel title="Страхование гражданской ответственности перед третьими лицами" />
        <CommonCheckboxField
          name="pilotQualification"
          control={control}
          label="Квалификация пилота соответствует требованиям оферты"
          rules={{ required: true }}
        />
      </Box>
      <Box sx={{ display: 'flex', flexDirection: 'column' }}>
        <Typography color="text.secondary" mb={1} component="legend" variant="h6">
          Цели полета*:
        </Typography>
        <GroupCheckbox />
        <InputWrapper
          LeftInput={
            <CommonSelectField
              control={control}
              rules={{ required: true }}
              options={NUMBER_SUMM}
              name="sumInsured"
              label="Страховая сумма"
              defaultValue="1000000"
            />
          }
          RightInput={null}
        />
      </Box>
      <ContenierTitel title="Страхование экипажа" />
      <InputWrapper
        LeftInput={
          <CounterAviation
            control={control}
            name="crewCount"
            label="Количество членов экипажа на борту *"
          />
        }
        RightInput={
          <CommonSelectField
            control={control}
            rules={{ required: true }}
            options={NUMBER_SUMM}
            name="amountOneCrew"
            label="Страховая сумма на одного члена экипажа"
            defaultValue="1000000"
          />
        }
      />
      <ContenierTitel title="Страхование пассажиров" />
      <InputWrapper
        LeftInput={
          <CounterAviation
            control={control}
            name="passengersCount"
            label="Количество пассажиров на борту *"
          />
        }
        RightInput={
          <CommonSelectField
            control={control}
            rules={{ required: true }}
            options={NUMBER_SUMM}
            name="amountOnePass"
            label="Страховая сумма на одного пассажира"
            defaultValue="1000000"
          />
        }
      />
      <Box
        sx={{
          display: 'flex',
          flexDirection: 'column',
        }}
      >
        <ContenierTitel title="Дополнительная защита лиц на борту" />
        <CommonCheckboxField
          name="medicine"
          control={control}
          label={DEF_FACE.item1}
          rules={{ required: false }}
        />
        <CommonCheckboxField
          name="personalItems"
          control={control}
          label={DEF_FACE.item2}
          rules={{ required: false }}
        />
      </Box>
      <Box sx={{ marginTop: '25px' }}>
        <InputWrapper
          LeftInput={
            <DatePickerFromCurrentDate
              control={control}
              label="Дата начала действия полиса"
              name="policyDate.startDate"
              rules={{ required: true }}
            />
          }
          RightInput={
            <DatePickerAviationInsurance
              control={control}
              label="Дата окончания действия полиса"
              name="policyDate.endDate"
              minDate={getMinDate()}
              maxDate={getMaxDate()}
              rules={{ required: true }}
            />
          }
        />
      </Box>

      <Box component="fieldset">
        <ContenierTitel title="Периодичность оплаты" />

        <CommonRadioGroup
          control={control}
          name="paymentFrequency"
          options={PAYMENT_AVIATION}
          defaultValue="1"
          rules={{ required: true }}
        />
      </Box>
      <Box mt={3} textAlign="right">
        <Button
          type="button"
          variant="outlined"
          onClick={() => {
            moveForward();
          }}
        >
          Продолжить
        </Button>
      </Box>
    </div>
  );
};
