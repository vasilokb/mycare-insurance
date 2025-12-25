import { FC, useEffect, useState } from 'react';
import { TextField, RadioGroup, FormControlLabel, Radio } from '@mui/material';
import cn from 'classnames';
import ModernSelect from '../../../shared/ui/Select/ModernSelect';
import { useAuthUser } from '../../../entities/user';
import { DatePicker, LocalizationProvider } from '@mui/x-date-pickers';
import { AdapterDateFns } from '@mui/x-date-pickers/AdapterDateFnsV3';
import { ru } from 'date-fns/locale/ru';
import { parseISO, format } from 'date-fns';
import s from './UserPersonalInfo.module.scss';

interface IProps {
  isLegalUser?: boolean;
  isEditMode?: boolean;
}

const UserPersonalInfo: FC<IProps> = ({ isEditMode = false }) => {
  const { authUser: user } = useAuthUser();

  type UserGender = 'MALE' | 'FEMALE';

  const [firstName, setFirstName] = useState<string>('');
  const [lastName, setLastName] = useState<string>('');
  const [middleName, setMiddleName] = useState<string>('');
  const [birthDate, setBirthDate] = useState<string | undefined>(undefined);
  const [gender, setGender] = useState<UserGender | undefined>(undefined);
  const [department, setDepartment] = useState<string>('');
  const [position, setPosition] = useState<string>('');
  const [workModeKey, setWorkModeKey] = useState<string>('');
  const [manager, setManager] = useState<string>('');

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
    if (user) {
      setFirstName(u.firstName ?? '');
      setLastName(u.lastName ?? '');
      setMiddleName(u.middleName ?? '');
      setBirthDate(u.birthDate ?? undefined);
      setGender((u.gender as UserGender) ?? undefined);
      setDepartment(u.department ?? '');
      setPosition(u.position ?? '');
      setWorkModeKey(u.workMode ?? '');
      setManager(u.manager ?? '');
    } else {
      setFirstName('Иван');
      setLastName('Иванов');
      setMiddleName('Иванович');
      setBirthDate('1990-01-01');
      setGender('MALE');
      setDepartment('Отдел продаж');
      setPosition('Менеджер');
      setWorkModeKey('WORK_OFFICE');
      setManager('Петров П.П.');
    }
  }, [user]);

  return (
    <div className={cn(s.card)}>
      <div className={s.section}>
        <div className={s.row}>
          <div className={s.field}>
            <div className={s.label}>Имя</div>
            <TextField value={firstName} onChange={(e) => setFirstName(e.target.value)} disabled={!isEditMode} placeholder='Имя' />
          </div>

          <div className={s.field}>
            <div className={s.label}>Фамилия</div>
            <TextField value={lastName} onChange={(e) => setLastName(e.target.value)} disabled={!isEditMode} placeholder='Фамилия' />
          </div>

          <div className={s.field}>
            <div className={s.label}>Отчество</div>
            <TextField value={middleName} onChange={(e) => setMiddleName(e.target.value)} disabled={!isEditMode} placeholder='Отчество' />
          </div>
        </div>

        <div className={s.row} style={{ marginTop: 12 }}>
          <div className={s.field}>
            <div className={s.label}>Дата рождения</div>
            <LocalizationProvider dateAdapter={AdapterDateFns} adapterLocale={ru}>
              <DatePicker
                value={birthDate ? parseISO(birthDate) : null}
                onChange={(d: Date | null) => {
                  const iso = d ? format(d, 'yyyy-MM-dd') : undefined;
                  setBirthDate(iso);
                }}
                disabled={!isEditMode}
                slotProps={{ textField: { placeholder: 'дд.мм.гггг' } }}
              />
            </LocalizationProvider>
          </div>
        </div>

        <div className={s.row} style={{ marginTop: 8 }}>
          <div className={s.field}>
            <div className={s.label}>Ваш пол</div>
            <RadioGroup value={gender || ''} onChange={(e) => setGender(e.target.value as UserGender)}>
              <FormControlLabel value='MALE' control={<Radio color='primary' disabled={!isEditMode} />} label='Мужской' />
              <FormControlLabel value='FEMALE' control={<Radio color='primary' disabled={!isEditMode} />} label='Женский' />
            </RadioGroup>
          </div>
        </div>

        <div className={s.row} style={{ marginTop: 18 }}>
          <div className={s.field}>
            <div className={s.label}>Название отдела</div>
            <TextField value={department} onChange={(e) => setDepartment(e.target.value)} disabled={!isEditMode} placeholder='Название отдела' />
          </div>

          <div className={s.field}>
            <div className={s.label}>Должность</div>
            <TextField value={position} onChange={(e) => setPosition(e.target.value)} disabled={!isEditMode} placeholder='Должность' />
          </div>

          <div className={s.field}>
            <div className={s.label}>Режим работы</div>
            <ModernSelect
              value={workModeKey}
              inlineStyle={{ height: '54px' }}
              onChange={(val) => setWorkModeKey(val)}
              disabled={!isEditMode}
              options={workModeOptions.map((o) => ({ value: o.value, label: o.label }))}
            />
          </div>
        </div>

        <div className={s.fieldRow}>
          <div className={s.label}>Руководитель</div>
          <TextField fullWidth value={manager} onChange={(e) => setManager(e.target.value)} disabled={!isEditMode} placeholder='Руководитель' />
        </div>
      </div>
    </div>
  );
};

export default UserPersonalInfo;

