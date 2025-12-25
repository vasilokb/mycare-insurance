import { FC, useEffect, useState } from 'react';
import { motion } from 'framer-motion';
import { RadioGroup, FormControlLabel, Radio, FormHelperText } from '@mui/material';
import cn from 'classnames';
import ModernSelect from 'shared/ui/Select/ModernSelect';
import ValidatedTextField from 'shared/ui/ValidatedTextField';
import HelperText from 'shared/ui/HelperText';
import { useAuthUser } from 'entities/user';
import { DatePicker, LocalizationProvider } from '@mui/x-date-pickers';
import { AdapterDateFns } from '@mui/x-date-pickers/AdapterDateFnsV3';
import { ru } from 'date-fns/locale/ru';
import { parseISO, format } from 'date-fns';
import {
  firstNameSchema,
  lastNameSchema,
  middleNameSchema,
  birthDateSchema,
  genderSchema,
  departmentSchema,
  positionSchema,
  workModeSchema,
} from 'shared/validation/personalInfoSchema';
import s from './UserPersonalInfo.module.scss';

interface IProps {
  isLegalUser?: boolean;
  isEditMode?: boolean;
  onValidationChange?: (isValid: boolean) => void;
  onSave?: () => void;
  onCancel?: () => void;
}

const UserPersonalInfo: FC<IProps> = ({
  isEditMode = false,
  onValidationChange,
  onSave,
  onCancel,
}) => {
  const { authUser: user } = useAuthUser();

  type UserGender = 'MALE' | 'FEMALE';

  const [originalValues, setOriginalValues] = useState<any>(null);

  const [firstName, setFirstName] = useState<string>('');
  const [lastName, setLastName] = useState<string>('');
  const [middleName, setMiddleName] = useState<string>('');
  const [birthDate, setBirthDate] = useState<string | undefined>(undefined);
  const [gender, setGender] = useState<UserGender | undefined>(undefined);
  const [department, setDepartment] = useState<string>('');
  const [position, setPosition] = useState<string>('');
  const [workModeKey, setWorkModeKey] = useState<string>('');
  const [manager, setManager] = useState<string>('');

  const [firstNameError, setFirstNameError] = useState<string>('');
  const [lastNameError, setLastNameError] = useState<string>('');
  const [middleNameError, setMiddleNameError] = useState<string>('');
  const [birthDateError, setBirthDateError] = useState<string>('');
  const [genderError, setGenderError] = useState<string>('');
  const [departmentError, setDepartmentError] = useState<string>('');
  const [positionError, setPositionError] = useState<string>('');
  const [workModeError, setWorkModeError] = useState<string>('');

  const [firstNameTouched, setFirstNameTouched] = useState<boolean>(false);
  const [lastNameTouched, setLastNameTouched] = useState<boolean>(false);
  const [middleNameTouched, setMiddleNameTouched] = useState<boolean>(false);
  const [birthDateTouched, setBirthDateTouched] = useState<boolean>(false);
  const [genderTouched, setGenderTouched] = useState<boolean>(false);
  const [departmentTouched, setDepartmentTouched] = useState<boolean>(false);
  const [positionTouched, setPositionTouched] = useState<boolean>(false);
  const [workModeTouched, setWorkModeTouched] = useState<boolean>(false);

  const workModeOptions = [
    { value: 'WORK_OFFICE', label: 'Работа в офисе' },
    { value: 'WORK_REMOTE', label: 'Удаленно' },
    { value: 'WORK_HYBRID', label: 'Гибрид' },
  ];

  interface IUserPartial {
    firstName?: string;
    lastName?: string;
    middleName?: string;
    birthDate?: string;
    gender?: UserGender;
    department?: string;
    position?: string;
    workMode?: string;
    manager?: string;
  }

  useEffect(() => {
    const u = user as unknown as IUserPartial;
    const values = {
      firstName: u?.firstName ?? 'Иван',
      lastName: u?.lastName ?? 'Иванов',
      middleName: u?.middleName ?? 'Иванович',
      birthDate: u?.birthDate ?? '1990-01-01',
      gender: (u?.gender as UserGender) ?? 'MALE',
      department: u?.department ?? 'Название отдела',
      position: u?.position ?? 'Должность',
      workMode: u?.workMode ?? 'WORK_OFFICE',
      manager: u?.manager ?? 'Петров П.П.',
    };

    setFirstName(values.firstName);
    setLastName(values.lastName);
    setMiddleName(values.middleName);
    setBirthDate(values.birthDate);
    setGender(values.gender);
    setDepartment(values.department);
    setPosition(values.position);
    setWorkModeKey(values.workMode);
    setManager(values.manager);
    setOriginalValues(values);
  }, [user]);

  useEffect(() => {
    if (!isEditMode) {
      setFirstNameTouched(false);
      setLastNameTouched(false);
      setMiddleNameTouched(false);
      setBirthDateTouched(false);
      setGenderTouched(false);
      setDepartmentTouched(false);
      setPositionTouched(false);
      setWorkModeTouched(false);
    }
  }, [isEditMode]);

  const validateFirstName = (value: string) => {
    try {
      firstNameSchema.parse(value);
      setFirstNameError('');
      return true;
    } catch (error: any) {
      if (error.errors && error.errors[0]) {
        setFirstNameError(error.errors[0].message);
      }
      return false;
    }
  };

  const validateLastName = (value: string) => {
    try {
      lastNameSchema.parse(value);
      setLastNameError('');
      return true;
    } catch (error: any) {
      if (error.errors && error.errors[0]) {
        setLastNameError(error.errors[0].message);
      }
      return false;
    }
  };

  const validateMiddleName = (value: string) => {
    try {
      middleNameSchema.parse(value);
      setMiddleNameError('');
      return true;
    } catch (error: any) {
      if (error.errors && error.errors[0]) {
        setMiddleNameError(error.errors[0].message);
      }
      return false;
    }
  };

  const validateBirthDate = (value: string | undefined) => {
    try {
      if (!value) {
        setBirthDateError('Поле обязательно для заполнения. Пожалуйста, введите значение.');
        return false;
      }
      birthDateSchema.parse(value);
      setBirthDateError('');
      return true;
    } catch (error: any) {
      if (error.errors && error.errors[0]) {
        setBirthDateError(error.errors[0].message);
      }
      return false;
    }
  };

  const validateGender = (value: UserGender | undefined) => {
    try {
      if (!value) {
        setGenderError('Поле обязательно для заполнения. Пожалуйста, выберите значение.');
        return false;
      }
      genderSchema.parse(value);
      setGenderError('');
      return true;
    } catch (error: any) {
      if (error.errors && error.errors[0]) {
        setGenderError(error.errors[0].message);
      }
      return false;
    }
  };

  const validateDepartment = (value: string) => {
    try {
      departmentSchema.parse(value);
      setDepartmentError('');
      return true;
    } catch (error: any) {
      if (error.errors && error.errors[0]) {
        setDepartmentError(error.errors[0].message);
      }
      return false;
    }
  };

  const validatePosition = (value: string) => {
    try {
      positionSchema.parse(value);
      setPositionError('');
      return true;
    } catch (error: any) {
      if (error.errors && error.errors[0]) {
        setPositionError(error.errors[0].message);
      }
      return false;
    }
  };

  const validateWorkMode = (value: string) => {
    try {
      workModeSchema.parse(value);
      setWorkModeError('');
      return true;
    } catch (error: any) {
      if (error.errors && error.errors[0]) {
        setWorkModeError(error.errors[0].message);
      }
      return false;
    }
  };

  const validateAll = () => {
    const isFirstNameValid = validateFirstName(firstName);
    const isLastNameValid = validateLastName(lastName);
    const isMiddleNameValid = validateMiddleName(middleName);
    const isBirthDateValid = validateBirthDate(birthDate);
    const isGenderValid = validateGender(gender);
    const isDepartmentValid = validateDepartment(department);
    const isPositionValid = validatePosition(position);
    const isWorkModeValid = validateWorkMode(workModeKey);

    return (
      isFirstNameValid &&
      isLastNameValid &&
      isMiddleNameValid &&
      isBirthDateValid &&
      isGenderValid &&
      isDepartmentValid &&
      isPositionValid &&
      isWorkModeValid
    );
  };

  useEffect(() => {
    if (isEditMode && onValidationChange) {
      const isValid = validateAll();
      onValidationChange(isValid);
    }
  }, [
    firstName,
    lastName,
    middleName,
    birthDate,
    gender,
    department,
    position,
    workModeKey,
    isEditMode,
  ]);

  const handleCancel = () => {
    if (originalValues) {
      setFirstName(originalValues.firstName);
      setLastName(originalValues.lastName);
      setMiddleName(originalValues.middleName);
      setBirthDate(originalValues.birthDate);
      setGender(originalValues.gender);
      setDepartment(originalValues.department);
      setPosition(originalValues.position);
      setWorkModeKey(originalValues.workMode);
      setManager(originalValues.manager);

      setFirstNameError('');
      setLastNameError('');
      setMiddleNameError('');
      setBirthDateError('');
      setGenderError('');
      setDepartmentError('');
      setPositionError('');
      setWorkModeError('');

      setFirstNameTouched(false);
      setLastNameTouched(false);
      setMiddleNameTouched(false);
      setBirthDateTouched(false);
      setGenderTouched(false);
      setDepartmentTouched(false);
      setPositionTouched(false);
      setWorkModeTouched(false);
    }
    if (onCancel) onCancel();
  };

  const handleSave = () => {
    setFirstNameTouched(true);
    setLastNameTouched(true);
    setMiddleNameTouched(true);
    setBirthDateTouched(true);
    setGenderTouched(true);
    setDepartmentTouched(true);
    setPositionTouched(true);
    setWorkModeTouched(true);

    const isValid = validateAll();
    if (isValid) {
      setOriginalValues({
        firstName,
        lastName,
        middleName,
        birthDate,
        gender,
        department,
        position,
        workMode: workModeKey,
        manager,
      });
      if (onSave) onSave();
    }
  };

  useEffect(() => {
    if (isEditMode) {
      (window as any).__userPersonalInfoHandlers = {
        save: handleSave,
        cancel: handleCancel,
      };
    }
    return () => {
      delete (window as any).__userPersonalInfoHandlers;
    };
  }, [
    isEditMode,
    firstName,
    lastName,
    middleName,
    birthDate,
    gender,
    department,
    position,
    workModeKey,
    manager,
  ]);

  const handleFirstNameChange = (value: string) => {
    setFirstName(value);

    validateFirstName(value);
  };

  const handleLastNameChange = (value: string) => {
    setLastName(value);

    validateLastName(value);
  };

  const handleMiddleNameChange = (value: string) => {
    setMiddleName(value);

    validateMiddleName(value);
  };

  const handleBirthDateChange = (value: string | undefined) => {
    setBirthDate(value);

    validateBirthDate(value);
  };

  const handleGenderChange = (value: UserGender) => {
    setGender(value);

    validateGender(value);
  };

  const handleDepartmentChange = (value: string) => {
    setDepartment(value);

    validateDepartment(value);
  };

  const handlePositionChange = (value: string) => {
    setPosition(value);

    validatePosition(value);
  };

  const handleWorkModeChange = (value: string) => {
    setWorkModeKey(value);

    validateWorkMode(value);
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
            <div className={s.label}>Имя</div>
            <ValidatedTextField
              value={firstName}
              onChange={(e) => handleFirstNameChange(e.target.value)}
              onBlur={() => {
                setFirstNameTouched(true);
                validateFirstName(firstName);
              }}
              disabled={!isEditMode}
              placeholder='Имя'
              error={firstNameTouched && !!firstNameError}
              helperText={
                firstNameError
                  ? firstNameError
                  : isEditMode
                    ? 'Введите имя, используя кириллицу, пробел и дефис.'
                    : ''
              }
              isError={!!firstNameError}
              isHint={isEditMode && !firstNameError}
            />
          </div>

          <div className={s.field}>
            <div className={s.label}>Фамилия</div>
            <ValidatedTextField
              value={lastName}
              onChange={(e) => handleLastNameChange(e.target.value)}
              onBlur={() => {
                setLastNameTouched(true);
                validateLastName(lastName);
              }}
              disabled={!isEditMode}
              placeholder='Фамилия'
              error={lastNameTouched && !!lastNameError}
              helperText={
                lastNameError
                  ? lastNameError
                  : isEditMode
                    ? 'Введите фамилию, используя только кириллицу, пробел и дефис.'
                    : ''
              }
              isError={!!lastNameError}
              isHint={isEditMode && !lastNameError}
            />
          </div>

          <div className={s.field}>
            <div className={s.label}>Отчество</div>
            <ValidatedTextField
              value={middleName}
              onChange={(e) => handleMiddleNameChange(e.target.value)}
              onBlur={() => {
                setMiddleNameTouched(true);
                validateMiddleName(middleName);
              }}
              disabled={!isEditMode}
              placeholder='Отчество'
              error={middleNameTouched && !!middleNameError}
              helperText={
                middleNameError
                  ? middleNameError
                  : isEditMode
                    ? 'Введите отчество, используя только кириллицу и пробел.'
                    : ''
              }
              isError={!!middleNameError}
              isHint={isEditMode && !middleNameError}
            />
          </div>
        </div>

        <div className={s.row}>
          <div className={s.field}>
            <div className={s.label}>Дата рождения</div>
            <LocalizationProvider dateAdapter={AdapterDateFns} adapterLocale={ru}>
              <DatePicker
                value={birthDate ? parseISO(birthDate) : null}
                onChange={(d: Date | null) => {
                  const iso = d ? format(d, 'yyyy-MM-dd') : undefined;
                  handleBirthDateChange(iso);
                }}
                disabled={!isEditMode}
                slotProps={{
                  textField: {
                    placeholder: 'дд.мм.гггг',
                    error: birthDateTouched && !!birthDateError,
                    helperText:
                      birthDateTouched && birthDateError ? (
                        <HelperText text={birthDateError} type='error' />
                      ) : !birthDateTouched && isEditMode ? (
                        <HelperText
                          text='Введите или выберите дату рождения в календаре.'
                          type='hint'
                        />
                      ) : (
                        ''
                      ),
                    onBlur: () => {
                      setBirthDateTouched(true);
                      validateBirthDate(birthDate);
                    },
                  },
                }}
              />
            </LocalizationProvider>
          </div>
        </div>

        <div className={s.row}>
          <div className={s.field}>
            <div className={s.label}>Ваш пол</div>
            <RadioGroup
              value={gender || ''}
              onChange={(e) => {
                const val = e.target.value as UserGender;
                handleGenderChange(val);
              }}
              onBlur={() => {
                setGenderTouched(true);
                validateGender(gender);
              }}
            >
              <FormControlLabel
                value='MALE'
                control={<Radio color='primary' disabled={!isEditMode} />}
                label='Мужской'
              />
              <FormControlLabel
                value='FEMALE'
                control={<Radio color='primary' disabled={!isEditMode} />}
                label='Женский'
              />
            </RadioGroup>
            {genderTouched && genderError && (
              <FormHelperText error sx={{ ml: 0 }}>
                <HelperText text={genderError} type='error' />
              </FormHelperText>
            )}
          </div>
        </div>

        <div className={s.row}>
          <div className={s.field}>
            <div className={s.label}>Название отдела</div>
            <ValidatedTextField
              value={department}
              onChange={(e) => handleDepartmentChange(e.target.value)}
              onBlur={() => {
                setDepartmentTouched(true);
                validateDepartment(department);
              }}
              disabled={!isEditMode}
              placeholder='Название отдела'
              error={departmentTouched && !!departmentError}
              helperText={
                departmentError
                  ? departmentError
                  : isEditMode
                    ? 'Введите название отдела, используя кириллицу, латиницу, пробелы, дефисы, апостроф и кавычки.'
                    : ''
              }
              isError={!!departmentError}
              isHint={isEditMode && !departmentError}
            />
          </div>

          <div className={s.field}>
            <div className={s.label}>Должность</div>
            <ValidatedTextField
              value={position}
              onChange={(e) => handlePositionChange(e.target.value)}
              onBlur={() => {
                setPositionTouched(true);
                validatePosition(position);
              }}
              disabled={!isEditMode}
              placeholder='Должность'
              error={positionTouched && !!positionError}
              helperText={
                positionError
                  ? positionError
                  : isEditMode
                    ? 'Введите должность сотрудника, используя кириллицу, латиницу, пробелы, дефисы, апостроф и кавычки.'
                    : ''
              }
              isError={!!positionError}
              isHint={isEditMode && !positionError}
            />
          </div>

          <div className={s.field}>
            <div className={s.label}>Режим работы</div>
            <ModernSelect
              value={workModeKey}
              inlineStyle={{ height: '54px' }}
              onChange={(value) => {
                handleWorkModeChange(value);
                setWorkModeTouched(true);
              }}
              disabled={!isEditMode}
              options={workModeOptions.map((o) => ({ value: o.value, label: o.label }))}
            />
            {workModeTouched && workModeError && (
              <FormHelperText error sx={{ ml: 0, mt: 0.5 }}>
                <HelperText text={workModeError} type='error' />
              </FormHelperText>
            )}
          </div>
        </div>

        <div className={s.fieldRow}>
          <div className={s.label}>Руководитель</div>
          <ValidatedTextField
            fullWidth
            value={manager}
            onChange={(e) => setManager(e.target.value)}
            disabled={!isEditMode}
            placeholder='Руководитель'
          />
        </div>
      </div>
    </motion.div>
  );
};

export default UserPersonalInfo;
