import { useFormContext } from 'react-hook-form';
import { Legend } from '../Legend';
import { CommonSwitchField } from 'shared/ui/FormFields/FormFields';
import s from './AdditionalOptions.module.css';

export const AdditionalOptionsList = () => {
  const { control } = useFormContext();

  return (
    <fieldset className={s.options}>
      <Legend>Дополнительные услуги</Legend>
      <CommonSwitchField control={control} name="cancelVisit" label="Отмена поездки" />
      <CommonSwitchField control={control} name="accident" label="Несчастный случай" />
      <CommonSwitchField
        control={control}
        name="personalBelongings"
        label="Страхование личных вещей"
      />
      <CommonSwitchField
        control={control}
        name="apartment"
        label="Страхование квартиры на время путешествия"
      />
      <CommonSwitchField
        control={control}
        name="pregnancyComplication"
        label="На случай осложнения беременности"
      />
    </fieldset>
  );
};
