import { zodResolver } from '@hookform/resolvers/zod';
import { FormProvider, useForm } from 'react-hook-form';
import { OfficesScheme } from '../validator/schemeOffices';
import { Box } from '@mui/material';
import { BlockFormOffices } from '../components/BlockFormOffices';
import { StepOneOffices } from './StepOneOffices/StepOneOffices';
import { StepTwoOffices } from './StepTwoOffices/StepTwoOffices';
import { StepThreeOffices } from './StepThreeOffices/StepThreeOffices';
import { IOffices } from '../types/TypesOffices';
interface IProp {
  office: IOffices;
  metod: string;
}
export const FormOffices = (props: IProp) => {
  const methods = useForm({
    defaultValues: {
      officeName: props.office.office_name,
      phoneNumber: props.office.phone_number,
      email: props.office.email,
      country: props.office.city.country,
      region: props.office.city.region,
      cityName: props.office.city.name,
      district: props.office.city.district,
      street: props.office.street,
      houseNumber: props.office.house_number,
      buildNumber: props.office.build_number,
      floor: props.office.floor,
      apartmentNumber: props.office.apartment_number,
      geoLat: props.office.geo_lat,
      geoLon: props.office.geo_lon,
      photoUrl: 'https://example.com/photo.jpg',
      startTimeWeekday: props.office.start_time,
      endTimeWeekday: props.office.end_time,
      lunchStartWeekday: '12:00',
      lunchEndWeekday: '13:00',
      workDays: props.office.work_days,
      city_id: props.office.city.id,
    },
    resolver: zodResolver(OfficesScheme),
    mode: 'all',
  });
  return (
    <FormProvider {...methods}>
      <Box component="form">
        <BlockFormOffices
          StepOne={StepOneOffices}
          StepTwo={StepTwoOffices}
          StepThree={StepThreeOffices}
          fields={['officeName', 'phoneNumber', 'email']}
          metod={props.metod}
          id={props.office.id}
        />
      </Box>
    </FormProvider>
  );
};
