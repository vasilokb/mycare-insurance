import { IAddress } from '../../shared/types';

export const getAddress = (address: IAddress) => {
  return `${address.street}, дом ${address.houseNumber}, кв. ${address.houseNumber}`;
};
export const getFullAddress = (address: IAddress) => {
  return `${address.country}, ${address.region}, ${address.district}, ${address.city}, ${address.street}, дом ${address.houseNumber}, кв. ${address.houseNumber}`;
};
