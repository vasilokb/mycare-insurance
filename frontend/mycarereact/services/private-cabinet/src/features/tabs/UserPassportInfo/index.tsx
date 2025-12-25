import { FC, useCallback, useEffect, useState } from 'react';
import { motion } from 'framer-motion';
import cn from 'classnames';
import ValidatedTextField from 'shared/ui/ValidatedTextField';
import HelperText from 'shared/ui/HelperText';
import { useAuthUser } from 'entities/user';
type LocalCompany = import('entities/user').ICompany;
import { ZodError } from 'zod';
import { DatePicker, LocalizationProvider } from '@mui/x-date-pickers';
import { AdapterDateFns } from '@mui/x-date-pickers/AdapterDateFnsV3';
import { ru } from 'date-fns/locale/ru';
import { parseISO, format } from 'date-fns';
import {
  passportSeriesSchema,
  passportNumberSchema,
  departmentCodeSchema,
  issuedBySchema,
  issueDateSchema,
  innSchema,
  snilsSchema,
} from 'shared/validation/passportInfoSchema';
import s from './UserPassportInfo.module.scss';

interface IUserPassportInfoProps {
  isEditMode?: boolean;
  onValidationChange?: (isValid: boolean) => void;
}

const UserPassportInfo: FC<IUserPassportInfoProps> = ({
  isEditMode = false,
  onValidationChange,
}) => {
  const { authUser: user } = useAuthUser();

  const [series, setSeries] = useState<string>('');
  const [number, setNumber] = useState<string>('');
  const [departmentCode, setDepartmentCode] = useState<string>('');
  const [issuedBy, setIssuedBy] = useState<string>('');
  const [issueDate, setIssueDate] = useState<string | undefined>(undefined);
  const [inn, setInn] = useState<string>('');
  const [snils, setSnils] = useState<string>('');

  const [seriesError, setSeriesError] = useState<string>('');
  const [numberError, setNumberError] = useState<string>('');
  const [departmentCodeError, setDepartmentCodeError] = useState<string>('');
  const [issuedByError, setIssuedByError] = useState<string>('');
  const [issueDateError, setIssueDateError] = useState<string>('');
  const [innError, setInnError] = useState<string>('');
  const [snilsError, setSnilsError] = useState<string>('');

  const [originalValues, setOriginalValues] = useState<null | {
    series: string;
    number: string;
    departmentCode: string;
    issuedBy: string;
    issueDate?: string;
    inn: string;
    snils: string;
    residenceCountry: string;
    residenceRegion: string;
    residenceDistrict: string;
    residenceCity: string;
    residenceStreet: string;
    residenceHouse: string;
    residenceBuilding: string;
    residenceEntrance: string;
    residenceApartment: string;
    residencePostalCode: string;
    registrationCountry: string;
    registrationRegion: string;
    registrationDistrict: string;
    registrationCity: string;
    registrationStreet: string;
    registrationHouse: string;
    registrationBuilding: string;
    registrationEntrance: string;
    registrationApartment: string;
    registrationPostalCode: string;
  }>(null);

  const [residenceCountry, setResidenceCountry] = useState<string>('');
  const [residenceRegion, setResidenceRegion] = useState<string>('');
  const [residenceDistrict, setResidenceDistrict] = useState<string>('');
  const [residenceCity, setResidenceCity] = useState<string>('');
  const [residenceStreet, setResidenceStreet] = useState<string>('');
  const [residenceHouse, setResidenceHouse] = useState<string>('');
  const [residenceBuilding, setResidenceBuilding] = useState<string>('');
  const [residenceEntrance, setResidenceEntrance] = useState<string>('');
  const [residenceApartment, setResidenceApartment] = useState<string>('');
  const [residencePostalCode, setResidencePostalCode] = useState<string>('');

  const [registrationRegion, setRegistrationRegion] = useState<string>('');
  const [registrationCountry, setRegistrationCountry] = useState<string>('');
  const [registrationDistrict, setRegistrationDistrict] = useState<string>('');
  const [registrationCity, setRegistrationCity] = useState<string>('');
  const [registrationStreet, setRegistrationStreet] = useState<string>('');
  const [registrationHouse, setRegistrationHouse] = useState<string>('');
  const [registrationBuilding, setRegistrationBuilding] = useState<string>('');
  const [registrationEntrance, setRegistrationEntrance] = useState<string>('');
  const [registrationApartment, setRegistrationApartment] = useState<string>('');
  const [registrationPostalCode, setRegistrationPostalCode] = useState<string>('');

  useEffect(() => {
    if (user?.passport) {
      setSeries(user.passport.series ?? '');
      setNumber(user.passport.number ?? '');
      setDepartmentCode(user.passport.department ?? '');
      setIssuedBy(user.passport.department ?? '');
      setIssueDate(user.passport.issueDate ?? undefined);
      setInn((user as LocalCompany | null)?.inn ?? '');
      setSnils((user as unknown as { snils?: string })?.snils ?? '');
    } else {
      setSeries('1234');
      setNumber('123456');
      setDepartmentCode('123-456');
      setIssuedBy('Отдел кадров');
      setIssueDate('2010-01-01');
      setInn('123456789012');
      setSnils('123-456-789 00');
    }

    if (user) {
      const res =
        (user as unknown as { addressResidence?: Record<string, unknown> }).addressResidence || {};
      setResidenceCountry(String(res.country ?? 'Россия'));
      setResidenceRegion(String(res.region ?? 'Московская область'));
      setResidenceDistrict(String(res.district ?? ''));
      setResidenceCity(String(res.city ?? 'Москва'));
      setResidenceStreet(String(res.street ?? ''));
      setResidenceHouse(String(res.house ?? ''));
      setResidenceBuilding(String(res.building ?? ''));
      setResidenceEntrance(String(res.entrance ?? ''));
      setResidenceApartment(String(res.officeNumber ?? ''));
      setResidencePostalCode(String(res.postalCode ?? ''));

      const reg =
        (user as unknown as { addressRegistration?: Record<string, unknown> })
          .addressRegistration || {};
      setRegistrationCountry(String(reg.country ?? 'Россия'));
      setRegistrationRegion(String(reg.region ?? 'Московская область'));
      setRegistrationDistrict(String(reg.district ?? ''));
      setRegistrationCity(String(reg.city ?? 'Москва'));
      setRegistrationStreet(String(reg.street ?? ''));
      setRegistrationHouse(String(reg.house ?? ''));
      setRegistrationBuilding(String(reg.building ?? ''));
      setRegistrationEntrance(String(reg.entrance ?? ''));
      setRegistrationApartment(String(reg.officeNumber ?? ''));
      setRegistrationPostalCode(String(reg.postalCode ?? ''));
    } else {
      setResidenceCountry('Россия');
      setResidenceRegion('Московская область');
      setResidenceDistrict('');
      setResidenceCity('Москва');
      setResidenceStreet('ул. Катушкина');
      setResidenceHouse('5');
      setResidenceBuilding('');
      setResidenceEntrance('');
      setResidenceApartment('32');
      setResidencePostalCode('212121');

      setRegistrationCountry('Россия');
      setRegistrationRegion('Московская область');
      setRegistrationDistrict('');
      setRegistrationCity('Москва');
      setRegistrationStreet('ул. Катушкина');
      setRegistrationHouse('5');
      setRegistrationBuilding('');
      setRegistrationEntrance('');
      setRegistrationApartment('32');
      setRegistrationPostalCode('212121');
    }
  }, [user]);

  const validateSeries = (value: string) => {
    try {
      passportSeriesSchema.parse(value);
      setSeriesError('');
      return true;
    } catch (error: unknown) {
      if (error instanceof ZodError && error.errors && error.errors[0]) {
        setSeriesError(error.errors[0].message);
      }
      return false;
    }
  };

  const validateNumber = (value: string) => {
    try {
      passportNumberSchema.parse(value);
      setNumberError('');
      return true;
    } catch (error: unknown) {
      if (error instanceof ZodError && error.errors && error.errors[0]) {
        setNumberError(error.errors[0].message);
      }
      return false;
    }
  };

  const validateDepartmentCode = (value: string) => {
    try {
      departmentCodeSchema.parse(value);
      setDepartmentCodeError('');
      return true;
    } catch (error: unknown) {
      if (error instanceof ZodError && error.errors && error.errors[0]) {
        setDepartmentCodeError(error.errors[0].message);
      }
      return false;
    }
  };

  const validateIssuedBy = (value: string) => {
    try {
      issuedBySchema.parse(value);
      setIssuedByError('');
      return true;
    } catch (error: unknown) {
      if (error instanceof ZodError && error.errors && error.errors[0]) {
        setIssuedByError(error.errors[0].message);
      }
      return false;
    }
  };

  const validateIssueDate = (value: string | undefined) => {
    try {
      if (!value) {
        setIssueDateError('Поле обязательно для заполнения. Пожалуйста, введите дату выдачи.');
        return false;
      }
      issueDateSchema.parse(value);
      setIssueDateError('');
      return true;
    } catch (error: unknown) {
      if (error instanceof ZodError && error.errors && error.errors[0]) {
        setIssueDateError(error.errors[0].message);
      }
      return false;
    }
  };

  const validateInn = (value: string) => {
    try {
      innSchema.parse(value);
      setInnError('');
      return true;
    } catch (error: unknown) {
      if (error instanceof ZodError && error.errors && error.errors[0]) {
        setInnError(error.errors[0].message);
      }
      return false;
    }
  };

  const validateSnils = (value: string) => {
    try {
      snilsSchema.parse(value);
      setSnilsError('');
      return true;
    } catch (error: unknown) {
      if (error instanceof ZodError && error.errors && error.errors[0]) {
        setSnilsError(error.errors[0].message);
      }
      return false;
    }
  };

  const validateAll = useCallback(() => {
    const p1 = validateSeries(series);
    const p2 = validateNumber(number);
    const p3 = validateDepartmentCode(departmentCode);
    const p4 = validateIssuedBy(issuedBy);
    const p5 = validateIssueDate(issueDate);
    const p6 = validateInn(inn);
    const p7 = validateSnils(snils);
    return p1 && p2 && p3 && p4 && p5 && p6 && p7;
  }, [series, number, departmentCode, issuedBy, issueDate, inn, snils]);

  useEffect(() => {
    if (isEditMode && onValidationChange) {
      onValidationChange(validateAll());
    }
  }, [validateAll, isEditMode, onValidationChange]);

  const handleCancel = useCallback(() => {
    if (originalValues) {
      setSeries(originalValues.series);
      setNumber(originalValues.number);
      setDepartmentCode(originalValues.departmentCode);
      setIssuedBy(originalValues.issuedBy);
      setIssueDate(originalValues.issueDate);
      setInn(originalValues.inn);
      setSnils(originalValues.snils);

      setResidenceCountry(originalValues.residenceCountry);
      setResidenceRegion(originalValues.residenceRegion);
      setResidenceDistrict(originalValues.residenceDistrict);
      setResidenceCity(originalValues.residenceCity);
      setResidenceStreet(originalValues.residenceStreet);
      setResidenceHouse(originalValues.residenceHouse);
      setResidenceBuilding(originalValues.residenceBuilding);
      setResidenceEntrance(originalValues.residenceEntrance);
      setResidenceApartment(originalValues.residenceApartment);
      setResidencePostalCode(originalValues.residencePostalCode);

      setRegistrationCountry(originalValues.registrationCountry);
      setRegistrationRegion(originalValues.registrationRegion);
      setRegistrationDistrict(originalValues.registrationDistrict);
      setRegistrationCity(originalValues.registrationCity);
      setRegistrationStreet(originalValues.registrationStreet);
      setRegistrationHouse(originalValues.registrationHouse);
      setRegistrationBuilding(originalValues.registrationBuilding);
      setRegistrationEntrance(originalValues.registrationEntrance);
      setRegistrationApartment(originalValues.registrationApartment);
      setRegistrationPostalCode(originalValues.registrationPostalCode);

      setSeriesError('');
      setNumberError('');
      setDepartmentCodeError('');
      setIssuedByError('');
      setIssueDateError('');
      setInnError('');
      setSnilsError('');
    }
  }, [originalValues]);

  const handleSave = useCallback(() => {
    const ok = validateAll();
    if (ok) {
      setOriginalValues({
        series,
        number,
        departmentCode,
        issuedBy,
        issueDate,
        inn,
        snils,
        residenceCountry,
        residenceRegion,
        residenceDistrict,
        residenceCity,
        residenceStreet,
        residenceHouse,
        residenceBuilding,
        residenceEntrance,
        residenceApartment,
        residencePostalCode,
        registrationCountry,
        registrationRegion,
        registrationDistrict,
        registrationCity,
        registrationStreet,
        registrationHouse,
        registrationBuilding,
        registrationEntrance,
        registrationApartment,
        registrationPostalCode,
      });
    }
  }, [
    validateAll,
    series,
    number,
    departmentCode,
    issuedBy,
    issueDate,
    inn,
    snils,
    residenceCountry,
    residenceRegion,
    residenceDistrict,
    residenceCity,
    residenceStreet,
    residenceHouse,
    residenceBuilding,
    residenceEntrance,
    residenceApartment,
    residencePostalCode,
    registrationCountry,
    registrationRegion,
    registrationDistrict,
    registrationCity,
    registrationStreet,
    registrationHouse,
    registrationBuilding,
    registrationEntrance,
    registrationApartment,
    registrationPostalCode,
  ]);

  useEffect(() => {
    if (isEditMode) {
      window.__userPersonalInfoHandlers = { save: handleSave, cancel: handleCancel };
    }
    return () => {
      if (window.__userPersonalInfoHandlers) delete window.__userPersonalInfoHandlers;
    };
  }, [isEditMode, handleSave, handleCancel]);

  const handleSeriesChange = (value: string) => {
    setSeries(value);
    validateSeries(value);
  };

  const handleNumberChange = (value: string) => {
    setNumber(value);
    validateNumber(value);
  };

  const handleDepartmentCodeChange = (value: string) => {
    setDepartmentCode(value);
    validateDepartmentCode(value);
  };

  const handleIssuedByChange = (value: string) => {
    setIssuedBy(value);
    validateIssuedBy(value);
  };

  const handleIssueDateChange = (value: string | undefined) => {
    setIssueDate(value);
    validateIssueDate(value);
  };

  const handleInnChange = (value: string) => {
    setInn(value);
    validateInn(value);
  };

  const handleSnilsChange = (value: string) => {
    setSnils(value);
    validateSnils(value);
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
            <div className={s.label}>Серия паспорта</div>
            <ValidatedTextField
              value={series}
              onChange={(e) => handleSeriesChange(e.target.value)}
              disabled={!isEditMode}
              placeholder='Серия паспорта'
              error={!!seriesError}
              helperText={
                seriesError ? seriesError : isEditMode ? 'Введите серию паспорта (4 цифры).' : ''
              }
              isError={!!seriesError}
              isHint={isEditMode && !seriesError}
            />
          </div>

          <div className={s.field}>
            <div className={s.label}>Номер паспорта</div>
            <ValidatedTextField
              value={number}
              onChange={(e) => handleNumberChange(e.target.value)}
              disabled={!isEditMode}
              placeholder='Номер паспорта'
              error={!!numberError}
              helperText={
                numberError ? numberError : isEditMode ? 'Введите номер паспорта (6 цифр).' : ''
              }
              isError={!!numberError}
              isHint={isEditMode && !numberError}
            />
          </div>
        </div>

        <div className={s.row}>
          <div className={s.field}>
            <div className={s.label}>Код подразделения</div>
            <ValidatedTextField
              value={departmentCode}
              onChange={(e) => handleDepartmentCodeChange(e.target.value)}
              disabled={!isEditMode}
              placeholder='Код подразделения'
              error={!!departmentCodeError}
              helperText={
                departmentCodeError
                  ? departmentCodeError
                  : isEditMode
                    ? 'Введите код подразделения (формат: 123-456).'
                    : ''
              }
              isError={!!departmentCodeError}
              isHint={isEditMode && !departmentCodeError}
            />
          </div>

          <div className={s.field}>
            <div className={s.label}>Кем выдан</div>
            <ValidatedTextField
              value={issuedBy}
              onChange={(e) => handleIssuedByChange(e.target.value)}
              disabled={!isEditMode}
              placeholder='Кем выдан'
              error={!!issuedByError}
              helperText={
                issuedByError ? issuedByError : isEditMode ? 'Введите кем выдан паспорт.' : ''
              }
              isError={!!issuedByError}
              isHint={isEditMode && !issuedByError}
            />
          </div>
        </div>

        <div className={s.row}>
          <div className={s.field}>
            <div className={s.label}>Дата выдачи</div>
            <LocalizationProvider dateAdapter={AdapterDateFns} adapterLocale={ru}>
              <DatePicker
                value={issueDate ? parseISO(issueDate) : null}
                onChange={(d: Date | null) => {
                  const iso = d ? format(d, 'yyyy-MM-dd') : undefined;
                  handleIssueDateChange(iso);
                }}
                disabled={!isEditMode}
                slotProps={{
                  textField: {
                    placeholder: 'дд.мм.гггг',
                    error: !!issueDateError,
                    helperText: issueDateError ? (
                      <HelperText text={issueDateError} type='error' />
                    ) : isEditMode ? (
                      <HelperText text='Введите дату выдачи паспорта (с 1991 года).' type='hint' />
                    ) : (
                      ''
                    ),
                    onBlur: () => {
                      validateIssueDate(issueDate);
                    },
                  },
                }}
              />
            </LocalizationProvider>
          </div>

          <div className={s.field}>
            <div className={s.label}>ИНН</div>
            <ValidatedTextField
              value={inn}
              onChange={(e) => handleInnChange(e.target.value)}
              disabled={!isEditMode}
              placeholder='ИНН'
              error={!!innError}
              helperText={innError ? innError : isEditMode ? 'Введите ИНН (10 или 12 цифр).' : ''}
              isError={!!innError}
              isHint={isEditMode && !innError}
            />
          </div>
        </div>

        <div className={s.row}>
          <div className={s.field}>
            <div className={s.label}>СНИЛС</div>
            <ValidatedTextField
              value={snils}
              onChange={(e) => handleSnilsChange(e.target.value)}
              disabled={!isEditMode}
              placeholder='СНИЛС'
              error={!!snilsError}
              helperText={
                snilsError
                  ? snilsError
                  : isEditMode
                    ? 'Введите СНИЛС (формат: 123-456-789 00).'
                    : ''
              }
              isError={!!snilsError}
              isHint={isEditMode && !snilsError}
            />
          </div>
        </div>

        <div className={`${s.row} ${s.groupStart}`}>
          <div className={s.field}>
            <div className={s.label}>Страна прописки</div>
            <ValidatedTextField
              value={registrationCountry}
              onChange={(e) => setRegistrationCountry(e.target.value)}
              disabled={!isEditMode}
              placeholder='Страна прописки'
              error={false}
              helperText={
                isEditMode
                  ? 'Введите страну прописки, используя только кириллицу, пробелы и дефисы.'
                  : ''
              }
              isHint={isEditMode}
            />
          </div>

          <div className={s.field}>
            <div className={s.label}>Регион прописки</div>
            <ValidatedTextField
              value={registrationRegion}
              onChange={(e) => setRegistrationRegion(e.target.value)}
              disabled={!isEditMode}
              placeholder='Регион прописки'
              error={false}
              helperText={
                isEditMode
                  ? 'Введите регион прописки, используя только кириллицу, пробелы и дефисы.'
                  : ''
              }
              isHint={isEditMode}
            />
          </div>

          <div className={s.field}>
            <div className={s.label}>Район прописки</div>
            <ValidatedTextField
              value={registrationDistrict}
              onChange={(e) => setRegistrationDistrict(e.target.value)}
              disabled={!isEditMode}
              placeholder='Район прописки'
              error={false}
              helperText={
                isEditMode
                  ? 'Введите район прописки, используя только кириллицу, пробелы и дефисы.'
                  : ''
              }
              isHint={isEditMode}
            />
          </div>
        </div>

        <div className={s.row}>
          <div className={s.field}>
            <div className={s.label}>Город прописки</div>
            <ValidatedTextField
              value={registrationCity}
              onChange={(e) => setRegistrationCity(e.target.value)}
              disabled={!isEditMode}
              placeholder='Город прописки'
              error={false}
              helperText={
                isEditMode
                  ? 'Введите город прописки, используя только кириллицу, пробелы и дефисы.'
                  : ''
              }
              isHint={isEditMode}
            />
          </div>

          <div className={s.field}>
            <div className={s.label}>Улица прописки</div>
            <ValidatedTextField
              value={registrationStreet}
              onChange={(e) => setRegistrationStreet(e.target.value)}
              disabled={!isEditMode}
              placeholder='Улица прописки'
              error={false}
              helperText={
                isEditMode
                  ? 'Введите улицу прописки, используя кириллицу, цифры, пробелы и дефисы.'
                  : ''
              }
              isHint={isEditMode}
            />
          </div>
        </div>

        <div className={s.row}>
          <div className={s.field}>
            <div className={s.label}>Дом прописки</div>
            <ValidatedTextField
              value={registrationHouse}
              onChange={(e) => setRegistrationHouse(e.target.value)}
              disabled={!isEditMode}
              placeholder='Дом прописки'
              error={false}
              helperText={
                isEditMode
                  ? 'Введите номер дома прописки, используя кириллицу, цифры, пробелы и дефисы.'
                  : ''
              }
              isHint={isEditMode}
            />
          </div>

          <div className={s.field}>
            <div className={s.label}>Корпус прописки</div>
            <ValidatedTextField
              value={registrationBuilding}
              onChange={(e) => setRegistrationBuilding(e.target.value)}
              disabled={!isEditMode}
              placeholder='Корпус прописки'
              error={false}
              helperText={
                isEditMode
                  ? 'Введите корпус прописки, используя кириллицу, цифры, пробелы и дефисы.'
                  : ''
              }
              isHint={isEditMode}
            />
          </div>

          <div className={s.field}>
            <div className={s.label}>Подъезд прописки</div>
            <ValidatedTextField
              value={registrationEntrance}
              onChange={(e) => setRegistrationEntrance(e.target.value)}
              disabled={!isEditMode}
              placeholder='Подъезд прописки'
              error={false}
              helperText={
                isEditMode ? 'Введите номер подъезда прописки, используя только цифры.' : ''
              }
              isHint={isEditMode}
            />
          </div>
        </div>

        <div className={s.row} style={{ marginTop: 12 }}>
          <div className={s.field}>
            <div className={s.label}>Квартира прописки</div>
            <ValidatedTextField
              value={registrationApartment}
              onChange={(e) => setRegistrationApartment(e.target.value)}
              disabled={!isEditMode}
              placeholder='Квартира прописки'
              error={false}
              helperText={
                isEditMode ? 'Введите номер квартиры прописки, используя только цифры.' : ''
              }
              isHint={isEditMode}
            />
          </div>

          <div className={s.field}>
            <div className={s.label}>Почтовый индекс прописки</div>
            <ValidatedTextField
              value={registrationPostalCode}
              onChange={(e) => setRegistrationPostalCode(e.target.value)}
              disabled={!isEditMode}
              placeholder='Почтовый индекс прописки'
              error={false}
              helperText={isEditMode ? 'Введите почтовый индекс прописки (6 цифр).' : ''}
              isHint={isEditMode}
            />
          </div>
        </div>

        <div className={`${s.row} ${s.groupStart}`}>
          <div className={s.field}>
            <div className={s.label}>Страна проживания</div>
            <ValidatedTextField
              value={residenceCountry}
              onChange={(e) => setResidenceCountry(e.target.value)}
              disabled={!isEditMode}
              placeholder='Страна проживания'
              error={false}
              helperText={
                isEditMode
                  ? 'Введите страну проживания, используя только кириллицу, пробелы и дефисы.'
                  : ''
              }
              isHint={isEditMode}
            />
          </div>

          <div className={s.field}>
            <div className={s.label}>Регион проживания</div>
            <ValidatedTextField
              value={residenceRegion}
              onChange={(e) => setResidenceRegion(e.target.value)}
              disabled={!isEditMode}
              placeholder='Регион проживания'
              error={false}
              helperText={
                isEditMode
                  ? 'Введите регион проживания, используя только кириллицу, пробелы и дефисы.'
                  : ''
              }
              isHint={isEditMode}
            />
          </div>

          <div className={s.field}>
            <div className={s.label}>Район проживания</div>
            <ValidatedTextField
              value={residenceDistrict}
              onChange={(e) => setResidenceDistrict(e.target.value)}
              disabled={!isEditMode}
              placeholder='Район проживания'
              error={false}
              helperText={
                isEditMode
                  ? 'Введите район проживания, используя только кириллицу, пробелы и дефисы.'
                  : ''
              }
              isHint={isEditMode}
            />
          </div>
        </div>

        <div className={s.row}>
          <div className={s.field}>
            <div className={s.label}>Город проживания</div>
            <ValidatedTextField
              value={residenceCity}
              onChange={(e) => setResidenceCity(e.target.value)}
              disabled={!isEditMode}
              placeholder='Город проживания'
              error={false}
              helperText={
                isEditMode
                  ? 'Введите город проживания, используя только кириллицу, пробелы и дефисы.'
                  : ''
              }
              isHint={isEditMode}
            />
          </div>

          <div className={s.field}>
            <div className={s.label}>Улица проживания</div>
            <ValidatedTextField
              value={residenceStreet}
              onChange={(e) => setResidenceStreet(e.target.value)}
              disabled={!isEditMode}
              placeholder='Улица проживания'
              error={false}
              helperText={
                isEditMode
                  ? 'Введите улицу проживания, используя кириллицу, цифры, пробелы и дефисы.'
                  : ''
              }
              isHint={isEditMode}
            />
          </div>
        </div>

        <div className={s.row}>
          <div className={s.field}>
            <div className={s.label}>Дом проживания</div>
            <ValidatedTextField
              value={residenceHouse}
              onChange={(e) => setResidenceHouse(e.target.value)}
              disabled={!isEditMode}
              placeholder='Дом проживания'
              error={false}
              helperText={
                isEditMode
                  ? 'Введите номер дома проживания, используя кириллицу, цифры, пробелы и дефисы.'
                  : ''
              }
              isHint={isEditMode}
            />
          </div>

          <div className={s.field}>
            <div className={s.label}>Корпус проживания</div>
            <ValidatedTextField
              value={residenceBuilding}
              onChange={(e) => setResidenceBuilding(e.target.value)}
              disabled={!isEditMode}
              placeholder='Корпус проживания'
              error={false}
              helperText={
                isEditMode
                  ? 'Введите корпус проживания, используя кириллицу, цифры, пробелы и дефисы.'
                  : ''
              }
              isHint={isEditMode}
            />
          </div>

          <div className={s.field}>
            <div className={s.label}>Подъезд проживания</div>
            <ValidatedTextField
              value={residenceEntrance}
              onChange={(e) => setResidenceEntrance(e.target.value)}
              disabled={!isEditMode}
              placeholder='Подъезд проживания'
              error={false}
              helperText={
                isEditMode ? 'Введите номер подъезда проживания, используя только цифры.' : ''
              }
              isHint={isEditMode}
            />
          </div>
        </div>

        <div className={s.row}>
          <div className={s.field}>
            <div className={s.label}>Квартира проживания</div>
            <ValidatedTextField
              value={residenceApartment}
              onChange={(e) => setResidenceApartment(e.target.value)}
              disabled={!isEditMode}
              placeholder='Квартира проживания'
              error={false}
              helperText={
                isEditMode ? 'Введите номер квартиры проживания, используя только цифры.' : ''
              }
              isHint={isEditMode}
            />
          </div>

          <div className={s.field}>
            <div className={s.label}>Почтовый индекс проживания</div>
            <ValidatedTextField
              value={residencePostalCode}
              onChange={(e) => setResidencePostalCode(e.target.value)}
              disabled={!isEditMode}
              placeholder='Почтовый индекс проживания'
              error={false}
              helperText={isEditMode ? 'Введите почтовый индекс проживания (6 цифр).' : ''}
              isHint={isEditMode}
            />
          </div>
        </div>
      </div>
    </motion.div>
  );
};

export default UserPassportInfo;
