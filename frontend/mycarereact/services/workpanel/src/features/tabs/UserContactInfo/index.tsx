import { FC, useEffect, useState } from 'react';
import { TextField } from '@mui/material';
import InputMask from 'react-input-mask';
import cn from 'classnames';
import { useAuthUser } from '../../../entities/user';
import s from './UserContactInfo.module.scss';

interface IProps {
  isEditMode?: boolean;
}

const UserContactInfo: FC<IProps> = ({ isEditMode = false }) => {
  const { authUser: user, onUpdateUser } = useAuthUser();

  const [workEmail, setWorkEmail] = useState<string>('');
  const [departmentEmail, setDepartmentEmail] = useState<string>('');
  const [personalPhone, setPersonalPhone] = useState<string>('');
  const [workPhone, setWorkPhone] = useState<string>('');
  const [departmentPhone, setDepartmentPhone] = useState<string>('');
  const [emergencyPhone, setEmergencyPhone] = useState<string>('');
  const [preferredContact, setPreferredContact] = useState<string>('email');

  const [personalPhoneError, setPersonalPhoneError] = useState<string>('');
  const [workPhoneError, setWorkPhoneError] = useState<string>('');
  const [departmentPhoneError, setDepartmentPhoneError] = useState<string>('');
  const [emergencyPhoneError, setEmergencyPhoneError] = useState<string>('');

  useEffect(() => {
    if (user) {
      setWorkEmail(String((user as any).workEmail ?? ''));
      setDepartmentEmail(String((user as any).departmentEmail ?? ''));
      setPersonalPhone(String((user as any).personalPhone ?? ''));
      setWorkPhone(String((user as any).workPhone ?? ''));
      setDepartmentPhone(String((user as any).departmentPhone ?? ''));
      setEmergencyPhone(String((user as any).emergencyPhone ?? ''));
      setPreferredContact(String((user as any).preferredContact ?? 'email'));
    } else {
      setWorkEmail('work@example.com');
      setDepartmentEmail('department@example.com');
      setPersonalPhone('+7 (999) 123-45-67');
      setWorkPhone('+7 (999) 123-45-68');
      setDepartmentPhone('+7 (999) 123-45-69');
      setEmergencyPhone('+7 (999) 123-45-70');
      setPreferredContact('email');
    }
  }, [user]);

  const validatePhone = (value: string): string => {
    const digitsOnly = value.replace(/\D/g, '');
    const digitsWithoutPrefix = digitsOnly.startsWith('7') ? digitsOnly.slice(1) : digitsOnly;
    if (digitsWithoutPrefix.length === 0) {
      return 'Поле телефона не должно быть пустым. Заполните номер.';
    }
    if (digitsWithoutPrefix.length !== 10) {
      return 'Неверный формат. Должно быть 10 цифр после +7.';
    }
    return '';
  };

  const save = async (patch: Record<string, unknown>) => {
    try {
      if (onUpdateUser) {
        await onUpdateUser({ ...(user || {}), ...patch } as any);
      }
    } catch (e) {
      console.error(e);
    }
  };

  const handlePersonalPhoneChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    const value = e.target.value;
    setPersonalPhone(value);
    setPersonalPhoneError(validatePhone(value));
  };

  const handlePersonalPhoneBlur = () => {
    const error = validatePhone(personalPhone);
    setPersonalPhoneError(error);
    if (!error) {
      save({ personalPhone });
    }
  };

  const handleWorkPhoneChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    const value = e.target.value;
    setWorkPhone(value);
    setWorkPhoneError(validatePhone(value));
  };

  const handleWorkPhoneBlur = () => {
    const error = validatePhone(workPhone);
    setWorkPhoneError(error);
    if (!error) {
      save({ workPhone });
    }
  };

  const handleDepartmentPhoneChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    const value = e.target.value;
    setDepartmentPhone(value);
    setDepartmentPhoneError(validatePhone(value));
  };

  const handleDepartmentPhoneBlur = () => {
    const error = validatePhone(departmentPhone);
    setDepartmentPhoneError(error);
    if (!error) {
      save({ departmentPhone });
    }
  };

  const handleEmergencyPhoneChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    const value = e.target.value;
    setEmergencyPhone(value);
    setEmergencyPhoneError(validatePhone(value));
  };

  const handleEmergencyPhoneBlur = () => {
    const error = validatePhone(emergencyPhone);
    setEmergencyPhoneError(error);
    if (!error) {
      save({ emergencyPhone });
    }
  };

  return (
    <div className={cn(s.card)}>
      <div className={s.section}>
        <div className={s.row}>
          <div className={s.field}>
            <div className={s.label}>Рабочая почта</div>
            <TextField
              value={workEmail}
              onChange={(e) => setWorkEmail(e.target.value)}
              disabled={!isEditMode}
              placeholder='work@example.com'
            />
          </div>

          <div className={s.field}>
            <div className={s.label}>Почта отдела</div>
            <TextField
              value={departmentEmail}
              onChange={(e) => setDepartmentEmail(e.target.value)}
              disabled={!isEditMode}
              placeholder='department@example.com'
            />
          </div>
        </div>

        <div className={s.row} style={{ marginTop: 12 }}>
          <div className={s.field}>
            <div className={s.label}>Личный телефон</div>
            <InputMask
              mask='+7 (999) 999-99-99'
              value={personalPhone}
              onChange={handlePersonalPhoneChange}
              onBlur={handlePersonalPhoneBlur}
              disabled={!isEditMode}
            >
              <TextField error={!!personalPhoneError} helperText={personalPhoneError} />
            </InputMask>
          </div>

          <div className={s.field}>
            <div className={s.label}>Рабочий телефон</div>
            <InputMask
              mask='+7 (999) 999-99-99'
              value={workPhone}
              onChange={handleWorkPhoneChange}
              onBlur={handleWorkPhoneBlur}
              disabled={!isEditMode}
            >
              <TextField error={!!workPhoneError} helperText={workPhoneError} />
            </InputMask>
          </div>
        </div>

        <div className={s.row} style={{ marginTop: 12 }}>
          <div className={s.field}>
            <div className={s.label}>Телефон отдела</div>
            <InputMask
              mask='+7 (999) 999-99-99'
              value={departmentPhone}
              onChange={handleDepartmentPhoneChange}
              onBlur={handleDepartmentPhoneBlur}
              disabled={!isEditMode}
            >
              <TextField error={!!departmentPhoneError} helperText={departmentPhoneError} />
            </InputMask>
          </div>

          <div className={s.field}>
            <div className={s.label}>Телефон для экстренной связи</div>
            <InputMask
              mask='+7 (999) 999-99-99'
              value={emergencyPhone}
              onChange={handleEmergencyPhoneChange}
              onBlur={handleEmergencyPhoneBlur}
              disabled={!isEditMode}
            >
              <TextField error={!!emergencyPhoneError} helperText={emergencyPhoneError} />
            </InputMask>
          </div>
        </div>
      </div>
    </div>
  );
};

export default UserContactInfo;
