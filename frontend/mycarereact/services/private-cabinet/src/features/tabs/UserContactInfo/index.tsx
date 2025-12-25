import { FC, useEffect, useState } from 'react';
import { motion } from 'framer-motion';
import { TextField } from '@mui/material';
import InputMask from 'react-input-mask';
import cn from 'classnames';
import ValidatedTextField from 'shared/ui/ValidatedTextField';
import HelperText from 'shared/ui/HelperText';
import { useAuthUser } from 'entities/user';
import { ZodError } from 'zod';
import { phoneSchema, emailContactSchema } from 'shared/validation/contactInfoSchema';
import s from './UserContactInfo.module.scss';

interface IProps {
  isLegalUser?: boolean;
  isEditMode?: boolean;
  onValidationChange?: (isValid: boolean) => void;
}

const UserContactInfo: FC<IProps> = ({ isEditMode = false, onValidationChange }) => {
  const { authUser: user } = useAuthUser();

  const [workEmail, setWorkEmail] = useState<string>('');
  const [departmentEmail, setDepartmentEmail] = useState<string>('');
  const [personalPhone, setPersonalPhone] = useState<string>('');
  const [workPhone, setWorkPhone] = useState<string>('');
  const [departmentPhone, setDepartmentPhone] = useState<string>('');
  const [emergencyPhone, setEmergencyPhone] = useState<string>('');

  const [workEmailError, setWorkEmailError] = useState<string>('');
  const [departmentEmailError, setDepartmentEmailError] = useState<string>('');
  const [personalPhoneError, setPersonalPhoneError] = useState<string>('');
  const [workPhoneError, setWorkPhoneError] = useState<string>('');
  const [departmentPhoneError, setDepartmentPhoneError] = useState<string>('');
  const [emergencyPhoneError, setEmergencyPhoneError] = useState<string>('');

  const [originalValues, setOriginalValues] = useState<null | {
    workEmail: string;
    departmentEmail: string;
    personalPhone: string;
    workPhone: string;
    departmentPhone: string;
    emergencyPhone: string;
  }>(null);

  useEffect(() => {
    if (user) {
      const u = user as unknown as Record<string, unknown>;
      setWorkEmail(String(u.workEmail ?? ''));
      setDepartmentEmail(String(u.departmentEmail ?? ''));
      setPersonalPhone(String(u.personalPhone ?? ''));
      setWorkPhone(String(u.workPhone ?? ''));
      setDepartmentPhone(String(u.departmentPhone ?? ''));
      setEmergencyPhone(String(u.emergencyPhone ?? ''));
      setOriginalValues({
        workEmail: String(u.workEmail ?? ''),
        departmentEmail: String(u.departmentEmail ?? ''),
        personalPhone: String(u.personalPhone ?? ''),
        workPhone: String(u.workPhone ?? ''),
        departmentPhone: String(u.departmentPhone ?? ''),
        emergencyPhone: String(u.emergencyPhone ?? ''),
      });
    } else {
      setWorkEmail('work@example.com');
      setDepartmentEmail('department@example.com');
      setPersonalPhone('+7 (999) 123-45-67');
      setWorkPhone('+7 (999) 123-45-68');
      setDepartmentPhone('+7 (999) 123-45-69');
      setEmergencyPhone('+7 (999) 123-45-70');
      setOriginalValues({
        workEmail: 'work@example.com',
        departmentEmail: 'department@example.com',
        personalPhone: '+7 (999) 123-45-67',
        workPhone: '+7 (999) 123-45-68',
        departmentPhone: '+7 (999) 123-45-69',
        emergencyPhone: '+7 (999) 123-45-70',
      });
    }
  }, [user]);

  const validateAll = () => {
    const v1 = validateEmail(workEmail, setWorkEmailError);
    const v2 = validateEmail(departmentEmail, setDepartmentEmailError);
    const v3 = validatePhone(personalPhone, setPersonalPhoneError);
    const v4 = validatePhone(workPhone, setWorkPhoneError);
    const v5 = validatePhone(departmentPhone, setDepartmentPhoneError);
    const v6 = validatePhone(emergencyPhone, setEmergencyPhoneError);
    return v1 && v2 && v3 && v4 && v5 && v6;
  };

  useEffect(() => {
    if (isEditMode && onValidationChange) {
      onValidationChange(validateAll());
    }
  }, [
    workEmail,
    departmentEmail,
    personalPhone,
    workPhone,
    departmentPhone,
    emergencyPhone,
    isEditMode,
  ]);

  const handleCancel = () => {
    if (originalValues) {
      setWorkEmail(originalValues.workEmail);
      setDepartmentEmail(originalValues.departmentEmail);
      setPersonalPhone(originalValues.personalPhone);
      setWorkPhone(originalValues.workPhone);
      setDepartmentPhone(originalValues.departmentPhone);
      setEmergencyPhone(originalValues.emergencyPhone);

      setWorkEmailError('');
      setDepartmentEmailError('');
      setPersonalPhoneError('');
      setWorkPhoneError('');
      setDepartmentPhoneError('');
      setEmergencyPhoneError('');
    }
  };

  const handleSave = () => {
    const ok = validateAll();
    if (ok) {
      setOriginalValues({
        workEmail,
        departmentEmail,
        personalPhone,
        workPhone,
        departmentPhone,
        emergencyPhone,
      });
    }
  };

  useEffect(() => {
    if (isEditMode) {
      window.__userPersonalInfoHandlers = {
        save: handleSave,
        cancel: handleCancel,
      };
    }
    return () => {
      if (window.__userPersonalInfoHandlers) {
        delete window.__userPersonalInfoHandlers;
      }
    };
  }, [isEditMode, handleSave, handleCancel]);

  const validateEmail = (value: string, setError: (error: string) => void) => {
    try {
      emailContactSchema.parse(value);
      setError('');
      return true;
    } catch (error: unknown) {
      if (error instanceof ZodError && error.errors && error.errors[0]) {
        setError(error.errors[0].message);
      }
      return false;
    }
  };

  const validatePhone = (value: string, setError: (error: string) => void) => {
    try {
      phoneSchema.parse(value);
      setError('');
      return true;
    } catch (error: unknown) {
      if (error instanceof ZodError && error.errors && error.errors[0]) {
        setError(error.errors[0].message);
      }
      return false;
    }
  };

  const handleWorkEmailChange = (value: string) => {
    setWorkEmail(value);
    validateEmail(value, setWorkEmailError);
  };

  const handleDepartmentEmailChange = (value: string) => {
    setDepartmentEmail(value);
    validateEmail(value, setDepartmentEmailError);
  };

  const handlePersonalPhoneChange = (value: string) => {
    setPersonalPhone(value);
    validatePhone(value, setPersonalPhoneError);
  };

  const handleWorkPhoneChange = (value: string) => {
    setWorkPhone(value);
    validatePhone(value, setWorkPhoneError);
  };

  const handleDepartmentPhoneChange = (value: string) => {
    setDepartmentPhone(value);
    validatePhone(value, setDepartmentPhoneError);
  };

  const handleEmergencyPhoneChange = (value: string) => {
    setEmergencyPhone(value);
    validatePhone(value, setEmergencyPhoneError);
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
            <div className={s.label}>Рабочая почта</div>
            <ValidatedTextField
              value={workEmail}
              onChange={(e) => handleWorkEmailChange(e.target.value)}
              disabled={!isEditMode}
              placeholder='Рабочая почта'
              error={!!workEmailError}
              helperText={
                workEmailError
                  ? workEmailError
                  : isEditMode
                    ? 'Укажите email, который будет использоваться для входа в систему и получения уведомлений.'
                    : ''
              }
              isError={!!workEmailError}
              isHint={isEditMode && !workEmailError}
            />
          </div>

          <div className={s.field}>
            <div className={s.label}>Почта отдела</div>
            <ValidatedTextField
              value={departmentEmail}
              onChange={(e) => handleDepartmentEmailChange(e.target.value)}
              disabled={!isEditMode}
              placeholder='Почта отдела'
              error={!!departmentEmailError}
              helperText={
                departmentEmailError
                  ? departmentEmailError
                  : isEditMode
                    ? 'Укажите email отдела для корпоративной переписки.'
                    : ''
              }
              isError={!!departmentEmailError}
              isHint={isEditMode && !departmentEmailError}
            />
          </div>
        </div>

        <div className={`${s.row} ${s.rowGrid2}`}>
          <div className={s.phoneField}>
            <div className={s.label}>Личный телефон</div>
            <TextField
              value={personalPhone}
              onChange={(e) => handlePersonalPhoneChange(e.target.value)}
              disabled={!isEditMode}
              placeholder='Личный телефон'
              error={!!personalPhoneError}
              helperText={
                personalPhoneError ? (
                  <HelperText text={personalPhoneError} type='error' />
                ) : isEditMode ? (
                  <HelperText text='Введите 10 цифр номера без кода страны.' type='hint' />
                ) : (
                  ''
                )
              }
              InputProps={{
                inputComponent: InputMask as any,
                inputProps: {
                  mask: '+7 (999) 999-99-99',
                },
              }}
            />
          </div>

          <div className={s.phoneField}>
            <div className={s.label}>Рабочий телефон</div>
            <TextField
              value={workPhone}
              onChange={(e) => handleWorkPhoneChange(e.target.value)}
              disabled={!isEditMode}
              placeholder='Рабочий телефон'
              error={!!workPhoneError}
              helperText={
                workPhoneError ? (
                  <HelperText text={workPhoneError} type='error' />
                ) : isEditMode ? (
                  <HelperText text='Введите 10 цифр номера без кода страны.' type='hint' />
                ) : (
                  ''
                )
              }
              InputProps={{
                inputComponent: InputMask as any,
                inputProps: {
                  mask: '+7 (999) 999-99-99',
                },
              }}
            />
          </div>

          <div className={s.phoneField}>
            <div className={s.label}>Телефон отдела</div>
            <TextField
              value={departmentPhone}
              onChange={(e) => handleDepartmentPhoneChange(e.target.value)}
              disabled={!isEditMode}
              placeholder='Телефон отдела'
              error={!!departmentPhoneError}
              helperText={
                departmentPhoneError ? (
                  <HelperText text={departmentPhoneError} type='error' />
                ) : isEditMode ? (
                  <HelperText text='Введите 10 цифр номера без кода страны.' type='hint' />
                ) : (
                  ''
                )
              }
              InputProps={{
                inputComponent: InputMask as any,
                inputProps: {
                  mask: '+7 (999) 999-99-99',
                },
              }}
            />
          </div>

          <div className={s.phoneField}>
            <div className={s.label}>Экстренный телефон</div>
            <TextField
              value={emergencyPhone}
              onChange={(e) => handleEmergencyPhoneChange(e.target.value)}
              disabled={!isEditMode}
              placeholder='Экстренный телефон'
              error={!!emergencyPhoneError}
              helperText={
                emergencyPhoneError ? (
                  <HelperText text={emergencyPhoneError} type='error' />
                ) : isEditMode ? (
                  <HelperText text='Введите 10 цифр номера без кода страны.' type='hint' />
                ) : (
                  ''
                )
              }
              InputProps={{
                inputComponent: InputMask as any,
                inputProps: {
                  mask: '+7 (999) 999-99-99',
                },
              }}
            />
          </div>
        </div>
      </div>
    </motion.div>
  );
};

export default UserContactInfo;
