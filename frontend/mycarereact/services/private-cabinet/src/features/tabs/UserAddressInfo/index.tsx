import { FC, useEffect, useState } from 'react';
import { motion } from 'framer-motion';
import cn from 'classnames';
import ValidatedTextField from 'shared/ui/ValidatedTextField';
import { useAuthUser } from 'entities/user';
import {
  regionSchema,
  districtSchema,
  citySchema,
  countrySchema,
  streetSchema,
  houseNumberSchema,
  buildingSchema,
  entranceSchema,
  apartmentSchema,
  postalCodeSchema,
} from 'shared/validation/addressInfoSchema';
import s from './UserAddressInfo.module.scss';

interface IProps {
  isEditMode?: boolean;
  onValidationChange?: (isValid: boolean) => void;
}

const UserAddressInfo: FC<IProps> = ({ isEditMode = false, onValidationChange }) => {
  const { authUser: user } = useAuthUser();

  const [country, setCountry] = useState<string>('');
  const [region, setRegion] = useState<string>('');
  const [district, setDistrict] = useState<string>('');
  const [city, setCity] = useState<string>('');
  const [street, setStreet] = useState<string>('');
  const [houseNumber, setHouseNumber] = useState<string>('');
  const [building, setBuilding] = useState<string>('');
  const [entrance, setEntrance] = useState<string>('');
  const [apartment, setApartment] = useState<string>('');
  const [postalCode, setPostalCode] = useState<string>('');

  const [countryError, setCountryError] = useState<string>('');
  const [regionError, setRegionError] = useState<string>('');
  const [districtError, setDistrictError] = useState<string>('');
  const [cityError, setCityError] = useState<string>('');
  const [streetError, setStreetError] = useState<string>('');
  const [houseNumberError, setHouseNumberError] = useState<string>('');
  const [buildingError, setBuildingError] = useState<string>('');
  const [entranceError, setEntranceError] = useState<string>('');
  const [apartmentError, setApartmentError] = useState<string>('');
  const [postalCodeError, setPostalCodeError] = useState<string>('');

  useEffect(() => {
    if (user) {
      const reg = (user.addressRegistration as any) || {};
      setCountry(String(reg.country ?? 'Россия'));
      setRegion(String(reg.region ?? 'Московская область'));
      setDistrict(String(reg.district ?? 'Московский'));
      setCity(String(reg.city ?? 'Москва'));
      setStreet(String(reg.street ?? 'ул. Катушкина'));
      setHouseNumber(String(reg.house ?? '5'));
      setBuilding(String(reg.building ?? ''));
      setEntrance(String(reg.entrance ?? ''));
      setApartment(String(reg.officeNumber ?? '32'));
      setPostalCode(String(reg.postalCode ?? '212121'));
      setOriginalValues({
        country: String(reg.country ?? 'Россия'),
        region: String(reg.region ?? 'Московская область'),
        district: String(reg.district ?? 'Московский'),
        city: String(reg.city ?? 'Москва'),
        street: String(reg.street ?? 'ул. Катушкина'),
        houseNumber: String(reg.house ?? '5'),
        building: String(reg.building ?? ''),
        entrance: String(reg.entrance ?? ''),
        apartment: String(reg.officeNumber ?? '32'),
        postalCode: String(reg.postalCode ?? '212121'),
      });
    } else {
      setCountry('Россия');
      setRegion('Московская область');
      setDistrict('Московский');
      setCity('Москва');
      setStreet('ул. Катушкина');
      setHouseNumber('5');
      setBuilding('');
      setEntrance('');
      setApartment('32');
      setPostalCode('212121');
      setOriginalValues({
        country: 'Россия',
        region: 'Московская область',
        district: 'Московский',
        city: 'Москва',
        street: 'ул. Катушкина',
        houseNumber: '5',
        building: '',
        entrance: '',
        apartment: '32',
        postalCode: '212121',
      });
    }
  }, [user]);

  const [originalValues, setOriginalValues] = useState<null | {
    country: string;
    region: string;
    district: string;
    city: string;
    street: string;
    houseNumber: string;
    building: string;
    entrance: string;
    apartment: string;
    postalCode: string;
  }>(null);

  const validateAll = () => {
    const v1 = validateCountry(country);
    const v2 = validateRegion(region);
    const v3 = validateDistrict(district);
    const v4 = validateCity(city);
    const v5 = validateStreet(street);
    const v6 = validateHouseNumber(houseNumber);
    const v7 = validateBuilding(building);
    const v8 = validateEntrance(entrance);
    const v9 = validateApartment(apartment);
    const v10 = validatePostalCode(postalCode);
    return v1 && v2 && v3 && v4 && v5 && v6 && v7 && v8 && v9 && v10;
  };

  useEffect(() => {
    if (isEditMode && onValidationChange) {
      onValidationChange(validateAll());
    }
  }, [
    country,
    region,
    district,
    city,
    street,
    houseNumber,
    building,
    entrance,
    apartment,
    postalCode,
    isEditMode,
  ]);

  const handleCancel = () => {
    if (originalValues) {
      setCountry(originalValues.country);
      setRegion(originalValues.region);
      setDistrict(originalValues.district);
      setCity(originalValues.city);
      setStreet(originalValues.street);
      setHouseNumber(originalValues.houseNumber);
      setBuilding(originalValues.building);
      setEntrance(originalValues.entrance);
      setApartment(originalValues.apartment);
      setPostalCode(originalValues.postalCode);
      setCountryError('');
      setRegionError('');
      setDistrictError('');
      setCityError('');
      setStreetError('');
      setHouseNumberError('');
      setBuildingError('');
      setEntranceError('');
      setApartmentError('');
      setPostalCodeError('');
    }
  };

  const handleSave = () => {
    const ok = validateAll();
    if (ok && originalValues) {
      setOriginalValues({
        country,
        region,
        district,
        city,
        street,
        houseNumber,
        building,
        entrance,
        apartment,
        postalCode,
      });
    }
  };

  useEffect(() => {
    if (isEditMode) {
      (window as any).__userPersonalInfoHandlers = { save: handleSave, cancel: handleCancel };
    }
    return () => {
      if ((window as any).__userPersonalInfoHandlers)
        delete (window as any).__userPersonalInfoHandlers;
    };
  }, [
    isEditMode,
    country,
    region,
    district,
    city,
    street,
    houseNumber,
    building,
    entrance,
    apartment,
    postalCode,
  ]);

  const validateCountry = (value: string) => {
    try {
      countrySchema.parse(value);
      setCountryError('');
      return true;
    } catch (error: any) {
      if (error.errors && error.errors[0]) {
        setCountryError(error.errors[0].message);
      }
      return false;
    }
  };

  const validateRegion = (value: string) => {
    try {
      regionSchema.parse(value);
      setRegionError('');
      return true;
    } catch (error: any) {
      if (error.errors && error.errors[0]) {
        setRegionError(error.errors[0].message);
      }
      return false;
    }
  };

  const validateDistrict = (value: string) => {
    try {
      districtSchema.parse(value);
      setDistrictError('');
      return true;
    } catch (error: any) {
      if (error.errors && error.errors[0]) {
        setDistrictError(error.errors[0].message);
      }
      return false;
    }
  };

  const validateCity = (value: string) => {
    try {
      citySchema.parse(value);
      setCityError('');
      return true;
    } catch (error: any) {
      if (error.errors && error.errors[0]) {
        setCityError(error.errors[0].message);
      }
      return false;
    }
  };

  const validateStreet = (value: string) => {
    try {
      streetSchema.parse(value);
      setStreetError('');
      return true;
    } catch (error: any) {
      if (error.errors && error.errors[0]) {
        setStreetError(error.errors[0].message);
      }
      return false;
    }
  };

  const validateHouseNumber = (value: string) => {
    try {
      houseNumberSchema.parse(value);
      setHouseNumberError('');
      return true;
    } catch (error: any) {
      if (error.errors && error.errors[0]) {
        setHouseNumberError(error.errors[0].message);
      }
      return false;
    }
  };

  const validateBuilding = (value: string) => {
    try {
      buildingSchema.parse(value);
      setBuildingError('');
      return true;
    } catch (error: any) {
      if (error.errors && error.errors[0]) {
        setBuildingError(error.errors[0].message);
      }
      return false;
    }
  };

  const validateEntrance = (value: string) => {
    try {
      entranceSchema.parse(value);
      setEntranceError('');
      return true;
    } catch (error: any) {
      if (error.errors && error.errors[0]) {
        setEntranceError(error.errors[0].message);
      }
      return false;
    }
  };

  const validateApartment = (value: string) => {
    try {
      apartmentSchema.parse(value);
      setApartmentError('');
      return true;
    } catch (error: any) {
      if (error.errors && error.errors[0]) {
        setApartmentError(error.errors[0].message);
      }
      return false;
    }
  };

  const validatePostalCode = (value: string) => {
    try {
      postalCodeSchema.parse(value);
      setPostalCodeError('');
      return true;
    } catch (error: any) {
      if (error.errors && error.errors[0]) {
        setPostalCodeError(error.errors[0].message);
      }
      return false;
    }
  };

  const handleCountryChange = (value: string) => {
    setCountry(value);
    validateCountry(value);
  };

  const handleRegionChange = (value: string) => {
    setRegion(value);
    validateRegion(value);
  };

  const handleDistrictChange = (value: string) => {
    setDistrict(value);
    validateDistrict(value);
  };

  const handleCityChange = (value: string) => {
    setCity(value);
    validateCity(value);
  };

  const handleStreetChange = (value: string) => {
    setStreet(value);
    validateStreet(value);
  };

  const handleHouseNumberChange = (value: string) => {
    setHouseNumber(value);
    validateHouseNumber(value);
  };

  const handleBuildingChange = (value: string) => {
    setBuilding(value);
    validateBuilding(value);
  };

  const handleEntranceChange = (value: string) => {
    setEntrance(value);
    validateEntrance(value);
  };

  const handleApartmentChange = (value: string) => {
    setApartment(value);
    validateApartment(value);
  };

  const handlePostalCodeChange = (value: string) => {
    setPostalCode(value);
    validatePostalCode(value);
  };

  return (
    <motion.div
      className={cn(s.card)}
      initial={{ y: 8, opacity: 0 }}
      animate={{ y: 0, opacity: 1 }}
      exit={{ y: -8, opacity: 0 }}
      transition={{ duration: 0.18 }}
    >
      <div className={s.section}>
        <div className={s.row}>
          <div className={s.field}>
            <div className={s.label}>Страна офиса</div>
            <ValidatedTextField
              value={country}
              onChange={(e) => handleCountryChange(e.target.value)}
              disabled={!isEditMode}
              placeholder='Страна офиса'
              error={!!countryError}
              helperText={
                countryError
                  ? countryError
                  : isEditMode
                    ? 'Введите страну, используя только кириллицу, пробелы и дефисы.'
                    : ''
              }
              isError={!!countryError}
              isHint={isEditMode && !countryError}
            />
          </div>

          <div className={s.field}>
            <div className={s.label}>Регион офиса</div>
            <ValidatedTextField
              value={region}
              onChange={(e) => handleRegionChange(e.target.value)}
              disabled={!isEditMode}
              placeholder='Регион офиса'
              error={!!regionError}
              helperText={
                regionError
                  ? regionError
                  : isEditMode
                    ? 'Введите регион, используя только кириллицу, пробелы и дефисы.'
                    : ''
              }
              isError={!!regionError}
              isHint={isEditMode && !regionError}
            />
          </div>

          <div className={s.field}>
            <div className={s.label}>Район офиса</div>
            <ValidatedTextField
              value={district}
              onChange={(e) => handleDistrictChange(e.target.value)}
              disabled={!isEditMode}
              placeholder='Район офиса'
              error={!!districtError}
              helperText={
                districtError
                  ? districtError
                  : isEditMode
                    ? 'Введите район, используя только кириллицу, пробелы и дефисы.'
                    : ''
              }
              isError={!!districtError}
              isHint={isEditMode && !districtError}
            />
          </div>
        </div>

        <div className={s.row}>
          <div className={s.field}>
            <div className={s.label}>Город офиса</div>
            <ValidatedTextField
              value={city}
              onChange={(e) => handleCityChange(e.target.value)}
              disabled={!isEditMode}
              placeholder='Город офиса'
              error={!!cityError}
              helperText={
                cityError
                  ? cityError
                  : isEditMode
                    ? 'Введите город, используя только кириллицу, пробелы и дефисы.'
                    : ''
              }
              isError={!!cityError}
              isHint={isEditMode && !cityError}
            />
          </div>

          <div className={s.field}>
            <div className={s.label}>Улица офиса</div>
            <ValidatedTextField
              value={street}
              onChange={(e) => handleStreetChange(e.target.value)}
              disabled={!isEditMode}
              placeholder='Улица офиса'
              error={!!streetError}
              helperText={
                streetError
                  ? streetError
                  : isEditMode
                    ? 'Введите улицу, используя кириллицу, цифры, пробелы и дефисы.'
                    : ''
              }
              isError={!!streetError}
              isHint={isEditMode && !streetError}
            />
          </div>
        </div>

        <div className={s.row}>
          <div className={s.field}>
            <div className={s.label}>Дом офиса</div>
            <ValidatedTextField
              value={houseNumber}
              onChange={(e) => handleHouseNumberChange(e.target.value)}
              disabled={!isEditMode}
              placeholder='Дом офиса'
              error={!!houseNumberError}
              helperText={
                houseNumberError
                  ? houseNumberError
                  : isEditMode
                    ? 'Введите номер дома, используя кириллицу, цифры, пробелы и дефисы.'
                    : ''
              }
              isError={!!houseNumberError}
              isHint={isEditMode && !houseNumberError}
            />
          </div>

          <div className={s.field}>
            <div className={s.label}>Корпус</div>
            <ValidatedTextField
              value={building}
              onChange={(e) => handleBuildingChange(e.target.value)}
              disabled={!isEditMode}
              placeholder='Корпус'
              error={!!buildingError}
              helperText={
                buildingError
                  ? buildingError
                  : isEditMode
                    ? 'Введите корпус, используя кириллицу, цифры, пробелы и дефисы.'
                    : ''
              }
              isError={!!buildingError}
              isHint={isEditMode && !buildingError}
            />
          </div>

          <div className={s.field}>
            <div className={s.label}>Подъезд</div>
            <ValidatedTextField
              value={entrance}
              onChange={(e) => handleEntranceChange(e.target.value)}
              disabled={!isEditMode}
              placeholder='Подъезд'
              error={!!entranceError}
              helperText={
                entranceError
                  ? entranceError
                  : isEditMode
                    ? 'Введите номер подъезда, используя только цифры.'
                    : ''
              }
              isError={!!entranceError}
              isHint={isEditMode && !entranceError}
            />
          </div>
        </div>

        <div className={s.row}>
          <div className={s.field}>
            <div className={s.label}>Номер кабинета офиса</div>
            <ValidatedTextField
              value={apartment}
              onChange={(e) => handleApartmentChange(e.target.value)}
              disabled={!isEditMode}
              placeholder='Номер кабинета офиса'
              error={!!apartmentError}
              helperText={
                apartmentError
                  ? apartmentError
                  : isEditMode
                    ? 'Введите номер кабинета, используя только цифры.'
                    : ''
              }
              isError={!!apartmentError}
              isHint={isEditMode && !apartmentError}
            />
          </div>

          <div className={s.field}>
            <div className={s.label}>Почтовый индекс офиса</div>
            <ValidatedTextField
              value={postalCode}
              onChange={(e) => handlePostalCodeChange(e.target.value)}
              disabled={!isEditMode}
              placeholder='Почтовый индекс офиса'
              error={!!postalCodeError}
              helperText={
                postalCodeError
                  ? postalCodeError
                  : isEditMode
                    ? 'Введите почтовый индекс (6 цифр).'
                    : ''
              }
              isError={!!postalCodeError}
              isHint={isEditMode && !postalCodeError}
            />
          </div>
        </div>
      </div>
    </motion.div>
  );
};

export default UserAddressInfo;
