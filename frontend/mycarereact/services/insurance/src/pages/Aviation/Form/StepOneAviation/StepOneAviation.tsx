import { Box, Button, Typography } from '@mui/material';
import { CounterAviation } from 'pages/Aviation/utils/CounterAviation/CounterAviation';
import { GroupCheckbox } from 'pages/Aviation/utils/GroupCheckbox/GroupCheckbox';
import { useFormContext } from 'react-hook-form';
import { DatePickerAviationInsurance } from 'shared/ui/FormAviationInsurance/DatePickerAviationInsurance';
import { DatePickerFromCurrentDate } from 'shared/ui/FormFields/FormFields';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';
import { AircraftType } from '../../utils/AircraftType/AircraftType';
import { ContenierTitel } from '../../utils/ContenierTitel';
import { DEF_FACE, NUMBER_SUMM, PAYMENT_AVIATION } from './const_stepOne';
import { Checkbox, CommonRadioGroup, CommonSelectField } from '@packages/shared/src/components';
import { FORM_FIELD_LABELS } from 'shared/ui/FormFields/const';

interface Props {
  moveForward: () => void;
}

export const StepOneAviation = ({ moveForward }: Props) => {
  const { control, watch } = useFormContext();
  const [policyDate] = watch(['policyDate']);

  const getMinDate = () => {
    const minDate = policyDate?.startDate;
    return new Date(minDate?.getFullYear(), minDate?.getMonth(), minDate?.getDate() + 30);
  };

  const getMaxDateLeftInput = () => {
    const today = new Date();
    today.setFullYear(today?.getFullYear() + 3);
    return today;
  };

  const getMaxDateRightInput = () => {
    const maxDate = policyDate?.startDate;
    return new Date(maxDate?.getFullYear() + 3, maxDate?.getMonth(), maxDate?.getDate());
  };

  return (
    <div className='step'>
      <ContenierTitel title='Выберите тип воздушного судна' />
      <AircraftType control={control} name='aircraftType' />
      <Box>
        <ContenierTitel title='Страхование гражданской ответственности перед третьими лицами' />
        <Checkbox
          name='pilotQualification'
          control={control}
          label={FORM_FIELD_LABELS.pilotQualification}
          rules={{ required: true }}
        />
      </Box>
      <Box sx={{ display: 'flex', flexDirection: 'column' }}>
        <Typography color='text.secondary' mb={1} component='legend' variant='h6'>
          Цели полета*:
        </Typography>
        <GroupCheckbox />
        <InputWrapper
          LeftInput={
            <CommonSelectField
              control={control}
              rules={{ required: true }}
              options={NUMBER_SUMM}
              name='sumInsured'
              label={FORM_FIELD_LABELS.sumInsured}
              defaultValue='1000000'
            />
          }
          RightInput={null}
        />
      </Box>
      <ContenierTitel title='Страхование экипажа' />
      <InputWrapper
        LeftInput={
          <CounterAviation control={control} name='crewCount' label={FORM_FIELD_LABELS.crewCount} />
        }
        RightInput={
          <CommonSelectField
            control={control}
            rules={{ required: true }}
            options={NUMBER_SUMM}
            name='amountOneCrew'
            label={FORM_FIELD_LABELS.amountOneCrew}
            defaultValue='1000000'
          />
        }
      />
      <ContenierTitel title='Страхование пассажиров' />
      <InputWrapper
        LeftInput={
          <CounterAviation
            control={control}
            name='passengersCount'
            label={FORM_FIELD_LABELS.passengersCount}
          />
        }
        RightInput={
          <CommonSelectField
            control={control}
            rules={{ required: true }}
            options={NUMBER_SUMM}
            name='amountOnePass'
            label={FORM_FIELD_LABELS.amountOnePass}
            defaultValue='1000000'
          />
        }
      />
      <Box
        sx={{
          display: 'flex',
          flexDirection: 'column',
        }}
      >
        <ContenierTitel title='Дополнительная защита лиц на борту' />
        <Checkbox
          name='medicine'
          control={control}
          label={DEF_FACE.item1}
          rules={{ required: false }}
        />
        <Checkbox
          name='personalItems'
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
              label='Дата начала действия полиса'
              name='policyDate.startDate'
              minDate={new Date()}
              maxDate={getMaxDateLeftInput()}
              rules={{ required: true }}
            />
          }
          RightInput={
            <DatePickerAviationInsurance
              control={control}
              label='Дата окончания действия полиса'
              name='policyDate.endDate'
              minDate={getMinDate()}
              maxDate={getMaxDateRightInput()}
              rules={{ required: true }}
            />
          }
        />
      </Box>

      <Box component='fieldset'>
        <ContenierTitel title='Периодичность оплаты' />

        <CommonRadioGroup
          control={control}
          name='paymentFrequency'
          options={PAYMENT_AVIATION}
          rules={{ required: true }}
        />
      </Box>
      <Box mt={3} textAlign='right'>
        <Button
          type='button'
          variant='outlined'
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
