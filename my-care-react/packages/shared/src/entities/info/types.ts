export interface IOffices {
  id: string;
  office_name: string;
  city_id: {
    id: string;
    country: string;
    region: string;
    district: string;
    name: string;
  };
  street: string;
  house_number: string;
  build_number: string;
  floor: string;
  apartment_number: string;
  phone_number: string;
  email: string;
  geo_lat: string;
  geo_lon: string;
  work_days: string;
  start_time: string;
  end_time: string;
}
