interface ICity {
  country: string;
  region: string;
  district: string;
  name: string;
}
export interface IMapOffices {
  apartment_number: string;
  build_number: string;
  city: ICity;
  email: string;
  end_time: string;
  floor: string;
  geo_lat: string;
  geo_lon: string;
  house_number: string;
  office_name: string;
  phone_number: string;
  start_time: string;
  street: string;
  work_days: string;
  city_id: string;
}
// export interface IGetOffices {
//   count: number;
//   next: null;
//   previous: null;
//   results: IMapOffices[];
// }
