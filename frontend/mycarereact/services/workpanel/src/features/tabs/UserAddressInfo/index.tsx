import { FC, useEffect, useState } from 'react';
import { TextField } from '@mui/material';
import cn from 'classnames';
import { useAuthUser } from '../../../entities/user';
import s from './UserAddressInfo.module.scss';

interface IProps {
  isEditMode?: boolean;
}

const UserAddressInfo: FC<IProps> = ({ isEditMode = false }) => {
  const { authUser: user, onUpdateUser } = useAuthUser();

  const [address, setAddress] = useState({
    country: 'Россия',
    region: 'Московская область',
    district: 'Центральный',
    city: 'Москва',
    street: 'ул. Тверская',
    house: '5',
    officeNumber: '32',
    postalCode: '101000',
  });

  useEffect(() => {
    if (user) {
      const reg = (user as any).addressRegistration || {};
      setAddress({
        country: String((reg as any).country ?? 'Россия'),
        region: String((reg as any).region ?? 'Московская область'),
        district: String((reg as any).district ?? ''),
        city: String((reg as any).city ?? 'Москва'),
        street: String((reg as any).street ?? ''),
        house: String((reg as any).house ?? ''),
        officeNumber: String((reg as any).officeNumber ?? ''),
        postalCode: String((reg as any).postalCode ?? ''),
      });
    }
  }, [user]);

  const save = async (patch: Record<string, unknown>) => {
    try {
      if (onUpdateUser) {
        await onUpdateUser({ ...(user || {}), ...patch } as any);
      }
    } catch (e) {
      console.error(e);
    }
  };

  const handleFieldChange =
    (field: keyof typeof address) => (e: React.ChangeEvent<HTMLInputElement>) => {
      setAddress((prev) => ({ ...prev, [field]: e.target.value }));
    };

  const handleFieldBlur = (field: keyof typeof address) => () => {
    save({ addressRegistration: { [field]: address[field] } });
  };

  return (
    <div className={cn(s.card)}>
      <div className={s.section}>
        <div className={s.row}>
          <div className={s.field}>
            <div className={s.label}>Страна</div>
            <TextField value={address.country} onChange={handleFieldChange('country')} onBlur={handleFieldBlur('country')} disabled={!isEditMode} placeholder='Россия' />
          </div>

          <div className={s.field}>
            <div className={s.label}>Регион</div>
            <TextField value={address.region} onChange={handleFieldChange('region')} onBlur={handleFieldBlur('region')} disabled={!isEditMode} placeholder='Московская область' />
          </div>

          <div className={s.field}>
            <div className={s.label}>Район</div>
            <TextField value={address.district} onChange={handleFieldChange('district')} onBlur={handleFieldBlur('district')} disabled={!isEditMode} placeholder='Район' />
          </div>
        </div>

        <div className={s.row} style={{ marginTop: 12 }}>
          <div className={s.field}>
            <div className={s.label}>Город</div>
            <TextField value={address.city} onChange={handleFieldChange('city')} onBlur={handleFieldBlur('city')} disabled={!isEditMode} placeholder='Москва' />
          </div>
          <div className={s.field}>
            <div className={s.label}>Улица</div>
            <TextField value={address.street} onChange={handleFieldChange('street')} onBlur={handleFieldBlur('street')} disabled={!isEditMode} placeholder='ул. Тверская' />
          </div>
          <div className={s.field}>
            <div className={s.label}>Дом</div>
            <TextField value={address.house} onChange={handleFieldChange('house')} onBlur={handleFieldBlur('house')} disabled={!isEditMode} placeholder='5' />
          </div>
        </div>

        <div className={s.row} style={{ marginTop: 12 }}>
          <div className={s.field}>
            <div className={s.label}>Офис</div>
            <TextField value={address.officeNumber} onChange={handleFieldChange('officeNumber')} onBlur={handleFieldBlur('officeNumber')} disabled={!isEditMode} placeholder='32' />
          </div>
          <div className={s.field}>
            <div className={s.label}>Индекс</div>
            <TextField value={address.postalCode} onChange={handleFieldChange('postalCode')} onBlur={handleFieldBlur('postalCode')} disabled={!isEditMode} placeholder='101000' />
          </div>
        </div>
      </div>
    </div>
  );
};

export default UserAddressInfo;

