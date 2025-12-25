import { z } from 'zod';
import { OfficesScheme } from '../validator/schemeOffices';

export type OfficesForm = z.infer<typeof OfficesScheme>;

export interface IOffices {
  id: string;
  office_name: string;
  city: {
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

export interface IPropsOffices {
  moveBackward?: () => void;
  moveForward?: () => void;
  metod?: string;
  id?: string;
}
export interface IError {
  data: string;
  error: string;
  originalStatus: string;
  status: string;
}
