import {
  CommonDatePicker,
  DatePickerForReturnTravel,
  DatePickerFromCurrentDate,
} from 'shared/ui/FormFields/FormFields';
import { useFormContext } from 'react-hook-form';
import { Button } from '@mui/material';
import { Legend } from './components/Legend';
import s from './Options.module.css';
import { OptionsList } from './components/OptionsList';
import { AdditionalOptionsList } from './components/AdditionalOptions';
import { Program } from './components/Program';
import {
  COUNTRY_TRAVEL,
  TYPE_SPORT,
  PAYMENT_FREQUENCIES_TRAVEL,
} from 'pages/Travel/pages/TravelForm/components/Info/const';
import { getNMonthAgoDate, getNYearsAgoDate } from 'shared/utils/Date/dateUtils';
import { CommonRadioGroup, CommonSelectField, Input } from '@packages/shared/src/components';
import { FORM_FIELD_LABELS } from 'shared/ui/FormFields/const';
//To Do функционал закоментен до следующей версии
//To Do в данный момент не используется

// type Props = {
//   moveForward: () => void;
// };

// export const Options = ({ moveForward }: Props) => {
export const Options = () => {
  const { control, watch } = useFormContext();

  return (
    <section id='personal' className={s.block}>
      <fieldset className={s.fieldset}>
        <Legend>Выберите параметры страховки</Legend>
        <Input
          name='individualId'
          control={control}
          defaultValue='463df2c1-2869-4e0b-9b90-84911db39cfe'
        />
        <fieldset className={s.half}>
          <CommonSelectField
            control={control}
            name='visitCountry'
            rules={{ required: true }}
            options={COUNTRY_TRAVEL.sort((a, b) => a.label.localeCompare(b.label))}
            label={FORM_FIELD_LABELS.visitCountry}
          />
          <CommonDatePicker
            minDate={getNYearsAgoDate(70)}
            maxDate={getNMonthAgoDate(1)}
            control={control}
            name='insuredBirthDate'
            label={FORM_FIELD_LABELS.insuredBirthDate}
            rules={{ required: true }}
          />
        </fieldset>
        <fieldset id='visitDates' className={s.half}>
          <DatePickerFromCurrentDate
            control={control}
            maxDate={(() => {
              const today = new Date();
              today.setHours(0, 0, 0, 0);
              today.setFullYear(today.getFullYear() + 1);
              return new Date(today);
            })()}
            minDate={(() => {
              const today = new Date();
              today.setHours(0, 0, 0, 0);
              return today;
            })()}
            name='travelDate.visitStartDate'
            label='Начало поездки'
            rules={{ required: true }}
          />
          <DatePickerForReturnTravel
            minDate={(() => {
              const today = watch('travelDate.visitStartDate')
                ? new Date(watch('travelDate.visitStartDate'))
                : new Date();
              today.setHours(0, 0, 0, 0);
              return new Date(today.setDate(today.getDate() + 1));
            })()}
            control={control}
            name='travelDate.visitEndDate'
            label='Конец поездки'
            rules={{ required: true }}
          />
        </fieldset>
        <fieldset>
          <CommonSelectField
            control={control}
            name='typesSport'
            options={TYPE_SPORT}
            label={FORM_FIELD_LABELS.typeSport}
            rules={{ required: false }}
          />
        </fieldset>
      </fieldset>
      <Program />
      <OptionsList />
      <AdditionalOptionsList />
      <CommonRadioGroup
        control={control}
        name='paymentFrequency'
        options={PAYMENT_FREQUENCIES_TRAVEL}
        defaultValue={PAYMENT_FREQUENCIES_TRAVEL.find((el) => el.value === '1 платёж').value}
      />
      <Button type='submit' variant='contained'>
        Оформить заявку
      </Button>
    </section>
  );
};
