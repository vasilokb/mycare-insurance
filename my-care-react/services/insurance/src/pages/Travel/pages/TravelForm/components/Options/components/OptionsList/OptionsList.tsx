import { CommonSwitchField } from 'shared/ui/FormFields/FormFields';
import { Legend } from '../Legend';
import { useFormContext } from 'react-hook-form';
import s from './OptionsList.module.css';

export const OptionsList = () => {
  const { control } = useFormContext();
  return (
    <fieldset className={s.options}>
      <Legend>Выберите нужные услуги страхования</Legend>
      <CommonSwitchField control={control} name="medicalExpenses" label="Медицинские расходы" />
      <CommonSwitchField
        control={control}
        name="medicalTransportation"
        label="Медицинская транспортировка"
      />
      <CommonSwitchField control={control} name="repatriation" label="Репатриация" />
      <CommonSwitchField
        control={control}
        name="transportationExpenses" //
        label="Транспортные расходы"
      />
      <CommonSwitchField
        control={control}
        name="urgentMessages"
        label="Отправка срочных сообщений"
      />
      <CommonSwitchField
        control={control}
        name="documentLoss"
        label="Потеря и похищение документов"
      />
      <CommonSwitchField
        control={control}
        name="emergencyDentalCare"
        label="Экстренная стоматология"
      />
      <CommonSwitchField control={control} name="legalAssistance" label="Юридическая помощь" />
      <CommonSwitchField
        control={control}
        name="thirdPartyLiability"
        label="Ответственность перед третьими лицами"
      />
      <CommonSwitchField control={control} name="luggageInsurance" label="Страхование багажа" />
      <CommonSwitchField control={control} name="observation" label="Обсервация" />
    </fieldset>
  );
};
