import { SERVICES } from 'pages/Travel/pages/TravelForm/components/Info/const';
import { CommonSwitchField } from '@packages/shared/src/components';
import { Legend } from '../Legend';
import { useFormContext } from 'react-hook-form';
import s from './OptionsList.module.css';

export const OptionsList = () => {
  const { control } = useFormContext();
  return (
    <fieldset className={s.options}>
      <Legend>Выберите нужные услуги страхования</Legend>
      {SERVICES.map(({ name, label }) => (
        <CommonSwitchField key={name} control={control} name={name} label={label} />
      ))}
    </fieldset>
  );
};
