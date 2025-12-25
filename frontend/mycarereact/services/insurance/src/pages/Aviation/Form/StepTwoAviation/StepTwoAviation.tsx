import { Box, Button, Typography } from '@mui/material';
import { useSetDefaultValues } from 'pages/DMS/ApplicationFilling/components/FormBlock/components/Step1/hooks/useSetDefaultValues';
import { MouseEventHandler } from 'react';
import { useFormContext } from 'react-hook-form';
import { CommonDatePicker } from 'shared/ui/FormFields/FormFields';
import { Input, PhoneNumberField } from '@packages/shared/src/components';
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
    <div className='step'>
      <Box sx={{ display: 'flex', justifyContent: 'space-between', flexDirection: 'column' }}>
        <Typography color='text.secondary' fontWeight='bold' mb={3} component='legend' variant='h6'>
          Данные страхователя
        </Typography>
        <InputWrapper
          LeftInput={
            <Input
              control={control}
              name='name'
              rules={{ required: false }}
              defaultValue='Иван'
              disabled={true}
            />
          }
          RightInput={
            <Input
              control={control}
              name='surname'
              rules={{ required: false }}
              defaultValue='Иванов'
              disabled={true}
            />
          }
        />
        <InputWrapper
          LeftInput={
            <Input
              control={control}
              name='lastname'
              rules={{ required: false }}
              defaultValue='Иванович'
              disabled={true}
            />
          }
          RightInput={
            <CommonDatePicker
              control={control}
              name='userBith'
              rules={{ required: false }}
              maxDate={new Date()}
              label='Дата рождения'
              defaultValue='12-02-2002'
              disabled={true}
            />
          }
        />

        <Typography color='text.secondary' fontWeight='bold' mb={3} component='legend' variant='h6'>
          Паспортные данные
        </Typography>
        <InputWrapper
          LeftInput={
            <Input
              control={control}
              name='seriesPass'
              rules={{ required: false }}
              defaultValue='1202'
              disabled={true}
            />
          }
          RightInput={
            <Input
              control={control}
              name='numberPass'
              rules={{ required: false }}
              defaultValue='120220'
              disabled={true}
            />
          }
        />
        <InputWrapper
          LeftInput={
            <CommonDatePicker
              control={control}
              name='datePass'
              rules={{ required: false }}
              minDate={new Date(userBith)}
              label='Дата выдачи'
              defaultValue='12-16-2020'
              disabled={true}
            />
          }
          RightInput={
            <Input
              control={control}
              name='passOut'
              rules={{ required: false }}
              defaultValue='ОУФМС России'
              disabled={true}
            />
          }
        />
        <Typography color='text.secondary' fontWeight='bold' mb={3} component='legend' variant='h6'>
          Контактные данные
        </Typography>
        <InputWrapper
          LeftInput={
            <Input
              control={control}
              name='email'
              rules={{ required: false }}
              defaultValue='ivan@mail.ru'
              disabled={true}
            />
          }
          RightInput={
            <PhoneNumberField
              control={control}
              name='phone'
              rules={{ required: false }}
              defaultValue='+7 (999) 999 99 99'
              disabled={true}
            />
          }
        />
        <Typography color='text.secondary' fontWeight='bold' mb={3} component='legend' variant='h6'>
          Адрес регистрации
        </Typography>
        <InputWrapper
          LeftInput={
            <Input
              control={control}
              name='country'
              rules={{ required: false }}
              defaultValue='Россия'
              disabled={true}
            />
          }
          RightInput={
            <Input
              control={control}
              name='region'
              rules={{ required: false }}
              defaultValue='Московская обл.'
              disabled={true}
            />
          }
        />
        <InputWrapper
          LeftInput={
            <Input
              control={control}
              name='city'
              rules={{ required: false }}
              defaultValue='Москва'
              disabled={true}
            />
          }
          RightInput={
            <Input
              control={control}
              name='street'
              rules={{ required: false }}
              defaultValue='Кирова'
              disabled={true}
            />
          }
        />
        <InputWrapper
          LeftInput={
            <Input
              control={control}
              name='numberHouse'
              rules={{ required: false }}
              defaultValue='24'
              disabled={true}
            />
          }
          RightInput={
            <Input
              control={control}
              name='numberFrame'
              rules={{ required: false }}
              defaultValue='2'
              disabled={true}
            />
          }
        />
        <InputWrapper
          LeftInput={
            <Input
              control={control}
              name='numberApartment'
              rules={{ required: false }}
              defaultValue='24'
              disabled={true}
            />
          }
          RightInput={null}
        />
        <Box display='flex' justifyContent='space-between'>
          <Button type='button' variant='outlined' onClick={handleBackward}>
            Назад
          </Button>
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
      </Box>
    </div>
  );
};
