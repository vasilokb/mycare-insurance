import { FC, useEffect, useState } from 'react';
import { TextField } from '@mui/material';
import cn from 'classnames';
import { useAuthUser } from '../../../entities/user';
import { DatePicker, LocalizationProvider } from '@mui/x-date-pickers';
import { AdapterDateFns } from '@mui/x-date-pickers/AdapterDateFnsV3';
import { ru } from 'date-fns/locale/ru';
import { parseISO, format } from 'date-fns';
import s from './UserPassportInfo.module.scss';

interface IProps {
  isEditMode?: boolean;
}

const UserPassportInfo: FC<IProps> = ({ isEditMode = false }) => {
  const { authUser: user } = useAuthUser();

  const [passportSeries, setPassportSeries] = useState<string>('');
  const [passportNumber, setPassportNumber] = useState<string>('');
  const [passportIssuedBy, setPassportIssuedBy] = useState<string>('');
  const [passportIssueDate, setPassportIssueDate] = useState<string | undefined>(undefined);
  const [registrationAddress, setRegistrationAddress] = useState<string>('');

  useEffect(() => {
    const u = user as any;
    if (user) {
      setPassportSeries(String(u.passportSeries ?? ''));
      setPassportNumber(String(u.passportNumber ?? ''));
      setPassportIssuedBy(String(u.passportIssuedBy ?? ''));
      setPassportIssueDate(String(u.passportIssueDate ?? undefined));
      setRegistrationAddress(String(u.registrationAddress ?? ''));
    } else {
      setPassportSeries('0000');
      setPassportNumber('000000');
      setPassportIssuedBy('ОВД района');
      setPassportIssueDate('2010-01-01');
      setRegistrationAddress('г. Москва, ул. Пушкина, д. 1');
    }
  }, [user]);

  return (
    <div className={cn(s.card)}>
      <div className={s.section}>
        <div className={s.row}>
          <div className={s.field}>
            <div className={s.label}>Серия</div>
            <TextField value={passportSeries} onChange={(e) => setPassportSeries(e.target.value)} disabled={!isEditMode} placeholder='0000' />
          </div>
          <div className={s.field}>
            <div className={s.label}>Номер</div>
            <TextField value={passportNumber} onChange={(e) => setPassportNumber(e.target.value)} disabled={!isEditMode} placeholder='000000' />
          </div>
        </div>

        <div className={s.row} style={{ marginTop: 12 }}>
          <div className={s.field}>
            <div className={s.label}>Кем выдан</div>
            <TextField value={passportIssuedBy} onChange={(e) => setPassportIssuedBy(e.target.value)} disabled={!isEditMode} placeholder='ОВД района' />
          </div>
          <div className={s.field}>
            <div className={s.label}>Дата выдачи</div>
            <LocalizationProvider dateAdapter={AdapterDateFns} adapterLocale={ru}>
              <DatePicker
                value={passportIssueDate ? parseISO(passportIssueDate) : null}
                onChange={(d: Date | null) => {
                  const iso = d ? format(d, 'yyyy-MM-dd') : undefined;
                  setPassportIssueDate(iso);
                }}
                disabled={!isEditMode}
                slotProps={{ textField: { placeholder: 'дд.мм.гггг' } }}
              />
            </LocalizationProvider>
          </div>
        </div>

        <div className={s.fieldRow}>
          <div className={s.label}>Адрес регистрации</div>
          <TextField fullWidth value={registrationAddress} onChange={(e) => setRegistrationAddress(e.target.value)} disabled={!isEditMode} placeholder='Адрес регистрации' />
        </div>
      </div>
    </div>
  );
};

export default UserPassportInfo;

