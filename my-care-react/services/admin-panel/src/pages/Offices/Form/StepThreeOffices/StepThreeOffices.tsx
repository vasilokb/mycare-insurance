import { Box, Button, Typography } from '@mui/material';
import { ContenierTitel } from 'pages/Offices/components/ContenierTitel';
import { ModalTravel } from 'pages/Offices/components/ModalTravel';
import { DAY_WORK } from 'pages/Offices/constan';
import { MouseEventHandler, useState } from 'react';
import { useFormContext } from 'react-hook-form';
import { useAddOfficeMutation } from 'redux/service/NewsApi';
import { CommonSelectField, CommonTimeField } from 'shared/ui/FormFields/FormFields';
import { InputTimeWrapper } from 'shared/ui/InputTimeWrapper/InputTimeWrapper';
interface Props {
  moveBackward: () => void;
  metod: string;
  id: string;
}
export interface IError {
  data: string;
  error: string;
  originalStatus: string;
  status: string;
}
export const StepThreeOffices = ({ moveBackward, metod, id }: Props) => {
  const [addOffice] = useAddOfficeMutation();
  const [error, setError] = useState<IError>();
  const { trigger, watch } = useFormContext();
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
  const fields: string[] = [
    'workDays',
    'startTimeWeekday',
    'endTimeWeekday',
    'lunchStartWeekday',
    'lunchEndWeekday',
  ];
  const city = watch(['cityName', 'country', 'region', 'district']);

  const createCityObj = (array: string[]) => {
    const [name, country, region, district] = array;
    const cityObj = {
      name: name,
      country: country,
      region: region,
      district: district,
      id: id,
    };
    return cityObj;
  };

  const result = watch();
  const resultCuty = createCityObj(city);

  const validDay: string = watch('workDays');
  const handleNext = async () => {
    const objQuery = {
      city_id: result.city_id,
      office_name: result.officeName,
      city: resultCuty,
      street: result.street,
      house_number: result.houseNumber,
      build_number: result.buildNumber,
      floor: result.floor,
      apartment_number: result.apartmentNumber,
      phone_number: result.phoneNumber,
      email: result.email,
      geo_lat: result.geoLat,
      geo_lon: result.geoLon,
      work_days: result.workDays,
      start_time: result.startTimeWeekday,
      end_time: result.endTimeWeekday,
    };

    const isValidated = await trigger(fields);
    if (isValidated) {
      try {
        await addOffice({ data: objQuery, metod: metod, id: id }).unwrap();
        modalSuccess.handleOpen();
      } catch (err) {
        setError(err);
        modalError.handleOpen();
      }
    }
  };
  return (
    <Box mt={5}>
      <ContenierTitel title="График работы" />
      <CommonSelectField name="workDays" options={DAY_WORK} />
      <Typography mt={2} sx={{ fontWeight: 600 }}>
        Время работы в буднии дни*
      </Typography>
      <InputTimeWrapper
        LeftInput={<CommonTimeField name="startTimeWeekday" />}
        RightInput={<CommonTimeField name="endTimeWeekday" />}
      />
      <Typography mt={2} sx={{ fontWeight: 600 }}>
        Время обеденного перерыва в будние дни*
      </Typography>
      <InputTimeWrapper
        LeftInput={<CommonTimeField name="lunchStartWeekday" />}
        RightInput={<CommonTimeField name="lunchEndWeekday" />}
      />

      <Typography mt={2} sx={{ fontWeight: 600 }}>
        Время работы в выходные дни
      </Typography>
      <InputTimeWrapper
        LeftInput={
          <CommonTimeField name="startTimeWeekend" disabled={validDay === 'FIVE_TWO' && true} />
        }
        RightInput={
          <CommonTimeField name="endTimeWeekend" disabled={validDay === 'FIVE_TWO' && true} />
        }
      />
      <Typography mt={2} sx={{ fontWeight: 600 }}>
        Время обеденного перерыва в выходные дни
      </Typography>
      <InputTimeWrapper
        LeftInput={
          <CommonTimeField name="lunchStartWeekend" disabled={validDay === 'FIVE_TWO' && true} />
        }
        RightInput={
          <CommonTimeField name="lunchEndWeekend" disabled={validDay === 'FIVE_TWO' && true} />
        }
      />

      <Box display="flex" justifyContent="space-between" m={3}>
        <Button type="button" variant="outlined" onClick={handleBackward}>
          Назад
        </Button>
        <Button
          type="button"
          variant="outlined"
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
