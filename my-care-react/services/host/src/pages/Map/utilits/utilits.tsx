import { IMapOffices } from '../types/MapTypes';

// export const citys = (offices: IMapOffices[], item: string) => {
//   const cities: string[] = [];
//   const ourCountry: IMapOffices[] = offices.filter((country) => country.city.country === item);
//   ourCountry.map((office) => [...cities, office.city.name]);
//   const uniqueCities = [...new Set(cities)];
//   return uniqueCities;
// };
export const citys = (offices: IMapOffices[], item: string): string[] => {
  const cities: string[] = [];
  const ourCountry: IMapOffices[] = offices.filter((country) => country.city.country === item);

  ourCountry.forEach((office) => {
    if (!cities.includes(office.city.name)) {
      cities.push(office.city.name);
    }
  });
  return cities;
};
export const country = (offices: IMapOffices[]) => {
  const cities: string[] = [];
  offices.map((office) => cities.push(office.city.country));
  const uniqueCities = [...new Set(cities)];
  return uniqueCities;
};
