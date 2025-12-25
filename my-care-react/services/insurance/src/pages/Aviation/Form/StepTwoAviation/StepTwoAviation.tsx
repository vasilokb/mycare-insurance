import { Box, Button, Typography } from '@mui/material';
import { useSetDefaultValues } from 'pages/DMS/ApplicationFilling/components/FormBlock/components/Step1/hooks/useSetDefaultValues';
import { MouseEventHandler } from 'react';
import { useFormContext } from 'react-hook-form';
import { CommonDatePicker, CommonTextField } from 'shared/ui/FormFields/FormFields';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';
interface Props {
  moveBackward: () => void;
  moveForward: () => void;
}
export const StepTwoAviation = ({ moveBackward, moveForward }: Props) => {
  const { control, setValue, getValues, watch } = useFormContext();
  const handleBackward: MouseEventHandler<HTMLButtonElement> = () => {
    moveBackward();
  };
  const userBith = watch('userBith');
  useSetDefaultValues({ setValue, getValues });

  return (
    <div className="step">
      <Box sx={{ display: 'flex', justifyContent: 'space-between', flexDirection: 'column' }}>
        <Typography color="text.secondary" fontWeight="bold" mb={3} component="legend" variant="h6">
          Данные страхователя
        </Typography>
        <InputWrapper
          LeftInput={
            <CommonTextField
              control={control}
              name="name"
              label="Имя"
              rules={{ required: false }}
              defaultValue="Иван"
              disabled={true}
            />
          }
          RightInput={
            <CommonTextField
              control={control}
              name="surname"
              label="Фамилия"
              rules={{ required: false }}
              defaultValue="Иванов"
              disabled={true}
            />
          }
        />
        <InputWrapper
          LeftInput={
            <CommonTextField
              control={control}
              name="lastname"
              label="Отчество"
              rules={{ required: false }}
              defaultValue="Иванович"
              disabled={true}
            />
          }
          RightInput={
            <CommonDatePicker
              control={control}
              name="userBith"
              rules={{ required: false }}
              maxDate={new Date()}
              label="Дата рождения"
              defaultValue="12-02-2002"
              disabled={true}
            />
          }
        />

        <Typography color="text.secondary" fontWeight="bold" mb={3} component="legend" variant="h6">
          Паспортные данные
        </Typography>
        <InputWrapper
          LeftInput={
            <CommonTextField
              control={control}
              name="seriesPass"
              label="Серия"
              rules={{ required: false }}
              defaultValue="1202"
              disabled={true}
            />
          }
          RightInput={
            <CommonTextField
              control={control}
              name="numberPass"
              label="Номер"
              rules={{ required: false }}
              defaultValue="120220"
              disabled={true}
            />
          }
        />
        <InputWrapper
          LeftInput={
            <CommonDatePicker
              control={control}
              name="datePass"
              rules={{ required: false }}
              minDate={new Date(userBith)}
              label="Дата выдачи"
              defaultValue="12-16-2020"
              disabled={true}
            />
          }
          RightInput={
            <CommonTextField
              control={control}
              name="paswOut"
              label="Кем выдан"
              rules={{ required: false }}
              defaultValue="ОУФМС России"
              disabled={true}
            />
          }
        />
        <Typography color="text.secondary" fontWeight="bold" mb={3} component="legend" variant="h6">
          Контактные данные
        </Typography>
        <InputWrapper
          LeftInput={
            <CommonTextField
              control={control}
              name="email"
              label="Email"
              rules={{ required: false }}
              defaultValue="ivan@mail.ru"
              disabled={true}
            />
          }
          RightInput={
            <CommonTextField
              control={control}
              name="phone"
              label="Телефон"
              rules={{ required: false }}
              defaultValue="+7 (999) 999 99 99"
              disabled={true}
            />
          }
        />
        <Typography color="text.secondary" fontWeight="bold" mb={3} component="legend" variant="h6">
          Адрес регистрации
        </Typography>
        <InputWrapper
          LeftInput={
            <CommonTextField
              control={control}
              name="country"
              label="Страна"
              rules={{ required: false }}
              defaultValue="Россия"
              disabled={true}
            />
          }
          RightInput={
            <CommonTextField
              control={control}
              name="region"
              label="Регион"
              rules={{ required: false }}
              defaultValue="Московская обл."
              disabled={true}
            />
          }
        />
        <InputWrapper
          LeftInput={
            <CommonTextField
              control={control}
              name="city"
              label="Город"
              rules={{ required: false }}
              defaultValue="Москва"
              disabled={true}
            />
          }
          RightInput={
            <CommonTextField
              control={control}
              name="street"
              label="Улица"
              rules={{ required: false }}
              defaultValue="Кирова"
              disabled={true}
            />
          }
        />
        <InputWrapper
          LeftInput={
            <CommonTextField
              control={control}
              name="numberHouse"
              label="Номер дома"
              rules={{ required: false }}
              defaultValue="24"
              disabled={true}
            />
          }
          RightInput={
            <CommonTextField
              control={control}
              name="numberFrame"
              label="Номер корпуса"
              rules={{ required: false }}
              defaultValue="2"
              disabled={true}
            />
          }
        />
        <InputWrapper
          LeftInput={
            <CommonTextField
              control={control}
              name="numberApartment"
              label="Номер квартиры"
              rules={{ required: false }}
              defaultValue="24"
              disabled={true}
            />
          }
          RightInput={null}
        />
        <Box display="flex" justifyContent="space-between">
          <Button type="button" variant="outlined" onClick={handleBackward}>
            Назад
          </Button>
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
      </Box>
    </div>
  );
};
