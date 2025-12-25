import { FC, useEffect, useState } from 'react';
import { TextField } from '@mui/material';
import cn from 'classnames';
import s from './CompanyInfo.module.scss';

interface IProps {
  isEditMode?: boolean;
}

const CompanyInfo: FC<IProps> = ({ isEditMode = false }) => {
  const company = null;

  const [fullName, setFullName] = useState<string>('');
  const [shortName, setShortName] = useState<string>('');
  const [inn, setInn] = useState<string>('');
  const [ogrn, setOgrn] = useState<string>('');
  const [ogrnDate, setOgrnDate] = useState<string>('');
  const [kpp, setKpp] = useState<string>('');
  const [bank, setBank] = useState<string>('');
  const [accountNumber, setAccountNumber] = useState<string>('');

  useEffect(() => {
    if (company) {
      setFullName(company.fullName ?? '');
      setShortName(company.shortName ?? '');
      setInn(company.inn ?? '');
      setOgrn(company.ogrn ?? '');
      setOgrnDate(company.ogrnDate ?? '');
      setKpp(company.kpp ?? '');
      setBank(company.bank ?? '');
      setAccountNumber(company.accountNumber ?? '');
    } else {
      setFullName('Общество с ограниченной ответственностью "ПРИМЕР"');
      setShortName('ООО "ПРИМЕР"');
      setInn('77 22 12 34 56');
      setOgrn('1 02 77 001123 4');
      setOgrnDate('15.06.2010');
      setKpp('77 22 01 001');
      setBank('ПАО Сбербанк');
      setAccountNumber('40702810400000123456');
    }
  }, [company]);

  const save = async (patch: Record<string, unknown>) => {
    try {
    } catch (e) {
      console.error(e);
    }
  };

  return (
    <div className={cn(s.card)}>
      <div className={s.section}>
        <div className={s.field}>
          <div className={s.label}>Полное наименование ЮЛ</div>
          <TextField
            value={fullName}
            onChange={(e) => setFullName(e.target.value)}
            onBlur={() => save({ fullName })}
            disabled={!isEditMode}
            placeholder='Общество с ограниченной ответственностью "ПРИМЕР"'
          />
        </div>
        <div className={s.field}>
          <div className={s.label}>Сокращенное наименование ЮЛ</div>
          <TextField
            value={shortName}
            onChange={(e) => setShortName(e.target.value)}
            onBlur={() => save({ shortName })}
            disabled={!isEditMode}
            placeholder='ООО "ПРИМЕР"'
          />
        </div>
        <div className={s.field}>
          <div className={s.label}>ИНН</div>
          <TextField
            value={inn}
            onChange={(e) => setInn(e.target.value)}
            onBlur={() => save({ inn })}
            disabled={!isEditMode}
            placeholder='77 22 12 34 56'
          />
        </div>
        <div className={s.field}>
          <div className={s.label}>ОГРН</div>
          <TextField
            value={ogrn}
            onChange={(e) => setOgrn(e.target.value)}
            onBlur={() => save({ ogrn })}
            disabled={!isEditMode}
            placeholder='1 02 77 001123 4'
          />
        </div>
        <div className={s.field}>
          <div className={s.label}>Дата ОГРН</div>
          <TextField
            value={ogrnDate}
            onChange={(e) => setOgrnDate(e.target.value)}
            onBlur={() => save({ ogrnDate })}
            disabled={!isEditMode}
            placeholder='15.06.2010'
          />
        </div>
        <div className={s.field}>
          <div className={s.label}>КПП</div>
          <TextField
            value={kpp}
            onChange={(e) => setKpp(e.target.value)}
            onBlur={() => save({ kpp })}
            disabled={!isEditMode}
            placeholder='77 22 01 001'
          />
        </div>
        <div className={s.field}>
          <div className={s.label}>Банк</div>
          <TextField
            value={bank}
            onChange={(e) => setBank(e.target.value)}
            onBlur={() => save({ bank })}
            disabled={!isEditMode}
            placeholder='ПАО Сбербанк'
          />
        </div>
        <div className={s.field}>
          <div className={s.label}>Номер счета</div>
          <TextField
            value={accountNumber}
            onChange={(e) => setAccountNumber(e.target.value)}
            onBlur={() => save({ accountNumber })}
            disabled={!isEditMode}
            placeholder='40702810400000123456'
          />
        </div>
      </div>
    </div>
  );
};

export default CompanyInfo;
