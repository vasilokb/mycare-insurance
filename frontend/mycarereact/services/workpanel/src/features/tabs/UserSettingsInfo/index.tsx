import { FC, useEffect, useState } from 'react';
import { TextField } from '@mui/material';
import cn from 'classnames';
import { useAuthUser } from '../../../entities/user';
import s from './UserSettingsInfo.module.scss';

const UserSettingsInfo: FC = () => {
  const { authUser: user } = useAuthUser();

  const [login, setLogin] = useState<string>('');
  const [password, setPassword] = useState<string>('');
  const [status, setStatus] = useState<string>('');

  interface IUserPartial {
    login?: string;
    password?: string;
    status?: string;
  }

  useEffect(() => {
    const u = user as unknown as IUserPartial;
    if (user) {
      setLogin(u.login ?? '');
      setPassword(u.password ?? '');
      setStatus(u.status ?? 'active');
    } else {
      setLogin('user@example.com');
      setPassword('********');
      setStatus('active');
    }
  }, [user]);

  return (
    <div className={cn(s.card)}>
      <div className={s.section}>
        <div className={s.row}>
          <div className={s.field}>
            <div className={s.label}>Логин</div>
            <TextField value={login} onChange={(e) => setLogin(e.target.value)} disabled placeholder='Логин' />
          </div>

          <div className={s.field}>
            <div className={s.label}>Пароль</div>
            <TextField value={password} onChange={(e) => setPassword(e.target.value)} disabled placeholder='Пароль' type='password' />
          </div>
        </div>

        <div className={s.row} style={{ marginTop: 12 }}>
          <div className={s.field}>
            <div className={s.label}>Статус аккаунта</div>
            <TextField value={status === 'active' ? 'Активен' : 'Заблокирован'} onChange={(e) => setStatus(e.target.value)} disabled placeholder='Статус аккаунта' />
          </div>
        </div>
      </div>
    </div>
  );
};

export default UserSettingsInfo;

