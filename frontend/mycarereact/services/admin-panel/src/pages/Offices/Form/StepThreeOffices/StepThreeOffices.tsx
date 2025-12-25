import { Box, Button, Typography } from '@mui/material';
import { useAddOfficeMutation } from '@packages/shared/src/entities/info/api';
import { phoneUtils } from '@packages/shared/src/utils';
import { ContenierTitel } from 'pages/Offices/components/ContenierTitel';
import { ModalTravel } from 'pages/Offices/components/ModalTravel';
import { DAY_WORK } from 'pages/Offices/constan';
import { IError, IPropsOffices } from 'pages/Offices/types/TypesOffices';
import { MouseEventHandler, useState } from 'react';
import { useFormContext } from 'react-hook-form';
import { CommonSelectField, CommonTimeField } from 'shared/ui/FormFields/FormFields';
import { InputTimeWrapper } from 'shared/ui/InputTimeWrapper/InputTimeWrapper';

export const StepThreeOffices = ({ moveBackward, metod, id }: IPropsOffices) => {
  const [addOffice] = useAddOfficeMutation();
  const [error, setError] = useState<IError>();
  const { trigger, watch, control } = useFormContext();
  const result = watch();

  const validDay: string = watch('workDays');

  const modalError = ModalTravel({
    text: `error: ${error?.status} error code: ${error?.originalStatus} `,
    titel: 'Ошибка офис не создан',
  });
  const modalSuccess = ModalTravel({
    text: 'Успешно добален в базу данных',
    titel: 'Сообщение об успешном добавление офиса',
  });

  const handleBackward: MouseEventHandler<HTMLButtonElement> = () => {
    moveBackward();
  };

  const handleNext = async () => {
    const objQuery2 = {
      officeName: result.officeName,
      street: result.street,
      houseNumber: result.houseNumber,
      buildNumber: result.buildNumber,
      floor: result.floor,
      apartmentNumber: result.apartmentNumber,
      geoLat: result.geoLat,
      geoLon: result.geoLon,
      countryCode: '+7',
      phoneNumber: phoneUtils.getClearPhone(result.phoneNumber),
      email: result.email,
      startTimeWeekday: result.startTimeWeekday,
      endTimeWeekday: result.endTimeWeekday,
      workDays: result.workDays,
      photoUrl: result.photoUrl,
      cityName: result.cityName,
      country: result.country,
      region: result.region,
      district: result.district,
      lunchStartWeekday: result.lunchStartWeekday,
      lunchEndWeekday: result.lunchEndWeekday,
      startTimeWeekend: result.startTimeWeekend,
      endTimeWeekend: result.endTimeWeekend,
      lunchStartWeekend: result.lunchStartWeekend,
      lunchEndWeekend: result.lunchEndWeekend,
    };

    const validateFields = async (fields: string[]) => {
      return await trigger(fields);
    };

    const handleAddOffice = async () => {
      try {
        await addOffice({ data: objQuery2, method: metod, id }).unwrap();
        modalSuccess.handleOpen();
      } catch (err) {
        setError(err);
        modalError.handleOpen();
      }
    };

    const weekdayFields = [
      'workDays',
      'startTimeWeekday',
      'endTimeWeekday',
      'lunchStartWeekday',
      'lunchEndWeekday',
    ];

    const weekendFields = [
      ...weekdayFields,
      'startTimeWeekend',
      'endTimeWeekend',
      'lunchStartWeekend',
      'lunchEndWeekend',
    ];

    if (validDay !== 'FIVE_TWO') {
      if (await validateFields(weekendFields)) {
        await handleAddOffice();
      }
    } else if (await validateFields(weekdayFields)) {
      await handleAddOffice();
    }
  };

  return (
    <Box mt={5}>
      <ContenierTitel title='График работы' />
      <CommonSelectField
        control={control}
        rules={{ required: true }}
        name='workDays'
        options={DAY_WORK}
      />
      <Typography mt={2} sx={{ fontWeight: 600 }}>
        Время работы в буднии дни*
      </Typography>
      <InputTimeWrapper
        LeftInput={<CommonTimeField name='startTimeWeekday' />}
        RightInput={<CommonTimeField name='endTimeWeekday' />}
      />
      <Typography mt={2} sx={{ fontWeight: 600 }}>
        Время обеденного перерыва в будние дни*
      </Typography>
      <InputTimeWrapper
        LeftInput={<CommonTimeField name='lunchStartWeekday' />}
        RightInput={<CommonTimeField name='lunchEndWeekday' />}
      />

      <Typography mt={2} sx={{ fontWeight: 600 }}>
        Время работы в выходные дни
      </Typography>
      <InputTimeWrapper
        LeftInput={
          <CommonTimeField name='startTimeWeekend' disabled={validDay === 'FIVE_TWO' && true} />
        }
        RightInput={
          <CommonTimeField name='endTimeWeekend' disabled={validDay === 'FIVE_TWO' && true} />
        }
      />
      <Typography mt={2} sx={{ fontWeight: 600 }}>
        Время обеденного перерыва в выходные дни
      </Typography>
      <InputTimeWrapper
        LeftInput={
          <CommonTimeField name='lunchStartWeekend' disabled={validDay === 'FIVE_TWO' && true} />
        }
        RightInput={
          <CommonTimeField name='lunchEndWeekend' disabled={validDay === 'FIVE_TWO' && true} />
        }
      />

      <Box display='flex' justifyContent='space-between' m={3}>
        <Button type='button' variant='outlined' onClick={handleBackward}>
          Назад
        </Button>
        <Button
          disabled={!validDay}
          type='button'
          variant='outlined'
          onClick={() => {
            handleNext();
          }}
        >
          Отправить
        </Button>
      </Box>
      {modalError.open ? <>{modalError.ModalCustom()}</> : null}
      {modalSuccess.open ? <>{modalSuccess.ModalCustom()}</> : null}
    </Box>
  );
};
