export interface City {
  country: string;
  region: string;
  district: string;
  name: string;
}
export interface OfficeData {
  office_name: string;
  city: City;
  street: string;
  house_number: string;
  build_number: string;
  floor: string;
  apartment_number: string;
  phone_number: string;
  email: string;
  geo_lat: string;
  geo_lon: string;
  start_time: string;
  end_time: string;
  work_days: string;
}
