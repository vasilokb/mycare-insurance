import { FC, useEffect, useState } from 'react';
import { motion } from 'framer-motion';
import cn from 'classnames';
import ValidatedTextField from 'shared/ui/ValidatedTextField';
import { useAuthUser } from 'entities/user';
import s from './UserSettingsInfo.module.scss';

interface IProps {
  // keep signature compatible but the tab no longer reacts to edit mode
  isEditMode?: boolean;
  onValidationChange?: (isValid: boolean) => void;
}

const UserSettingsInfo: FC<IProps> = () => {
  const { authUser: user } = useAuthUser();

  const [login, setLogin] = useState<string>('');
  const [password, setPassword] = useState<string>('');
  const [status, setStatus] = useState<string>('active');

  useEffect(() => {
    const u = user as unknown as { login?: string; email?: string; status?: string };
    if (user) {
      setLogin(u.login ?? u.email ?? '');
      // Do not expose real password — show masked value
      setPassword('********');
      setStatus(u.status ?? 'active');
    } else {
      setLogin('user@example.com');
      setPassword('********');
      setStatus('active');
    }
  }, [user]);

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
            <div className={s.label}>Логин</div>
            <ValidatedTextField
              value={login}
              onChange={(e) => setLogin(e.target.value)}
              disabled
              placeholder='Логин'
            />
          </div>

          <div className={s.field}>
            <div className={s.label}>Пароль</div>
            <ValidatedTextField value={password} disabled type='password' />
          </div>
        </div>

        <div className={s.row}>
          <div className={s.field}>
            <div className={s.label}>Статус аккаунта</div>
            <div className={s.statusBox}>
              <span className={s.statusIcon}>✓</span>
              <span className={s.statusText}>{status === 'active' ? 'Active' : 'Неактивен'}</span>
            </div>
          </div>
        </div>
      </div>
    </motion.div>
  );
};

export default UserSettingsInfo;
