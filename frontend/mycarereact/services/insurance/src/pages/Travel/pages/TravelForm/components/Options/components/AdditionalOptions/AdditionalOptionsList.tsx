import { useFormContext } from 'react-hook-form';
import { Legend } from '../Legend';
import { CommonSwitchField } from '@packages/shared/src/components';
import { ADDITIONAL_SERVICES } from '../../../Info/const';
import s from './AdditionalOptions.module.css';

export const AdditionalOptionsList = () => {
  const { control } = useFormContext();
  return (
    <fieldset className={s.options}>
      <Legend>Дополнительные услуги</Legend>
      {ADDITIONAL_SERVICES.map(({ name, label }) => (
        <CommonSwitchField key={name} control={control} name={name} label={label} />
      ))}
    </fieldset>
  );
};
